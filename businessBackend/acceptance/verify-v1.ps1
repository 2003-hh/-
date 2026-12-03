[CmdletBinding()]
param([string]$Base = 'http://127.0.0.1:8081')
python (Join-Path $PSScriptRoot 'verify_v1.py') --base $Base
exit $LASTEXITCODE
