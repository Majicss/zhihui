"""Matches FixedContrastiveGAFormer in 2026stu_job_match_model/contrast_gaformer.py (inference only)."""
import os
import torch
import torch.nn as nn
import torch.nn.functional as F
from transformers import AutoTokenizer, AutoModel

os.environ.setdefault("HF_ENDPOINT", "https://hf-mirror.com")


class GAFormerCore(nn.Module):
    def __init__(self, hidden_size=256, num_heads=4, num_layers=2, dropout=0.1):
        super().__init__()
        self.hidden_size = hidden_size
        self.s_proj = nn.Linear(hidden_size, hidden_size)
        self.p_proj = nn.Linear(hidden_size, hidden_size)
        self.d_proj = nn.Linear(hidden_size, hidden_size)
        encoder_layer = nn.TransformerEncoderLayer(
            d_model=hidden_size,
            nhead=num_heads,
            dim_feedforward=hidden_size * 4,
            dropout=dropout,
            activation="gelu",
            batch_first=True,
        )
        self.transformer = nn.TransformerEncoder(encoder_layer, num_layers=num_layers)
        self.output_proj = nn.Sequential(
            nn.Linear(hidden_size * 3, hidden_size),
            nn.GELU(),
            nn.Dropout(dropout),
        )

    def forward(self, student_emb, job_emb):
        b = student_emb.shape[0]
        s = self.s_proj(student_emb).unsqueeze(1)
        p = self.p_proj(job_emb).unsqueeze(1)
        d = self.d_proj(student_emb - job_emb).unsqueeze(1)
        tri = torch.cat([s, p, d], dim=1)
        encoded = self.transformer(tri)
        flat = encoded.reshape(b, -1)
        return self.output_proj(flat)


class TextEncoder(nn.Module):
    def __init__(self, model_name, output_dim=256, max_length=512):
        super().__init__()
        self.tokenizer = AutoTokenizer.from_pretrained(model_name, trust_remote_code=True)
        self.encoder = AutoModel.from_pretrained(model_name, trust_remote_code=True)
        self.hidden_size = self.encoder.config.hidden_size
        self.projection = nn.Linear(self.hidden_size, output_dim)
        self.max_length = max_length

    def encode(self, texts):
        inputs = self.tokenizer(
            texts,
            padding=True,
            truncation=True,
            max_length=self.max_length,
            return_tensors="pt",
        )
        device = next(self.parameters()).device
        inputs = {k: v.to(device) for k, v in inputs.items()}
        outputs = self.encoder(**inputs)
        hidden = outputs.last_hidden_state
        mask = inputs["attention_mask"].unsqueeze(-1).float()
        pooled = (hidden * mask).sum(dim=1) / mask.sum(dim=1).clamp(min=1e-9)
        return F.normalize(self.projection(pooled), p=2, dim=1)

    def forward(self, texts):
        return self.encode(texts)


class FixedContrastiveGAFormer(nn.Module):
    def __init__(self, model_name, hidden_size=256, num_heads=4, num_layers=2):
        super().__init__()
        self.teacher_encoder = TextEncoder(model_name, output_dim=hidden_size)
        self.teacher_gaformer = GAFormerCore(hidden_size, num_heads, num_layers)
        for p in self.teacher_encoder.parameters():
            p.requires_grad = False
        for p in self.teacher_gaformer.parameters():
            p.requires_grad = False

        self.student_encoder = TextEncoder(model_name, output_dim=hidden_size)
        self.student_gaformer = GAFormerCore(hidden_size, num_heads, num_layers)
        self.fusion = nn.Linear(hidden_size, 1)
        self.contrastive_proj = nn.Linear(hidden_size, hidden_size)
        self.hidden_size = hidden_size

    def predict(self, raw_student, raw_job):
        s_s = self.student_encoder(raw_student)
        s_j = self.student_encoder(raw_job)
        s_features = self.student_gaformer(s_s, s_j)
        return self.fusion(s_features).squeeze(-1)
