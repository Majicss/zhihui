"""
HTTP API for job-student match scoring using best_model.pt (FixedContrastiveGAFormer).

Environment:
  JOB_MATCH_CHECKPOINT   Path to best_model.pt (optional if file sits in repo default location)
  JOB_MATCH_ENCODER      HuggingFace model id or local directory for BGE backbone (default: auto / Hub)
  JOB_MATCH_DEVICE       cuda or cpu (auto if unset)
  JOB_MATCH_BATCH_SIZE   inference batch size (default 8)
"""
import os
import logging
from pathlib import Path
from typing import List, Optional

import torch
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, ConfigDict, Field

from model_def import FixedContrastiveGAFormer

logging.basicConfig(level=logging.INFO)
log = logging.getLogger("job-match")

ENCODER_DEFAULT = "BAAI/bge-base-zh-v1.5"

model: Optional[FixedContrastiveGAFormer] = None
device: torch.device = torch.device("cpu")
batch_size: int = 8


def _service_dir() -> Path:
    return Path(__file__).resolve().parent


def _repo_root() -> Path:
    # job-match-service 与仓库根目录「A信息系统开发」相邻
    return _service_dir().parent


def resolve_checkpoint_path() -> Optional[str]:
    """优先环境变量；否则在仓库内自动查找 best_model.pt（避免 PowerShell 中文路径未传入）。"""
    env = os.environ.get("JOB_MATCH_CHECKPOINT")
    if env and os.path.isfile(env):
        return os.path.normpath(env)
    root = _repo_root()
    candidates = [
        root / "模型" / "2026stu_job_match_model" / "best_model.pt",
        _service_dir() / "best_model.pt",
    ]
    for p in candidates:
        if p.is_file():
            log.info("Resolved checkpoint (auto): %s", p)
            return str(p)
    if env:
        log.warning("JOB_MATCH_CHECKPOINT set but file not found: %s", env)
    else:
        log.warning("best_model.pt not found under repo (tried: %s)", candidates)
    return None


def resolve_encoder_path() -> str:
    """
    优先使用仓库内已下载的 BGE（完全离线）；最后再访问 Hugging Face Hub。
    注意：若环境变量被设成 Hub id（如 BAAI/...），旧逻辑会跳过本地探测导致联网超时。
    """
    env = os.environ.get("JOB_MATCH_ENCODER")
    root = _repo_root()
    local_candidates = [
        root / "模型" / "2026stu_job_match_model" / "2026stu_job_match_model" / "models" / "bge-base-zh-v1.5",
        root / "models" / "bge-base-zh-v1.5",
        _service_dir() / "models" / "bge-base-zh-v1.5",
    ]
    # 显式给出本地目录且含 config.json 时优先使用
    if env and os.path.isdir(env) and os.path.isfile(os.path.join(env, "config.json")):
        p = os.path.normpath(env)
        log.info("Resolved encoder (explicit local): %s", p)
        return p
    # 自动探测本地（即使 JOB_MATCH_ENCODER 被脚本设成了 Hub id，也先用离线目录）
    for local in local_candidates:
        cfg = local / "config.json"
        if cfg.is_file():
            log.info("Resolved encoder (auto, local): %s", local)
            return str(local)
    # 环境变量为 Hub 模型 id（非本机路径）
    if env and not os.path.isdir(env):
        log.info("Using encoder from Hub (JOB_MATCH_ENCODER): %s", env)
        return env
    log.info("Using encoder from Hub: %s", ENCODER_DEFAULT)
    return ENCODER_DEFAULT


def load_model():
    global model, device, batch_size
    ckpt = resolve_checkpoint_path()
    if not ckpt:
        log.warning("No checkpoint file; /score will return 503 until best_model.pt is available.")
        return
    enc = resolve_encoder_path()
    dev = os.environ.get("JOB_MATCH_DEVICE")
    if dev:
        device = torch.device(dev)
    else:
        device = torch.device("cuda" if torch.cuda.is_available() else "cpu")
    batch_size = int(os.environ.get("JOB_MATCH_BATCH_SIZE", "8"))

    log.info("Loading encoder=%s device=%s checkpoint=%s", enc, device, ckpt)
    m = FixedContrastiveGAFormer(enc, hidden_size=256, num_heads=4, num_layers=2)
    state = torch.load(ckpt, map_location=device)
    missing, unexpected = m.load_state_dict(state, strict=False)
    if missing:
        log.warning("load_state_dict missing keys (first 10): %s", list(missing)[:10])
    if unexpected:
        log.warning("load_state_dict unexpected keys (first 10): %s", list(unexpected)[:10])
    m.to(device)
    m.eval()
    model = m
    log.info("Model ready.")


app = FastAPI(title="Job Match Model", version="1.0.0")


@app.on_event("startup")
def startup():
    load_model()


class JobItem(BaseModel):
    position_id: int = Field(..., description="Business position id")
    job_text: str = Field(..., description="Single job description text")


class ScoreRequest(BaseModel):
    student_text: str
    jobs: List[JobItem]


class ScoreOne(BaseModel):
    model_config = ConfigDict(protected_namespaces=())

    position_id: int
    model_score: float = Field(..., description="0-100 probability score")


class ScoreResponse(BaseModel):
    scores: List[ScoreOne]


@app.get("/health")
def health():
    ok = model is not None
    return {"status": "ok" if ok else "no_model", "device": str(device), "model_loaded": ok}


@app.post("/job-match/score", response_model=ScoreResponse)
def score_body(req: ScoreRequest):
    if model is None:
        raise HTTPException(status_code=503, detail="Model not loaded; set JOB_MATCH_CHECKPOINT")
    if not req.jobs:
        return ScoreResponse(scores=[])

    student_lines = [req.student_text.strip()] * len(req.jobs)
    job_lines = [j.job_text.strip() for j in req.jobs]
    ids = [j.position_id for j in req.jobs]

    out_scores: List[ScoreOne] = []
    with torch.no_grad():
        for i in range(0, len(req.jobs), batch_size):
            sb = student_lines[i : i + batch_size]
            jb = job_lines[i : i + batch_size]
            ib = ids[i : i + batch_size]
            logits = model.predict(sb, jb)
            probs = torch.sigmoid(logits).cpu().tolist()
            if not isinstance(probs, list):
                probs = [float(probs)]
            for pid, p in zip(ib, probs):
                out_scores.append(ScoreOne(position_id=pid, model_score=round(float(p) * 100.0, 4)))
    return ScoreResponse(scores=out_scores)


def main():
    import uvicorn
    port = int(os.environ.get("PORT", "8090"))
    uvicorn.run(app, host="0.0.0.0", port=port)


if __name__ == "__main__":
    main()
