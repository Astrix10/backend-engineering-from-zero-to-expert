# Runs every independent Maven lab and reports all failures in one pass.
$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent $PSScriptRoot
$Projects = Get-ChildItem -Path $Root -Filter "pom.xml" -File -Recurse |
    Where-Object { $_.FullName -notmatch '[\\/](\.git)[\\/]' } |
    Sort-Object FullName

if ($Projects.Count -eq 0) {
    Write-Error "No Maven projects (pom.xml) were found."
    exit 2
}

$Passed = [System.Collections.Generic.List[string]]::new()
$Failed = [System.Collections.Generic.List[string]]::new()

foreach ($Project in $Projects) {
    Write-Host ""
    Write-Host "============================================================"
    Write-Host "Running: $($Project.FullName)"
    Write-Host "============================================================"

    & mvn --batch-mode --no-transfer-progress -f $Project.FullName test
    if ($LASTEXITCODE -eq 0) {
        $Passed.Add($Project.FullName)
        Write-Host "PASS: $($Project.FullName)" -ForegroundColor Green
    }
    else {
        $Failed.Add($Project.FullName)
        Write-Host "FAIL: $($Project.FullName)" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "==================== Verification summary ===================="
Write-Host "Projects discovered: $($Projects.Count)"
Write-Host "Passed: $($Passed.Count)"
Write-Host "Failed: $($Failed.Count)"

if ($Failed.Count -gt 0) {
    $Failed | ForEach-Object { Write-Host " - $_" }
    exit 1
}

Write-Host "All Maven lab projects passed." -ForegroundColor Green
