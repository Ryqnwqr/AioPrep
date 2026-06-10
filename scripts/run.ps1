param(
    [Parameter(Mandatory = $true)]
    [string]$Problem,

    [string]$Sample
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
$ProblemDir = Join-Path (Join-Path $Root "problems") $Problem
$Source = Join-Path $ProblemDir "Solution.java"
$ClassDir = Join-Path $ProblemDir "out"

if (-not (Test-Path $Source)) {
    Write-Error "Solution not found: $Source"
}

New-Item -ItemType Directory -Force -Path $ClassDir | Out-Null

Write-Host "Compiling $Source ..."
javac -encoding UTF-8 -d $ClassDir $Source
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

$javaArgs = @("-cp", $ClassDir, "Solution")

if ($Sample) {
    $SamplesDir = Join-Path $ProblemDir "samples"
    $InFile = Join-Path $SamplesDir "$Sample.in"
    $OutFile = Join-Path $SamplesDir "$Sample.out"

    if (-not (Test-Path $InFile)) {
        Write-Error "Sample input not found: $InFile"
    }

    Write-Host "Running with $InFile ..."
    $cmd = "java -cp `"$ClassDir`" Solution < `"$InFile`""
    $actual = (cmd /c $cmd 2>&1 | Out-String).TrimEnd()

    Write-Host "Your output: $actual"

    if (Test-Path $OutFile) {
        $expected = (Get-Content $OutFile -Raw).TrimEnd()
        if ($actual -eq $expected) {
            Write-Host "PASS" -ForegroundColor Green
        } else {
            Write-Host "FAIL — expected: $expected" -ForegroundColor Red
            exit 1
        }
    }
} else {
    Write-Host "Running interactively (stdin -> stdout) ..."
    & java @javaArgs
}
