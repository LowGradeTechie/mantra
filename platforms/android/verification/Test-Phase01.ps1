#requires -Version 7.2
param(
    [Parameter(Mandatory)][ValidateSet('Artifacts','Device','Baseline')]$Mode,
    [Parameter(Mandatory)][string]$EvidenceDir,
    [ValidateSet('qualification','profile')]$BuildType='qualification',
    [int]$VersionCode, [string]$Serial, [string]$Lane, [string]$ArtifactsDir,
    [string]$PriorArtifactsDir, [switch]$DedicatedTarget, [switch]$Resume,
    [string]$NegativeKeystore, [switch]$FirstRun, [switch]$IdleCpuOnly
)
$ErrorActionPreference='Stop'
$PSNativeCommandUseErrorActionPreference=$false
$bt=Join-Path $env:ANDROID_HOME 'build-tools/35.0.0'
$adb=Join-Path $env:ANDROID_HOME 'platform-tools/adb.exe'
$pkg='org.mantra.reader.sandbox.lab'
$activity="$pkg/org.mantra.reader.app.MainActivity"
$names='mantra-universal.apk','mantra-arm64-v8a.apk','mantra-armeabi-v7a.apk'
$dir=Join-Path $EvidenceDir $Mode
if ($Mode -eq 'Baseline' -and $FirstRun) { $dir+='-first' }
New-Item -ItemType Directory $dir | Out-Null
$log="$dir/commands.log"

function Invoke-Checked($exe,[string[]]$argv,[switch]$Reject) {
    "$exe $argv" | Add-Content $log
    $lines=& $exe @argv 2>&1
    $rc=$LASTEXITCODE
    $lines | Out-File $log -Append
    $out=($lines -join "`n").TrimEnd()
    "exit=$rc" | Add-Content $log
    if ($Reject) {
        # Legacy push-install can return shell success for a package manager failure.
        if ((!$rc -and $out -notmatch 'Performing Push Install') -or $out -notmatch 'Failure \[INSTALL_FAILED_UPDATE_INCOMPATIBLE' -or $out -match '(?m)^Success') { throw "Expected signer rejection: $out" }
    } elseif ($rc -or ($argv -contains 'install' -and $out -notmatch '(?m)^Success')) { throw "$exe exit $rc $out" }
    $out
}

function Get-Output($path,$id) {
    $meta=Get-Content "$path/output-metadata.json" -Raw | ConvertFrom-Json
    if ($meta.applicationId -cne $id -or $meta.elements.Count -ne 1) { throw "Unexpected output $path" }
    $item=$meta.elements[0]
    if ($id -eq $pkg -and $item.versionCode -ne $VersionCode) { throw 'Stale version' }
    Join-Path $path $item.outputFile
}

function Sign-Package($source,$dest,$key) {
    $aligned="$dest.aligned"
    Invoke-Checked "$bt/zipalign.exe" @('-f','4',$source,$aligned) | Out-Null
    $tool="$bt/apksigner.bat"
    Invoke-Checked $tool @('sign','--ks',$key,'--ks-key-alias',$env:MANTRA_LAB_KEY_ALIAS,
        '--ks-pass','env:MANTRA_LAB_KEYSTORE_PASSWORD','--v1-signing-enabled','true',
        '--v2-signing-enabled','true','--v3-signing-enabled','true','--v4-signing-enabled','false',
        '--out',$dest,$aligned) | Out-Null
    $proof=Invoke-Checked $tool @('verify','--verbose','--print-certs','--min-sdk-version','23',$dest)
    foreach ($i in 1..3) { if ($proof -notmatch "Verified using v$i .*: true") { throw $proof } }
    if ($proof -notmatch 'Signer #1 certificate SHA-256 digest: ([a-f0-9]{64})') { throw $proof }
    $Matches[1]
}

function Test-Manifest($apk,$id,$profile) {
    $badging=Invoke-Checked "$bt/aapt.exe" @('dump','badging',$apk)
    $xml=Invoke-Checked "$bt/aapt.exe" @('dump','xmltree',$apk,'AndroidManifest.xml')
    if (!$badging.Contains("versionCode='$VersionCode'") -or !$badging.Contains("launchable-activity: name='org.mantra.reader.app.MainActivity'") -or !$badging.Contains("package: name='$id'") -or !$badging.Contains("sdkVersion:'23'") -or
        !$badging.Contains("targetSdkVersion:'36'") -or $badging -match 'uses-permission:' -or
        $xml -match 'E: (service|receiver|provider|instrumentation|activity-alias)|android:debuggable|androidx.startup' -or
        ([regex]::Matches($xml,'E: activity ')).Count -ne 1 -or
        $xml -notmatch 'android:exported.*0xffffffff' -or $xml -notmatch 'android:allowBackup.*0x0\s' -or
        $xml -notmatch 'android:usesCleartextTraffic.*0x0\s' -or
        ($xml -match 'E: profileable') -ne $profile -or
        ($profile -and $xml -notmatch 'android:shell.*0xffffffff')) { throw "Manifest invariant $apk" }
    $zip=[IO.Compression.ZipFile]::OpenRead($apk)
    try {
        $zip.Entries.FullName | Set-Content "$apk.entries.txt"
        if ($zip.Entries.FullName -match '^lib/|junit|hamcrest' -or (Get-Item $apk).Length -gt 9MB) { throw 'Payload' }
    } finally { $zip.Dispose() }
    $xml | Set-Content "$apk.manifest.txt"
}

function Export-Packages {
    $root="$PSScriptRoot/../app/build/outputs/apk"
    $source=Get-Output "$root/$BuildType" $pkg
    $profile=$BuildType -eq 'profile'
    $file=if ($profile) {'mantra-profile.apk'} else {$names[0]}
    $apk="$dir/$file"
    $cert=Sign-Package $source $apk $env:MANTRA_LAB_KEYSTORE
    Test-Manifest $apk $pkg $profile
    $hash=(Get-FileHash $apk).Hash
    $testHash=$null
    if (!$profile) {
        foreach ($name in $names[1..2]) {
            Copy-Item $apk "$dir/$name"
            if ((Get-FileHash "$dir/$name").Hash -ne $hash) { throw 'Copy mismatch' }
        }
        $test=Get-Output "$root/androidTest/qualification" "$pkg.test"
        New-Item -ItemType Directory "$dir/observer" | Out-Null
        $dest="$dir/observer/test.apk"
        if ((Sign-Package $test $dest $env:MANTRA_LAB_KEYSTORE) -ne $cert) { throw 'Observer signer' }
        $testHash=(Get-FileHash $dest).Hash
    }
    @{version=$VersionCode;id=$pkg;type=$BuildType;sha256=$hash;cert=$cert;test=$testHash
      bytes=(Get-Item $apk).Length;native=@()} | ConvertTo-Json | Set-Content "$dir/receipt.json"
}

function Invoke-Adb([string[]]$argv) { Invoke-Checked $adb (@('-s',$Serial)+$argv) }
function Invoke-Shell([string]$line) { Invoke-Adb @('shell',$line) }
function Read-Receipt($path) {
    $record=Get-Content "$path/Artifacts/receipt.json" -Raw | ConvertFrom-Json
    if ($record.type -ne 'qualification' -or $record.id -ne $pkg) { throw 'Wrong package' }
    foreach ($name in $names) {
        if ((Get-FileHash "$path/Artifacts/$name").Hash -ne $record.sha256) { throw 'APK changed' }
    }
    if ((Get-FileHash "$path/Artifacts/observer/test.apk").Hash -ne $record.test) { throw 'Observer changed' }
    $record
}

function Test-Suite($case) {
    $result=Invoke-Shell "am instrument -w -r -e suite $case $pkg.test/org.mantra.reader.app.PhaseInstrumentation"
    if ($result -notmatch 'INSTRUMENTATION_CODE: -1' -or $result -notmatch 'STATUS_CODE: 0') { throw $result }
    if ($result -notmatch 'codeCacheBytes=(\d+)') { throw 'Missing cache measurement' }
    $script:cacheBytes=[long]$Matches[1]
    if ($Lane -match 'ARM32' -and $result -notmatch 'is64=false') { throw 'Expected 32-bit process' }
    if ($Lane -eq 'MOD-ARM64' -and $result -notmatch 'is64=true') { throw 'Expected 64-bit process' }
}

function Test-Installed($record) {
    $info=Invoke-Shell "dumpsys package $pkg"
    if ($info -notmatch "versionCode=$($record.version)\b") { throw 'Version mismatch' }
    $remote=Invoke-Shell "pm path $pkg"
    if ($remote -notmatch '^package:(/[^\s]+\.apk)$') { throw 'Expected single base APK' }
    $copy="$dir/installed-$($record.version).apk"
    Invoke-Adb @('pull',$Matches[1],$copy) | Out-Null
    if ((Get-FileHash $copy).Hash -ne $record.sha256) { throw 'Installed hash mismatch' }
}

function Set-RadioState([int]$off) {
    if ($api -ge 30) {
        $action=if ($off) {'enable'} else {'disable'}
        Invoke-Shell "cmd connectivity airplane-mode $action"
    } else {
        Invoke-Shell "settings put global airplane_mode_on $off"
        $value=if ($off) {'true'} else {'false'}
        Invoke-Shell "am broadcast -a android.intent.action.AIRPLANE_MODE --ez state $value"
    }
    Start-Sleep -Seconds $(if ($off) { 4 } else { 10 })
    if ((Invoke-Shell 'settings get global airplane_mode_on') -ne "$off") { throw 'Airplane state' }
    Invoke-Shell 'dumpsys connectivity' | Out-Null
}

function Test-Device {
    if (!$DedicatedTarget) { throw 'Dedicated target required' }
    if (!$NegativeKeystore) { $NegativeKeystore=Join-Path (Split-Path $env:MANTRA_LAB_KEYSTORE) 'negative.p12' }
    if (!(Test-Path -LiteralPath $NegativeKeystore -PathType Leaf)) { throw 'Supply a disposable -NegativeKeystore before Device' }
    $old=Read-Receipt $PriorArtifactsDir
    if ($old.cert -ne $current.cert -or $old.version -ge $current.version) { throw 'Invalid upgrade' }
    $occupied=(Invoke-Shell "pm list packages $pkg") -match [regex]::Escape($pkg)
    if ($occupied -ne [bool]$Resume) { throw 'Target state differs from requested clean/resume mode' }
    $upgraded=$false
    if ($Resume) {
        $upgraded=(Invoke-Shell "dumpsys package $pkg") -match "versionCode=$($current.version)\b"
        if ($upgraded) { Test-Installed $current } else { Test-Installed $old }
        Test-Suite verify
    }
    $original=Invoke-Shell 'settings get global airplane_mode_on'
    if ($original -notin '0','1','null') { throw 'Unknown network state' }
    try {
        Set-RadioState 1
        if (!$Resume) {
            Invoke-Adb @('install',"$PriorArtifactsDir/Artifacts/$($names[0])")
            Test-Installed $old
            Invoke-Adb @('install',"$PriorArtifactsDir/Artifacts/observer/test.apk")
            Test-Suite seed
        }
        $flavor=if ($Lane -eq 'MOD-ARM64') {$names[1]} elseif ($Lane -match 'ARM32|NONGMS') {$names[2]} else {$names[0]}
        if (!$upgraded) { Invoke-Adb @('install','-r',"$ArtifactsDir/Artifacts/$flavor") }
        Test-Installed $current
        Invoke-Adb @('install','-r',"$ArtifactsDir/Artifacts/observer/test.apk")
        Test-Suite verify
        $wrong=Sign-Package "$ArtifactsDir/Artifacts/$flavor" "$dir/negative.apk" $NegativeKeystore
        if ($wrong -eq $current.cert) { throw 'Negative key must differ' }
        Invoke-Checked $adb @('-s',$Serial,'install','-r',"$dir/negative.apk") -Reject
        Test-Installed $current
        Test-Suite verify
        if ($api -ge 24) {
            $compiled=Invoke-Shell "cmd package compile -f -m speed $pkg"
            if ($compiled -notmatch 'Success') { throw $compiled }
        }
        Invoke-Shell "dumpsys package $pkg" | Set-Content "$dir/package.txt"
        Test-Suite verify
        # Some production images deny shell access to ART output.
        $path=Invoke-Shell "pm path $pkg"
        if ($path -notmatch '^package:(/data/app/[A-Za-z0-9./_=+~-]+)/base.apk$') { throw 'Unexpected installation path' }
        $folder=$Matches[1]
        $bytes=[long]$script:cacheBytes
        try {
            $listing=Invoke-Shell "ls -lR $folder"
            $listing | Set-Content "$dir/size.txt"
            $files=[regex]::Matches($listing,'(?m)^-\S+\s+(?:\d+\s+)?\S+\s+\S+\s+(\d+)\s+[^\r\n]+$')
            if ($listing -match 'denied|No such file' -or $listing -notmatch 'base\.apk' -or
                $listing -notmatch '\.odex' -or !$files.Count) { throw 'Incomplete compiled-code inventory' }
            foreach ($file in $files) { $bytes+=[long]$file.Groups[1].Value }
            "Visible code tree and code cache: $bytes bytes. Confirm ART inventory before acceptance." | Set-Content "$dir/size-summary.txt"
        } catch {
            $_ | Out-String | Add-Content "$dir/open.txt"
        }
        if ($bytes -gt 32MB) { throw 'Installed budget exceeded' }
        foreach ($off in 1,0) {
            if (!$off) { Set-RadioState 0 }
            $network=Invoke-Shell 'dumpsys connectivity'
            $network | Set-Content "$dir/connectivity-$off.txt"
            if ($off -and $network -match 'Active default network:\s*\d+|CONNECTED/CONNECTED') { throw 'Network still active in airplane mode' }
            if (!$off -and $network -notmatch 'Active default network:\s*\d+|CONNECTED/CONNECTED') {
                'No verified connected route. Repeat connected check.' | Add-Content "$dir/open.txt"
            }
            Test-Suite smoke
            Invoke-Shell "am force-stop $pkg"
            Invoke-Shell "am start -W -n $activity"
            Start-Sleep 2
            $processes=Invoke-Shell 'ps'
            if ($processes -match "$pkg\:") { throw 'Child process' }
            $focus=Invoke-Shell 'dumpsys window'
            if ($focus -notmatch "mCurrentFocus=.*$pkg") { throw 'Launcher did not gain focus' }
            Invoke-Shell 'input keyevent BACK'
            Start-Sleep 1
            if ((Invoke-Shell 'dumpsys window') -match "mCurrentFocus=.*$pkg") { throw 'Back failed' }
            Invoke-Shell 'dumpsys netstats detail' | Out-Null
        }
    } finally {
        Set-RadioState ([int]($original -eq '1'))
    }
}

function Get-AppPid {
    $ps=Invoke-Shell 'ps'
    if ($ps -match "(?m)^\S+\s+(\d+)\s+.*\s$([regex]::Escape($pkg))\s*$") { return $Matches[1] }
}

function Measure-Startup($scenario,$index) {
    $tag="P01-$scenario-$index-$([guid]::NewGuid().ToString('N'))"
    if ($scenario -eq 'cold') { Invoke-Shell "am force-stop $pkg" | Out-Null }
    $before=Get-AppPid
    if (($scenario -eq 'warm') -ne [bool]$before) { throw "Unexpected PID $before" }
    # CLEAR_TASK forces a new instance even where launcher Back backgrounds the task.
    if ($api -eq 23) { $clockStart=[double]((Invoke-Shell 'cat /proc/uptime') -split ' ')[0] }
    $start=Invoke-Shell "log -t MantraProbe $tag && am start -W -f 0x10008000 -n $activity"
    if ($start -notmatch 'Status: ok' -or $start -match 'Warning:') { throw $start }
    if ($start -match 'LaunchState: (\w+)' -and $scenario -ne 'first' -and $Matches[1] -ne $scenario) {
        throw "Launch state mismatch: $start"
    }
    $after=Get-AppPid
    if (!$after -or ($before -and $before -ne $after)) { throw 'Process generation changed' }
    $tree=Invoke-Shell 'uiautomator dump /data/local/tmp/mantra-phase01.xml && cat /data/local/tmp/mantra-phase01.xml'
    if ($tree -notmatch 'text="Novels"[^>]*enabled="true"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"') { throw 'No actionable selector' }
    $x=[int](([int]$Matches[1]+[int]$Matches[3])/2)
    $y=[int](([int]$Matches[2]+[int]$Matches[4])/2)
    Invoke-Shell "log -t MantraProbe input-$tag && input tap $x $y" | Out-Null
    if ((Invoke-Shell 'uiautomator dump /data/local/tmp/mantra-phase01.xml && cat /data/local/tmp/mantra-phase01.xml') -notmatch 'No novels in your library') { throw 'Action failed' }
    Invoke-Shell "log -t MantraProbe observed-$tag" | Out-Null
    if ($api -eq 23) { $clockEnd=[double]((Invoke-Shell 'cat /proc/uptime') -split ' ')[0] }
    # API 23 logcat rejects -v monotonic. Keep its threadtime trace, including
    # the date, and reject intervals inconsistent with the uptime bracket.
    $format=@('-v','threadtime')
    if ($api -ne 23) { $format+=@('-v','monotonic') }
    $trace=Invoke-Adb (@('logcat','-b','main','-b','system','-d')+$format+@('-s','MantraProbe:I','ActivityTaskManager:I','ActivityManager:I'))
    $trace | Set-Content "$dir/$tag.log"
    $times=@()
    foreach ($pattern in "MantraProbe\s*: $tag$","Displayed $pkg/","Fully drawn $pkg/","input-$tag$","observed-$tag$") {
        $events=@($trace -split "`n" | ForEach-Object { $_.TrimEnd() } | Where-Object { $_ -match $pattern })
        if (!$events) { throw "Missing $pattern" }
        if ($api -eq 23) {
            if ($events[-1] -notmatch '^(\d\d-\d\d \d\d:\d\d:\d\d\.\d{3})') { throw "Missing time $pattern" }
            $stamp=[datetime]::ParseExact("2000-"+$Matches[1],'yyyy-MM-dd HH:mm:ss.fff',[cultureinfo]::InvariantCulture)
            $times+=$stamp.TimeOfDay.TotalSeconds+86400*$stamp.DayOfYear
        } else {
            if ($events[-1] -notmatch '^\s*\[?\s*(\d+\.\d+)') { throw "Missing $pattern" }
            $times+=[double]$Matches[1]
        }
    }
    if ($api -eq 23 -and [math]::Abs(($clockEnd-$clockStart)-($times[4]-$times[0])) -gt 1.0) {
        throw 'Clock or observer drift'
    }
    if ($times[1] -lt $times[0] -or $times[2] -lt $times[1] -or $times[3] -lt $times[2] -or $times[4] -lt $times[3]) { throw 'Inconsistent marks' }
    [pscustomobject]@{scenario=$scenario;index=$index;pid=$after;frameMs=1000*($times[1]-$times[0])
        drawnMs=1000*($times[2]-$times[0]);observerUpperMs=1000*($times[4]-$times[0])} |
        Export-Csv "$dir/samples.csv" -Append
}

function Measure-Baseline {
    Test-Installed $current
    if ((Invoke-Shell 'settings get global airplane_mode_on') -ne '1') { throw 'Requires offline lab setup' }
    Start-Sleep 180
    if ($IdleCpuOnly) { Measure-IdleCpu; return }
    if ($FirstRun) { Measure-Startup first 1; return }
    foreach ($scenario in 'cold','warm') {
        foreach ($index in -4..30) { Measure-Startup $scenario $index }
        $rows=Import-Csv "$dir/samples.csv" | Where-Object { $_.scenario -eq $scenario -and [int]$_.index -gt 0 }
        foreach ($field in 'frameMs','drawnMs','observerUpperMs') {
            $values=@($rows | ForEach-Object { [double]$_.$field } | Sort-Object)
            "$scenario $field p90=$($values[26])" | Add-Content "$dir/summary.txt"
        }
    }
    Start-Sleep 180
    foreach ($i in 1..30) {
        $timer=[Diagnostics.Stopwatch]::StartNew()
        $memory=Invoke-Shell "dumpsys meminfo $pkg"
        $memory | Set-Content "$dir/pss-$i.txt"
        if ($memory -notmatch '(?m)^\s*TOTAL(?: PSS:)?\s+(\d+)\b') { throw 'No aggregate PSS' }
        "$i,$($Matches[1])" | Add-Content "$dir/pss-kib.csv"
        if ($timer.ElapsedMilliseconds -ge 1000) { throw 'PSS observer overrun' }
        Start-Sleep -Milliseconds (1000-$timer.ElapsedMilliseconds)
    }
    Measure-IdleCpu
}

function Measure-IdleCpu {
    $process=Get-AppPid
    if (!$process) { throw 'Lab app is not running' }
    $tickCommand='getconf CLK_TCK'
    if ($api -eq 23 -and (Invoke-Shell 'getprop ro.product.cpu.abi') -eq 'x86') {
        # No getconf on the AOSP 23 image. Read only AT_CLKTCK from the
        # shell utility's own 32-bit Linux auxiliary vector, never persist it.
        $info=[Diagnostics.ProcessStartInfo]::new($adb,"-s $Serial exec-out cat /proc/self/auxv")
        $info.UseShellExecute=$false
        $info.CreateNoWindow=$true
        $info.RedirectStandardOutput=$true
        $probe=[Diagnostics.Process]::Start($info)
        $reader=[IO.BinaryReader]::new($probe.StandardOutput.BaseStream)
        $rate=0
        try {
            if (!$probe.WaitForExit(10000)) { $probe.Kill(); throw 'Clock probe timeout' }
            if ($probe.ExitCode) { throw 'Clock probe failed' }
            for ($n=0;$n -lt 64;$n++) {
                $key=$reader.ReadUInt32()
                $value=$reader.ReadUInt32()
                if ($key -eq 0) { break }
                if ($key -eq 17) { $rate=$value; break }
            }
        } finally { $reader.Dispose(); $probe.Dispose() }
        if ($rate -lt 1 -or $rate -gt 100000) { throw 'No clock rate' }
        $tickCommand="echo $rate"
    }
    foreach ($i in 1..10) {
        $ticks=Invoke-Shell "$tickCommand && cat /proc/$process/stat && cat /proc/uptime && sleep 30 && cat /proc/$process/stat && cat /proc/uptime"
        $ticks | Set-Content "$dir/cpu-$i.txt"
        $lines=@($ticks -split "\n" | Where-Object { $_.Trim() })
        if ($lines.Count -ne 5 -or !$process) { throw 'CPU counters unavailable' }
        $a=$lines[1] -split ' '
        $b=$lines[3] -split ' '
        if ($a[21] -ne $b[21] -or $a[0] -ne $process) { throw 'Process changed' }
        $elapsed=[double]($lines[4].Split(' ')[0])-[double]($lines[2].Split(' ')[0])
        $delta=[long]$b[13]+[long]$b[14]-[long]$a[13]-[long]$a[14]
        "$i,$(1000*$delta/[int]$lines[0]/$elapsed)" | Add-Content "$dir/cpu-ms-per-sec.csv"
    }
}

try {
    if ($Mode -eq 'Artifacts') { Export-Packages }
    else {
        if (!$Serial -or $Lane -notin 'A23-ARM32','GO-ARM32','MOD-ARM64','AOSP-NONGMS','EMU-API23','EMU-MODERN') { throw 'Select a target and lane' }
        $current=Read-Receipt $ArtifactsDir
        $api=[int](Invoke-Shell 'getprop ro.build.version.sdk')
        $virtual=(Invoke-Shell 'getprop ro.kernel.qemu') -eq '1' -or $Serial.StartsWith('emulator-')
        if ($virtual -ne $Lane.StartsWith('EMU-') -or $api -lt 23 -or
            ($Lane -in 'EMU-API23','A23-ARM32' -and $api -ne 23) -or
            ($Lane -eq 'GO-ARM32' -and $api -notin 26..28) -or
            ($Lane -eq 'MOD-ARM64' -and $api -lt 36) -or
            ($Lane -eq 'EMU-MODERN' -and $api -lt 34)) { throw 'Ineligible lane' }
        foreach ($cmd in 'getprop','cat /proc/meminfo','df /data','dumpsys battery','dumpsys display','pm list packages com.google.android.gms') {
            Invoke-Shell $cmd | Out-Null
        }
        if ($api -ge 24) { Invoke-Shell 'getconf PAGE_SIZE' }
        else { Invoke-Shell 'cat /proc/self/smaps' | Out-Null }
        $abi=Invoke-Shell 'getprop ro.product.cpu.abilist'
        if ($Lane -in 'A23-ARM32','GO-ARM32' -and ($abi -notmatch 'armeabi-v7a' -or $abi -match '64')) { throw 'Not ARM32 userspace' }
        if ($Lane -eq 'MOD-ARM64' -and $abi -notmatch 'arm64-v8a') { throw 'Not ARM64' }
        if ($Lane -eq 'AOSP-NONGMS' -and (Invoke-Shell 'pm list packages com.google.android.gms')) { throw 'GMS present' }
        $current | ConvertTo-Json | Set-Content "$dir/target.json"
        if ($Mode -eq 'Device') { Test-Device } else { Measure-Baseline }
    }
    "Completed $Mode $Lane. Review raw observations before qualification." | Set-Content "$dir/status.txt"
} catch {
    $_ | Out-String | Set-Content "$dir/status.txt"
    throw
}
