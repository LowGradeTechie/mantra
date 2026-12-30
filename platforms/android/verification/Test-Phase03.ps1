[CmdletBinding()]
param(
    [Parameter(Mandatory)][ValidateSet('Identity','Chapter','Projection','Cuts','Perf03')][string]$Suite,
    [Parameter(Mandatory)][ValidatePattern('^emulator-[0-9]+$')][string]$Serial,
    [Parameter(Mandatory)][ValidateSet('EMU-API23','EMU-MODERN')][string]$Lane,
    [Parameter(Mandatory)][string]$EvidenceDir,
    [string]$ArtifactsDir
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
    $log=Invoke-Target @('shell','am','instrument','-w','-e','suite',"p03.$Case",$runner) 600
    $log | Add-Content "$dir/results.log"
    if ($log -notmatch 'INSTRUMENTATION_STATUS_CODE: 0' -or $log -notmatch 'INSTRUMENTATION_CODE: -1' -or
        $log -match 'INSTRUMENTATION_STATUS_CODE: -|FAILURE|INSTRUMENTATION_FAILED') { throw "Failed $Case in $dir" }
    return $log
}
$result=Invoke-Suite $Suite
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

}



if ($Suite -eq 'Cuts') {
    foreach ($trial in 1..20) {
        $token=[guid]::NewGuid().ToString()
        $cut=Invoke-Target @('shell','am','instrument','-w','-e','suite',"p03.interrupt:${token}:prepare",$runner)
        $cut | Add-Content "$dir/interruptions.log"
        if ($cut -notmatch 'Process crashed|Process died|shortMsg=Process|INSTRUMENTATION_CODE: 0' -or $cut -match 'AssertionError') { throw "Unexpected cut $trial" }
        $recovery=Invoke-Suite "interrupt:${token}:recover"
        if ($recovery -notmatch 'recoverUs=(\d+)' -or [long]$Matches[1] -gt 3000000) { throw "Recovery $trial" }
        "$trial $token $($Matches[1])" | Add-Content "$dir/recovery-us.txt"
    }
    foreach ($trial in 1..20) {
        $token=[guid]::NewGuid().ToString()
        $cut=Invoke-Target @('shell','am','instrument','-w','-e','suite',"p03.interrupt:${token}:activate",$runner)
        $cut | Add-Content "$dir/activation-interruptions.log"
        if ($cut -notmatch 'Process crashed|Process died|shortMsg=Process|INSTRUMENTATION_CODE: 0' -or $cut -match 'AssertionError') { throw "Unexpected activation cut $trial" }
        $recovery=Invoke-Suite "interrupt:${token}:resumeActivation"
        if ($recovery -notmatch 'recoverUs=(\d+)' -or [long]$Matches[1] -gt 3000000) { throw "Activation recovery $trial" }
        "$trial $token $($Matches[1])" | Add-Content "$dir/activation-recovery-us.txt"
    }
}
if ($Suite -eq 'Perf03') {
    foreach ($stage in '9','10','20','50','99','100','Split','Undo') {
        if ($result -notmatch "INSTRUMENTATION_STATUS: stage$stage=OK [^\r\n]*pending=false [^\r\n]*transactionUs=(\d+)" -or
            [long]$Matches[1] -le 0 -or [long]$Matches[1] -gt 25000) {
            "stage$stage open" | Add-Content "$dir/open.txt"
        }
    }
    if ($result -notmatch 'INSTRUMENTATION_STATUS: splitSize=100\b') { 'split size open' | Add-Content "$dir/open.txt" }
    $limits=@{open95us=180000;p95us10000_0=35000;p95us10000_1=35000;p95us10000_2=45000;p95us10000_3=90000;bytes10000=125829120}
    foreach ($key in $limits.Keys) {
        if ($result -notmatch "$key=(\d+)" -or [long]$Matches[1] -gt $limits[$key]) { "$key open" | Add-Content "$dir/open.txt" }
    }
}

"Completed $Suite in $dir"
