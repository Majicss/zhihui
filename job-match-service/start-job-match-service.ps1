# 启动岗位匹配 Python 推理服务
# 使用前请先: pip install -r requirements.txt

[Console]::OutputEncoding = [System.Text.Encoding]::UTF8

# 脚本所在目录的上一级 = 仓库根目录
$repoRoot = (Get-Item -LiteralPath $PSScriptRoot).Parent.FullName

function Find-Checkpoint {
    $candidates = @(
        (Join-Path $repoRoot "模型\2026stu_job_match_model\best_model.pt")
    )
    foreach ($p in $candidates) {
        try {
            if ([System.IO.File]::Exists($p)) {
                return [System.IO.Path]::GetFullPath($p)
            }
        } catch { }
    }
    return $null
}

if (-not $env:JOB_MATCH_CHECKPOINT -or -not [System.IO.File]::Exists($env:JOB_MATCH_CHECKPOINT)) {
    $resolved = Find-Checkpoint
    if ($resolved) {
        $env:JOB_MATCH_CHECKPOINT = $resolved
        Write-Host "JOB_MATCH_CHECKPOINT = $resolved"
    } else {
        Write-Warning @"
未找到 best_model.pt。请任选其一：
  1) 将文件放到: $(Join-Path $repoRoot "模型\2026stu_job_match_model\best_model.pt")
  2) 手动设置: `$env:JOB_MATCH_CHECKPOINT='你的绝对路径\best_model.pt'`
再重新运行本脚本。
"@
    }
} else {
    $env:JOB_MATCH_CHECKPOINT = [System.IO.Path]::GetFullPath($env:JOB_MATCH_CHECKPOINT)
    Write-Host "JOB_MATCH_CHECKPOINT = $($env:JOB_MATCH_CHECKPOINT)"
}

# 底座：优先本地已下载目录，否则 Hub
$localEncoder = Join-Path $repoRoot "模型\2026stu_job_match_model\2026stu_job_match_model\models\bge-base-zh-v1.5"
if (-not $env:JOB_MATCH_ENCODER) {
    $cfg = Join-Path $localEncoder "config.json"
    if ([System.IO.File]::Exists($cfg)) {
        $env:JOB_MATCH_ENCODER = [System.IO.Path]::GetFullPath($localEncoder)
        Write-Host "JOB_MATCH_ENCODER (local) = $($env:JOB_MATCH_ENCODER)"
    } else {
        $env:JOB_MATCH_ENCODER = "BAAI/bge-base-zh-v1.5"
        Write-Host "JOB_MATCH_ENCODER (hub) = $($env:JOB_MATCH_ENCODER)"
    }
}

if (-not $env:PORT) {
    $env:PORT = "8090"
}

Set-Location -LiteralPath $PSScriptRoot
python -m uvicorn app:app --host 0.0.0.0 --port $env:PORT
