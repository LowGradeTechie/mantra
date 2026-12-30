[CmdletBinding()]
param(
    [Parameter(Mandatory)][ValidateSet('Assets','Layout','Shell','Settings','Frames')][string]$Suite,
    [Parameter(Mandatory)][ValidatePattern('^emulator-[0-9]+$')][string]$Serial,
    [Parameter(Mandatory)][ValidateSet('EMU-API23','EMU-MODERN','EMU-FEATURE')][string]$Lane,
    [Parameter(Mandatory)][string]$EvidenceDir,
    [Parameter(Mandatory)][string]$ArtifactsDir,
    [string]$ExpectedAvd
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
if ($Lane -eq 'EMU-FEATURE' -and (!$ExpectedAvd -or ($avd -split '\s')[0] -ne $ExpectedAvd -or [int]$api -lt 23)) {
    throw 'Bind feature lane to its exact AVD name'
}
    $receipt=Get-Content "$ArtifactsDir/Artifacts/receipt.json" -Raw | ConvertFrom-Json
    $app="$ArtifactsDir/Artifacts/mantra-universal.apk"
    $observer="$ArtifactsDir/Artifacts/observer/test.apk"
    $pkg='org.mantra.reader.sandbox.lab'
    if ($receipt.id -ne $pkg -or $receipt.type -ne 'qualification' -or
        $receipt.sha256 -ne (Get-FileHash $app).Hash -or $receipt.test -ne (Get-FileHash $observer).Hash) { throw 'Receipt mismatch' }
foreach ($apk in $app,$observer) {
    Get-FileHash $apk | Format-List | Out-File "$dir/apks.txt" -Append
    if ((Invoke-Target @('install','-r',$apk)) -notmatch 'Success') { throw 'Install failed' }
}
$runner="$pkg.test/org.mantra.reader.app.PhaseInstrumentation"
function Invoke-Suite([string]$Case) {
    $log=Invoke-Target @('shell','am','instrument','-w','-e','suite',"p04.$Case",$runner) 600
    $log | Add-Content "$dir/results.log"
    if ($log -notmatch 'INSTRUMENTATION_STATUS_CODE: 0' -or $log -notmatch 'INSTRUMENTATION_CODE: -1' -or
        $log -match 'INSTRUMENTATION_STATUS_CODE: -|FAILURE|INSTRUMENTATION_FAILED') { throw "Failed $Case in $dir" }
    return $log
}
Add-Type -AssemblyName System.IO.Compression.FileSystem
$zip=[IO.Compression.ZipFile]::OpenRead($app)
try {
    $entries=$zip.Entries | Where-Object { $_.FullName -match '\.ttf$|notices/inter-tight-ofl.txt$' }
    $entries | Select-Object FullName,Length,CompressedLength | ConvertTo-Json | Set-Content "$dir/entries.json"
    if ($entries.Count -ne 2 -or ($entries | Measure-Object CompressedLength -Sum).Sum -gt 262144) {
        throw 'Font and notice gate'
    }
} finally { $zip.Dispose() }
$font=Invoke-Target @('shell','settings','get','system','font_scale')
$size=Get-Content "$dir/size.txt" -Raw
$restore='reset'
if ($size -match 'Override size: (\d+x\d+)') { $restore=$Matches[1] }
$density=Invoke-Target @('shell','wm','density')
if ($density -notmatch '(?s).*density: (\d+)') { throw 'Display density unavailable' }
$scale=[int]$Matches[1]/160.0
$density | Set-Content "$dir/density.txt"
Invoke-Target @('shell','dumpsys','display') | Set-Content "$dir/display.txt"
if ($Suite -eq 'Layout') {
    try {
        foreach ($factor in '1.0','1.3','2.0') {
            Invoke-Target @('shell','settings','put','system','font_scale',$factor)
            foreach ($width in 320,360,599,600,840,1200) {
                foreach ($height in 440,800) {
                    $pixels="$([math]::Round($width*$scale))x$([math]::Round($height*$scale))"
                    Invoke-Target @('shell','wm','size',$pixels)
                    Start-Sleep -Seconds 2
                    "$width x $height dp font $factor" | Add-Content "$dir/results.log"
                    Invoke-Suite $Suite
                }
            }
        }
    } finally {
        try { Invoke-Target @('shell','wm','size',$restore) }
        finally {
            if ($font -eq 'null') { Invoke-Target @('shell','settings','delete','system','font_scale') }
            else { Invoke-Target @('shell','settings','put','system','font_scale',$font) }
        }
    }
} else {
    if ($Suite -eq 'Frames') { Invoke-Target @('shell','dumpsys','gfxinfo',$pkg,'reset') }
    Invoke-Suite $Suite
    if ($Suite -eq 'Frames') {
        Invoke-Target @('shell','dumpsys','gfxinfo',$pkg,'framestats') | Set-Content "$dir/frames.txt"
        Invoke-Target @('shell','dumpsys','meminfo',$pkg) | Set-Content "$dir/memory.txt"
        'Harness round trips only. Collect 60 Hz frame, input, swap, startup and idle traces independently.' | Set-Content "$dir/open.txt"
    }
}
