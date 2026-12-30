#requires -Version 7.2
# Run from the repository root in a fresh pwsh session on the Phase 03 lab host.
param([string]$Lab="$env:LOCALAPPDATA/Mantra", [switch]$AuditOnly)
$ErrorActionPreference='Stop'
$env:ANDROID_HOME=Join-Path (Split-Path $Lab) 'Android/sdk'
$env:ANDROID_AVD_HOME="$Lab/P01-1227/avd"
$d="$Lab/P03-1229"
$emu="$env:ANDROID_HOME/emulator/emulator.exe"
$adb="$env:ANDROID_HOME/platform-tools/adb.exe"
$serial='emulator-5556'
$hash='9992C1D2FA353FAB9E346EF767D7BB44D46FB3FD2283857DDE32E0EF2FD555DA'
function Assert-Digest($file,$expected) {
    if ((Get-FileHash -LiteralPath $file).Hash -ne $expected) { throw "Changed input $file" }
}
function Read-Startup($folder,$fingerprint) {
    Assert-Digest "$folder/installed-5.apk" $hash
    if (!(Select-String -LiteralPath "$folder/commands.log" -SimpleMatch $fingerprint -Quiet) -or
        (Get-Content "$folder/status.txt" -Raw) -notmatch '^Completed Baseline ') { throw "Incomplete or different target $folder" }
    $rows=Import-Csv "$folder/samples.csv"
    if ($rows.Count -ne 70) { throw 'Incomplete startup series' }
    foreach ($scenario in 'cold','warm') {
        $all=$rows | Where-Object scenario -eq $scenario
        if (($all.index -join ',') -ne ((-4..30) -join ',')) { throw "Invalid indices $scenario" }
        foreach ($field in 'frameMs','drawnMs') {
            $values=$all | Where-Object {[int]$_.index -gt 0} | ForEach-Object {
                $ms=[double]$_.$field
                if (![double]::IsFinite($ms) -or $ms -le 0) { throw 'Invalid timing' }
                $ms
            } | Sort-Object
            $limit=if ($scenario -eq 'cold') { if ($field -eq 'frameMs') {1800} else {2800} } elseif ($field -eq 'drawnMs') {900}
            $p90=[math]::Round($values[26],6)
            Write-Host "$folder $scenario $field p90=$p90 limit=$limit"
            if ($limit -and $p90 -gt $limit) { "$scenario $field" }
        }
    }
}
Assert-Digest "$d/Readiness.ps1" '2356BF5A67BEC3D28D28DF0DD65C411A52910634B0121EAC98D070477C484155'
Assert-Digest "$d/signedcandidate/Artifacts/mantra-universal.apk" $hash
python -X utf8 "$d/audit-candidate.py"
if ($LASTEXITCODE) { throw 'Candidate audit failed' }
$sql=Get-Content "$Lab/P02-1228/repaired.sha256" | Where-Object { $_ -match '\.sql$' }
if ($sql.Count -ne 8) { throw 'Missing migration manifest entries' }
foreach ($line in $sql) { $digest,$file=$line -split ' ',2; Assert-Digest $file $digest }
foreach ($api in 23,36) {
    $fp=@(Select-String -Path "$Lab/P02-1228/repaired$api/Perf03-*/*.txt" -Pattern '^\[ro.build.fingerprint\]' | ForEach-Object Line | Sort-Object -Unique)
    if ($fp.Count -ne 1) { throw "Missing or ambiguous reference $api" }
    $codes=Select-String -Path "$d/ready$api/Perf03-*/*.txt" -Pattern '^INSTRUMENTATION_STATUS_CODE: (?!1$)'
    if ($codes.Count -ne 11 -or ($codes.Line -ne 'INSTRUMENTATION_STATUS_CODE: 0') -or
        (Test-Path "$d/ready$api/Perf03-*/open.txt")) { throw "SQL replay $api" }
    $prior=Read-Startup "$d/ready$api/Baseline" $fp[0]
    Write-Host "API $api prior misses = $prior"
}
if ($AuditOnly) { return }
$accel=& $emu -accel-check
if ($LASTEXITCODE -or $accel -notcontains '0') { throw "Acceleration unavailable. $accel" }
$devices=& $adb devices
if ($LASTEXITCODE -or ($devices -match '^emulator-(5530|5556)\s')) { throw 'Check ADB and lab occupancy' }
$run=New-Item -ItemType Directory -Path "$d/repeat36-$(Get-Date -Format yyyyMMdd-HHmmss-fff)"
Write-Host $run.FullName
$process=Start-Process $emu -ArgumentList '-avd M36T -port 5556 -no-window -no-audio -no-snapshot -gpu swiftshader_indirect -no-boot-anim -cores 2 -memory 2048' -WindowStyle Hidden -PassThru -RedirectStandardOutput "$run/boot.log" -RedirectStandardError "$run/error.log"
$end=(Get-Date).AddMinutes(6)
while ((& $adb -s $serial shell getprop sys.boot_completed 2>$null) -ne '1') {
    if (($process.HasExited -and $process.ExitCode) -or (Get-Date) -gt $end) { throw "Check boot logs in $run" }
    Start-Sleep 5
}
if (@(& $adb -s $serial emu avd name)[0].Trim() -ne 'M36T') { throw 'Unexpected emulator' }
try {
    Start-Sleep 15
    $actual=& $adb -s $serial shell getprop ro.build.fingerprint
    if ("[ro.build.fingerprint]: [$actual]" -ne $fp[0]) { throw 'Fingerprint mismatch' }
    & "$d/Readiness.ps1" -Mode Baseline -Serial $serial -Lane EMU-MODERN -ArtifactsDir "$d/signedcandidate" -EvidenceDir $run.FullName
    $misses=Read-Startup "$run/Baseline" $fp[0]
    if ($misses) { throw "Startup misses $misses" }
} finally {
    & $adb -s $serial emu kill
}

