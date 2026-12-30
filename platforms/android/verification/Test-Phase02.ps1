[CmdletBinding()]
param(
    [Parameter(Mandatory)][ValidateSet('Upgrade','Scope','Cuts','Perf03')][string]$Suite,
    [Parameter(Mandatory)][ValidatePattern('^emulator-[0-9]+$')][string]$Serial,
    [Parameter(Mandatory)][ValidateSet('EMU-API23','EMU-MODERN')][string]$Lane,
    [Parameter(Mandatory)][string]$EvidenceDir,
    [string]$ArtifactsDir,
    [ValidateRange(1,20)][int]$Trials=20,
    [ValidateRange(1,160)][int]$FirstCut=1,
    [ValidateRange(1,160)][int]$LastCut=160,
    [ValidateRange(0,120)][int]$PostBootSettleSeconds=0
)
$ErrorActionPreference='Stop'
$adb=Join-Path $env:ANDROID_HOME 'platform-tools/adb.exe'
$dir=Join-Path $EvidenceDir "$Suite-$([guid]::NewGuid().ToString('N'))"
New-Item -ItemType Directory $dir | Out-Null
function Invoke-Target([string[]]$Arguments,[int]$Seconds=120) {
    $id=[guid]::NewGuid().ToString('N')
    $out="$dir/$id.txt"
    $err="$dir/$id.err"
    $argumentsForAdb=@('-s',$Serial)+$Arguments
    $argumentsForAdb -join ' ' | Add-Content "$dir/commands.log"
    $process=Start-Process -FilePath $adb -WindowStyle Hidden -PassThru -ArgumentList ($argumentsForAdb | ForEach-Object { '"'+$_+'"' }) -RedirectStandardOutput $out -RedirectStandardError $err
    if (!$process.WaitForExit($Seconds*1000)) { $process.Kill(); throw "Timeout $id" }
    if ($process.ExitCode) { throw "adb $id failed $(Get-Content $err)" }
    return ((Get-Content $out -Raw) -as [string]).Trim()
}
$avd=Invoke-Target @('emu','avd','name')
$api=Invoke-Target @('shell','getprop','ro.build.version.sdk')
if (($Lane -eq 'EMU-API23' -and ($api -ne '23' -or $avd -notmatch '^M23\s')) -or
    ($Lane -eq 'EMU-MODERN' -and ($api -ne '36' -or $avd -notmatch '^M36T?\s'))) { throw 'Wrong lab AVD' }
"$avd $api" | Set-Content "$dir/target.txt"
Invoke-Target @('shell','getprop') | Set-Content "$dir/properties.txt"
Invoke-Target @('shell','cat','/proc/meminfo') | Set-Content "$dir/meminfo.txt"
Invoke-Target @('shell','wm','size') | Set-Content "$dir/size.txt"
$pkg='org.mantra.reader.sandbox.dev'
$app="$PSScriptRoot/../app/build/outputs/apk/debug/app-debug.apk"
$observer="$PSScriptRoot/../app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk"
if ($Suite -eq 'Perf03') {
    $receipt=Get-Content "$ArtifactsDir/Artifacts/receipt.json" -Raw | ConvertFrom-Json
    $app="$ArtifactsDir/Artifacts/mantra-universal.apk"
    $observer="$ArtifactsDir/Artifacts/observer/test.apk"
    $pkg='org.mantra.reader.sandbox.lab'
    if ($receipt.id -ne $pkg -or $receipt.type -ne 'qualification' -or
        $receipt.sha256 -ne (Get-FileHash $app).Hash -or $receipt.test -ne (Get-FileHash $observer).Hash) { throw 'Receipt mismatch' }
}
foreach ($apk in $app,$observer) {
    Get-FileHash $apk | Format-List | Out-File "$dir/apks.txt" -Append
    if ((Invoke-Target @('install','-r',$apk)) -notmatch 'Success') { throw 'Install failed' }
}
$runner="$pkg.test/org.mantra.reader.app.PhaseInstrumentation"
function Invoke-Suite([string]$Case) {
    $log=Invoke-Target @('shell','am','instrument','-w','-e','suite',"p02.$Case",$runner) 600
    $log | Add-Content "$dir/results.log"
    if ($log -notmatch 'INSTRUMENTATION_STATUS_CODE: 0' -or $log -notmatch 'INSTRUMENTATION_CODE: -1' -or
        $log -match 'INSTRUMENTATION_STATUS_CODE: -|FAILURE|INSTRUMENTATION_FAILED') { throw "Failed $Case in $dir" }
    return $log
}
if ($Suite -eq 'Cuts') {
    if ($FirstCut -gt [math]::Min($LastCut,$Trials*8)) { throw 'Invalid cut range' }
    $ordinal=0
    foreach ($trial in 1..$Trials) {
        foreach ($boundary in 'migration','opened','writeBefore','writeAfter','vaultStaged','vaultPublish','vaultFenced','vaultRevoke') {
            $ordinal++
            if ($ordinal -lt $FirstCut -or $ordinal -gt $LastCut) { continue }
            $token=[guid]::NewGuid().ToString()
            $version=1+(($trial-1)%2)
            $profile=if (($trial-1)%4 -lt 2) {'ordinary'} else {'private'}
            $case="${boundary}:${token}:${version}:$profile"
            $mode=@('force-stop','crash','kill','reboot')[(($trial-1)+[math]::Floor(($trial-1)/4))%4]
            "$case $mode ordinal=$ordinal" | Add-Content "$dir/cuts.log"
            $child=Start-Process $adb -WindowStyle Hidden -PassThru -ArgumentList "-s $Serial shell am instrument -w -e suite p02.arm:$case $runner" -RedirectStandardOutput "$dir/$token.txt" -RedirectStandardError "$dir/$token.err"
            $end=[datetime]::UtcNow.AddSeconds(75)
            do {
                Start-Sleep -Milliseconds 500
                $log=Invoke-Target @('logcat','-d','-s','MantraCut:I','*:S')
                if ($child.HasExited -or [datetime]::UtcNow -gt $end) { throw "Missing cut $token" }
            } until ($log.Contains($token))
            switch ($mode) {
                'force-stop' { Invoke-Target @('shell','am','force-stop',$pkg) }
                'crash' {
                    if ($api -eq '23') {
                        $line=(Invoke-Target @('shell','ps')) -split '[\r\n]+' | Where-Object { $_ -match "\s$([regex]::Escape($pkg))$" }
                        if (@($line).Count -ne 1) { throw 'No unique fixture process' }
                        $targetPid=($line -split '\s+')[1]
                        if ($targetPid -notmatch '^[1-9]\d+$') { throw 'Invalid PID' }
                        Invoke-Target @('shell','run-as',$pkg,'kill','-6',$targetPid)
                    } else { Invoke-Target @('shell','am','crash',$pkg) }
                }
                'kill' {
                    $ps=if ($api -eq '23') { Invoke-Target @('shell','ps') } else { Invoke-Target @('shell','ps','-A') }
                    $line=$ps -split '[\r\n]+' | Where-Object { $_ -match "\s$([regex]::Escape($pkg))$" }
                    if (@($line).Count -ne 1) { throw 'No unique fixture process' }
                    $targetPid=($line -split '\s+')[1]
                    if ($targetPid -notmatch '^[1-9]\d+$') { throw 'Invalid PID' }
                    Invoke-Target @('shell','run-as',$pkg,'kill','-9',$targetPid)
                }
                'reboot' {
                    Invoke-Target @('reboot')
                    Start-Sleep 5
                    Invoke-Target @('wait-for-device') 240
                    $deadline=[datetime]::UtcNow.AddMinutes(6)
                    while ((Invoke-Target @('shell','getprop','sys.boot_completed')) -ne '1') {
                        if ([datetime]::UtcNow -gt $deadline) { throw 'Boot timeout' }
                        Start-Sleep 3
                    }
                    if ((Invoke-Target @('emu','avd','name')) -ne $avd) { throw 'AVD changed' }
                    if ($PostBootSettleSeconds) {
                        "Additional post-boot settle $PostBootSettleSeconds seconds" | Add-Content "$dir/commands.log"
                        Start-Sleep -Seconds $PostBootSettleSeconds
                    }
                }
            }
            if (!$child.WaitForExit(30000)) { throw "Interruption not confirmed $token" }
            $result=Invoke-Suite "resume:$case"
            if ($result -notmatch 'reopenMs=(\d+)' -or [int]$Matches[1] -gt 3000) { throw "Recovery time $case" }
        }
    }
} else {
    $result=Invoke-Suite $Suite
    if ($Suite -eq 'Scope') {
        Invoke-Target @('shell','bmgr','list','transports') | Set-Content "$dir/transports.txt"
        if ($api -eq '23') {
            Invoke-Target @('shell','bmgr','backup',$pkg) | Set-Content "$dir/backup.txt"
            Invoke-Target @('shell','dumpsys','backup') | Select-String -SimpleMatch $pkg | Add-Content "$dir/backup.txt"
        } else {
            Invoke-Target @('shell','bmgr','backupnow',$pkg) | Set-Content "$dir/backup.txt"
        }
    }
    if ($Suite -eq 'Perf03') {
        $memory=@{}
        foreach ($n in 1000,10000) {
            if ($result -notmatch "fixture$n=([0-9a-f-]{36})") { throw 'Missing fixture ID' }
            $token=$Matches[1]
            $samples=foreach ($i in 1..5) {
                $page=Invoke-Suite "viewport:${token}:$n"
                if ($page -notmatch "viewportKiB$n=(\d+)") { throw 'Missing viewport memory' }
                [int]$Matches[1]
            }
            $memory[$n]=($samples | Sort-Object)[2]
        }
        $delta=$memory[10000]-$memory[1000]
        "Median viewport delta $delta KiB" | Set-Content "$dir/viewport.txt"
        if ($delta -gt 8192) { 'viewport growth' | Add-Content "$dir/open.txt" }
        $limits=@{open95us10000=180000;p95us10000_0=35000;p95us10000_1=35000;p95us10000_2=45000;p95us10000_3=100000;p95us10000_4=100000;bytes10000=125829120}
        foreach ($key in $limits.Keys) {
            if ($result -notmatch "$key=(\d+)" -or [long]$Matches[1] -gt $limits[$key]) { "$key open" | Add-Content "$dir/open.txt" }
        }
    }
}
"Completed $Suite in $dir"
