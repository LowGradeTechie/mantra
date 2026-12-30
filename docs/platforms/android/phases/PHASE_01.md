# Android Phase 01 · Build, packages and verification

> Run Android checks only on the [emulator profiles](../ROADMAP.md#emulator-verification). Use the linked measurement rules for phase exit.

Run all of Phase 01 in one chat. Work through every ordered task and verification step. Save evidence at each checkpoint and continue automatically. If blocked, finish independent work in this phase and record what remains open. Stop at the phase boundary.

Implement only on explicit authorization after the planning readiness handoff. This brief establishes a repeatable Android build and offline launch baseline, the package inspection path and emulator evidence for later phases. The visible result is a usable ordinary local empty-state screen titled Library with an accessible media selector for Comics and Novels. It carries an explicit empty label for each choice, supports system Back and runs offline without account, network, storage scan or decoder. It is a foundation screen. Phase 04 owns the production presentation and Phase 06 owns populated Library.

Apply the [A05 platform checks](../../../planning/audits/STAGE_09_A05.md) for P01-A and P01-C at their assigned acceptance gates.

## Prerequisites

- No dependency phase. Verify the source roots, existing work, [Android build contract](../ARCHITECTURE.md#build-and-distribution), [module edges](../ARCHITECTURE.md#dependency-direction-and-ownership), and [stack evidence](../../../planning/research/ANDROID_STACK_EVIDENCE.md#artifact-and-implementation-inspection) before bootstrapping. Check [requirements and origin](../../../shared/REQUIREMENTS_MATRIX.md#stage-08-android-delivery-assignments) and the [benchmarks](../PERFORMANCE.md#setup-and-harness).
- Provision JDK 17, Gradle 8.13 binary ZIP with the published digest, SDK command-line tools, Platform Tools, Android SDK 36, Build Tools 35.0.0, accepted SDK licenses and access to Google Maven and Maven Central. Capture actual SDK platform revision, Platform Tools, command-line tools and JDK version. Use PowerShell 7 for the example verification scripts and adb with a single selected test target for connected Gradle work.
- Release owner supplies any eventual production ID and signing identity through OPEN-011. Use a reusable disposable lab signer outside the checkout now. Emulator QA owns OPEN-005/LIM-005 and records the API 23 and modern AOSP configurations. [Open gates](../../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#open-gates-and-owners)
- Scope excludes product persistence, real isolated services, provider or cloud traffic, production visual assets, JNI, wheel motion and public publication. Later features exercise the wider PERF-01/02 workloads once their real entry points exist.

## File scope

Paths are from the workspace root, except where a base directory is given. Existing valid files are reconciled in place.

| Task | Files to create or modify |
| --- | --- |
| Build and resolution | Under `platforms/android/`, create `settings.gradle`, `build.gradle`, `gradle.properties`, `.gitignore`, `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.jar`, `gradle/wrapper/gradle-wrapper.properties`, `gradle/verification-metadata.xml`, and `app/build.gradle`, `storage-android/build.gradle`, `sources-android/build.gradle`, `ui-android/build.gradle`. Each project gets its generated `gradle.lockfile` if it has locked configurations. Pin AGP on the root buildscript classpath and lock it into `buildscript-gradle.lockfile`. Create `shared/domain/build.gradle` and its `gradle.lockfile`. |
| App and entry points | Under `platforms/android/app/`, create `src/main/AndroidManifest.xml`, `src/profile/AndroidManifest.xml`, `src/main/java/org/mantra/reader/app/MantraApplication.java`, `MainActivity.java` and `ProcessRole.java` in that Java directory, `src/main/res/values/strings.xml`, `src/main/res/values/themes.xml` and `proguard-rules.pro`. Under `platforms/android/`, each of the three Android library projects has only its own `src/main/AndroidManifest.xml` as an initial main-source marker. P02-C owns actual backup XML resources. |
| Harness and acknowledgments | Under `platforms/android/`, create `app/src/androidTest/java/org/mantra/reader/app/PhaseInstrumentation.java` and `Phase01DeviceCases.java` in the same directory, `app/src/test/java/org/mantra/reader/app/ProcessRoleTest.java`, and `verification/Test-Phase01.ps1`. The harness keeps evidence under the caller's external `MANTRA_EVIDENCE_DIR`, one directory per build/lane/case. Record artifact references and status in the Android state, progress and matrix after implementation work. |

Per-variant APKs and logs are generated build/evidence outputs. Local SDK settings, Gradle caches, test keys and signed files stay outside versioned sources. Add no other production module.

## Ordered tasks

### P01-A · Bootstrap wrapper and lock the module graph

1. Generate the wrapper twice with the verified 8.13 ZIP's Gradle, then set and verify `distributionSha256Sum`. Independently check the committed wrapper JAR digest before running it. Capture runtime versions. Use Groovy build files, a root Google/Central repository policy with subproject repositories rejected, Java toolchain 17 and portable `--release 8`. Set compile/target 36, min 23 and Build Tools 35.0.0 for the Android graph. Fail lint for NewApi and manifest errors. [AGP 8.13 compatibility](https://developer.android.com/build/releases/agp-8-13-0-release-notes) · [Published Gradle checksums](https://gradle.org/release-checksums/)
2. Bind :app to :domain and all three Android libraries. Android libraries depend on :domain, with RecyclerView 1.4.0 only in :ui-android and OkHttp 5.3.2 Android variant and jsoup 1.24.1 only in :sources-android. Configure desugaring `desugar_jdk_libs_nio:2.1.5` for the final app DEX and source library compilation where AGP requires it. Verify accepted transitive versions and the Android variant against the architecture table. JUnit 4.13.2/Hamcrest 1.3 are host-test only. Each library uses its own namespace under `org.mantra.reader` (`storage`, `sources`, `ui`). Domain Java root is `shared/domain/src/main/java/org/mantra/domain/`. Keep it Android-free. Test the graph and class version in the build because early empty libraries offer little behavioral coverage.
3. Use strict locks on resolvable project and buildscript configurations and strict SHA-256 verification of resolved artifacts and metadata. Create root task `resolveLockedDependencies` for the resolvable lock-enabled configurations, plus `verifyBuildGraph` for direct edges, allowed variants, selected pins, host-only dependencies and platform-free domain. Resolve actual APK, test and lint configurations in enrollment so artifacts accessed inside AGP tasks are checked too. Review origins and independent publisher checksums or signatures when supplied. Record any dependency whose trust is limited to reviewed repository/TLS evidence. Retain resolved dependencies and license/notice inventory, including the AGP build graph, separately from the packaged artifact inventory. [Dependency locking](https://docs.gradle.org/current/userguide/dependency_locking.html) · [Gradle dependency verification](https://docs.gradle.org/current/userguide/dependency_verification.html)

### P01-B · Establish process roles and signed package qualification

1. Export only the launcher Activity. Block automatic OkHttp and ProfileInstaller Startup metadata and remove an unused initializer provider if the merged inventory proves it has no other owner. Default release trust uses platform verification and disallows cleartext. Avoid network permission, GMS, background work and cloud credentials in this phase. Disable OS backup now, with explicit per-path exclusions added in Phase 02. Application init is role-neutral. MainActivity attaches the UI on use. Define the reserved role labels for future evaluator and codec entry points, but leave their component manifests and actual isolation probes to Phases 05/13. Unknown roles take the inert path. On the API floor avoid hidden process-name APIs. Use the explicit entry point for initialization. Test component allowlist plus role transitions without adding an artificial service.
2. Keep Java namespace `org.mantra.reader.app` and default APK identities `org.mantra.reader.sandbox.dev` for debug, `org.mantra.reader.sandbox.lab` for qualification/profile and `org.mantra.reader.sandbox.unregistered` for the unsigned release check. Bind an owner-approved production ID for the release build type only through AGP's variant property when supplied via `mantraProductionApplicationId`. Production signing and registration stay with the release owner. Use R8 full shrinking and resource shrinking in release, qualification and profile with the same keep rules. Both lab types consume release variants of Android libraries via matching fallbacks. Add shell profiling only in `profile` through its manifest overlay. Keep debug instrumentation separate from main sources. [AGP application ID property](https://developer.android.com/reference/tools/gradle-api/8.13/com/android/build/api/variant/ApplicationVariant)
3. Build one unsigned qualification APK with `mantraVersionCode` (positive integer, default 1 for lab). The harness aligns and signs it once with the lab key, enables v1/v2/v3 and verifies support at API 23 and modern Android. Hash the signed APK and make byte-identical copies named `mantra-arm64-v8a.apk`, `mantra-armeabi-v7a.apk`, `mantra-universal.apk`. Report an empty `lib/` inventory and explain DEX portability. Verify final manifests, certificate SHA-256, installed size, no optional components or test payload and release R8 smoke. Use per-version evidence directories and install with `adb install -r` for same-ID/signer upgrades on lab devices. Verify versions and a retained app-owned local test marker placed and read by the same-signer separate instrumentation package. Unrelated or wrong-signer APKs must be rejected without uninstalling the test target. Native filtered builds and production certificates are separate later gates. [APK Analyzer](https://developer.android.com/tools/apkanalyzer) · [APK signing and verification](https://developer.android.com/tools/apksigner)

### P01-C · Prove baseline readiness and record emulator lanes

1. Provide a small platform `android.app.Instrumentation` runner for API 23 and up, with explicit suites and standard per-test status codes. Default `testBuildType` is debug. Allow `-PmantraTestBuildType=qualification` to build a separate instrumented test APK for installed-size/upgrade checks. The harness signs that APK with the lab signer and runs it only outside timed trials. Use no instrumentation library in main. Keep startup probing external for signed runs. Call `reportFullyDrawn()` after a presented, focusable and actionable local state. Record device launch request and system first-frame/fully-drawn events plus a separate observed first usable action. Treat absent or inconsistent observer marks as invalid samples and investigate the measurement setup. [Android startup metrics](https://developer.android.com/topic/performance/vitals/launch-time)
2. Implement `Test-Phase01.ps1` with modes `Artifacts`, `Device` and `Baseline`. It checks every external process result, synthesizes no timings, and records failures and preconditions. All modes take `-EvidenceDir`. Artifacts takes `-VersionCode` and `-BuildType qualification|profile` and uses prebuilt APKs, including the qualification test APK when built. Discover the unique output via AGP output metadata rather than choosing the newest file. Emit the three named APKs (qualification), a visibly named profile APK (profile), manifest, SHA, version and certificate. Device/Baseline take `-Serial`, `-Lane`, `-ArtifactsDir` pointing to a signed qualification receipt. Device also accepts `-PriorArtifactsDir` for upgrade checks. Device records `getprop`, package/ABI, process bitness, page size, storage and presence/absence of GMS. Smoke-test both empty media and Back in airplane mode, repeat on a connected test network to observe zero startup requests, check no child initialization, and verify install/upgrade. Use the [lane definitions](../ROADMAP.md#emulator-verification), using API 23 and API 36 for this DEX-only baseline. Ineligible or unavailable cells carry reasons and owners.
3. Baseline samples the signed qualification APK on the reference lanes using [the Android measurement protocol](../PERFORMANCE.md#measurement-protocol). Save five warmups and 30 measured samples per startup scenario (cold and genuine warm re-created Activity, same PID), a separate post-reboot/first-run series, and stabilized PSS after three minutes. Keep time zero and the fully drawn mark on the same monotonic timeline, and retain raw startup logs, package inventory, compilation state and APK/device identity. Collect CPU/PSS on separate runs so observers do not bias startup. Report installed APK/native/compiled-code and code-cache bytes after a fixed compilation scheme. Pair OS-reported app-code inventory with the same-signer non-timed code-cache observer. If a floor emulator cannot expose a complete code inventory, keep that size observation open with the missing component. Use release-equivalent profile only to attribute a result. Document the two empty media switches and the baseline's scope, then keep Phase 02+ workloads queued for their own features.

## Verification commands

Run from the workspace root on Windows. Provision `JAVA_HOME`, `ANDROID_HOME`, `MANTRA_EVIDENCE_DIR` and `MANTRA_DEVICE_SERIAL` first. The artifact harness also expects the disposable `MANTRA_LAB_KEYSTORE`, `MANTRA_LAB_KEY_ALIAS` and `MANTRA_LAB_KEYSTORE_PASSWORD` in its private environment. Use a single-password disposable PKCS12 key. Keep values out of command output and history. Set `MANTRA_LANE` to `EMU-API23` or `EMU-MODERN` to match the AVD. Only run Device/Baseline on dedicated emulator targets where changing the network and app install state is allowed.

```powershell
$ErrorActionPreference = 'Stop'
$PSNativeCommandUseErrorActionPreference = $true
Set-Location platforms/android
$sdkManager = Join-Path $env:ANDROID_HOME 'cmdline-tools/latest/bin/sdkmanager.bat'
& $sdkManager 'platforms;android-36' 'build-tools;35.0.0' 'platform-tools'
& "$env:JAVA_HOME/bin/java.exe" -version
```

For initial wrapper creation only, set `MANTRA_GRADLE_ZIP` to the downloaded official binary ZIP and run from `platforms/android` after creating a root-only `settings.gradle` with `rootProject.name = 'mantra-android'`. Add the full module graph after wrapper verification.

```powershell
$zipDigest = '20f1b1176237254a6fc204d8434196fa11a4cfb387567519c61556e8710aed78'
if ((Get-FileHash -LiteralPath $env:MANTRA_GRADLE_ZIP).Hash -ne $zipDigest) { throw 'Gradle ZIP mismatch' }
$bootstrap = Join-Path ([IO.Path]::GetTempPath()) ('mantra-bootstrap-' + [guid]::NewGuid())
Expand-Archive -LiteralPath $env:MANTRA_GRADLE_ZIP -DestinationPath $bootstrap
& (Join-Path $bootstrap 'gradle-8.13/bin/gradle.bat') wrapper --gradle-version 8.13 --distribution-type bin --gradle-distribution-sha256-sum $zipDigest
& (Join-Path $bootstrap 'gradle-8.13/bin/gradle.bat') wrapper --gradle-version 8.13 --distribution-type bin --gradle-distribution-sha256-sum $zipDigest
```

For every fresh source checkout, verify before invoking the wrapper.

```powershell
$zipDigest = '20f1b1176237254a6fc204d8434196fa11a4cfb387567519c61556e8710aed78'
$jarDigest = '81a82aaea5abcc8ff68b3dfcb58b3c3c429378efd98e7433460610fecd7ae45f'
if ((Get-FileHash gradle/wrapper/gradle-wrapper.jar).Hash -ne $jarDigest) { throw 'Wrapper JAR mismatch' }
if ((Get-Content gradle/wrapper/gradle-wrapper.properties) -cnotcontains "distributionSha256Sum=$zipDigest") {
    throw 'Gradle distribution digest missing or changed'
}
.\gradlew.bat --version
```

On first enrollment only, after implementing the build and variant tasks, run the following from `platforms/android`. Retain the reviewed lock entries for both test build types if the second enrollment omits the first test configuration. Review generated locks and metadata before the ordinary verification.

```powershell
.\gradlew.bat resolveLockedDependencies :domain:test :app:testDebugUnitTest :app:lintDebug :app:assembleDebugAndroidTest :app:assembleRelease :app:assembleQualification :app:assembleProfile --write-locks --write-verification-metadata sha256
.\gradlew.bat -PmantraTestBuildType=qualification resolveLockedDependencies :app:assembleQualificationAndroidTest --write-locks --write-verification-metadata sha256
```

Run verification with a fresh writable Gradle user home and a clean project build. Keep the previous Gradle home out of this particular PowerShell session, then use the newly populated cache for the offline replay. Use the fresh online run to qualify repository resolution and the offline run to verify the populated cache and locks.

```powershell
$env:GRADLE_USER_HOME = Join-Path ([IO.Path]::GetTempPath()) ('mantra-gradle-' + [guid]::NewGuid())
.\gradlew.bat clean verifyBuildGraph :domain:test :app:testDebugUnitTest :app:assembleDebug :app:lintDebug :app:assembleRelease :app:assembleProfile
.\gradlew.bat --offline clean verifyBuildGraph :domain:test :app:assembleDebug :app:lintDebug :app:assembleRelease
$env:ANDROID_SERIAL = $env:MANTRA_DEVICE_SERIAL
$adb = Join-Path $env:ANDROID_HOME 'platform-tools/adb.exe'
& $adb devices -l
.\gradlew.bat :app:connectedDebugAndroidTest
$prior = Join-Path $env:MANTRA_EVIDENCE_DIR 'phase01/v1'
$current = Join-Path $env:MANTRA_EVIDENCE_DIR 'phase01/v2'
.\gradlew.bat -PmantraTestBuildType=qualification -PmantraVersionCode=1 :app:assembleQualification :app:assembleQualificationAndroidTest
.\verification\Test-Phase01.ps1 -Mode Artifacts -BuildType qualification -VersionCode 1 -EvidenceDir $prior
.\gradlew.bat -PmantraTestBuildType=qualification -PmantraVersionCode=2 :app:assembleQualification :app:assembleQualificationAndroidTest
.\verification\Test-Phase01.ps1 -Mode Artifacts -BuildType qualification -VersionCode 2 -EvidenceDir $current
# Device requires an authorized clean target.
$laneResults = Join-Path $env:MANTRA_EVIDENCE_DIR ('phase01/' + $env:MANTRA_LANE)
.\verification\Test-Phase01.ps1 -Mode Device -DedicatedTarget -Serial $env:ANDROID_SERIAL -Lane $env:MANTRA_LANE -ArtifactsDir $current -PriorArtifactsDir $prior -EvidenceDir $laneResults
.\verification\Test-Phase01.ps1 -Mode Baseline -Serial $env:ANDROID_SERIAL -Lane $env:MANTRA_LANE -ArtifactsDir $current -EvidenceDir $laneResults
```

Use `./gradlew` for the corresponding Gradle entry points on Unix. The sequence targets the exact harness to be created by this phase. A missing SDK/device line is a recorded failed prerequisite. Persist Gradle test/lint output, merged manifests, R8 map, dependency/notice inventory, artifact receipts, unfiltered adb/device output and measurement summaries with build and ABI IDs.

## Acceptance and requirement IDs

Apply [A06 performance checks](../../../planning/audits/STAGE_09_A06.md) for P01-B, P01-C.

Apply the [A04 platform checks](../../../planning/audits/STAGE_09_A04.md) for the U-PLT-001 through U-PLT-011 rows assigned here. Record missing device or provider proof separately.

| Checkpoint | Assigned delivery IDs | Required result |
| --- | --- | --- |
| P01-A | U-PLT-005, U-PLT-013, U-PLT-014, U-PLT-015 | Verified wrapper/runtime and resolution, fresh online and locked offline clean builds and lint pass. Zero unexpected project edges, dynamic/replaced pins, Android classes in the portable surface or test dependencies packaged in release. Runtime portability remains subject to its feature suites. |
| P01-B | U-PLT-001, U-PLT-002, U-PLT-003, U-PER-004 | Merged/built manifests show min 23 and target 36, only the launcher exported, zero unwanted Startup initializers or production test/profile entries. Exactly three signed DEX output names with the same SHA/cert/ID/version, zero lib entries and each ≤9 MiB. Matching ART/ABI lanes install and upgrade without losing the marker, wrong signer denied. Installed code, resources and code cache ≤32 MiB per qualified lane. |
| P01-C | U-PLT-004, U-PLT-006, U-PLT-007, U-PLT-008, U-PLT-009, U-PLT-012, U-PER-001, U-PER-002 | Application responds offline in both media on API 23 and modern AOSP emulators without GMS. Zero startup network, DB scan or optional feature initialization. PERF-01/02 applicable weak-lane baseline p90 cold first frame ≤1.8 s, cold usable ≤2.8 s, warm usable ≤900 ms, stabilized aggregate PSS ≤50 MiB. Report settled idle CPU ≤6 CPU-ms/s where measured and keep first-run/observer evidence distinct. |

The later full-product and public-release qualification remains open under the respective delivery owners. Compare later affected traces against this matched baseline using the [regression thresholds](../PERFORMANCE.md#measurement-protocol). Phase completion requires the published exit, including required lane evidence. If emulator images, full scope access or production identity are outstanding, preserve positive lab evidence and the specific open cell. Verify process bitness and collect timings directly on each AVD.

## Regression checks from the readiness audit

- P01-A · Rebuild warm cache offline and compare dependency verification with clean online resolution.
- P01-B · Inspect merged exports and signer across all three artifacts before installation.
- P01-C · Kill networking on API 23 and relaunch both empty roots, retain emulator receipts.

## Interruption recovery

1. Re-read [state](../STATE.md), [progress](../PROGRESS.md), this file and the exact archived implementation command. Verify toolchain, actual build files, source fingerprint and last linked receipts. Reproduce the smallest build or smoke before trusting a recorded check.
2. After an interrupted bootstrap, validate both wrapper hashes and lock/verification changes. Rerun the current command against intact source and verified distribution. Use a clean cache to isolate corrupt downloads. Verify artifact provenance before re-enrolling a changed checksum.
3. After interrupted signing or adb work, verify the package, certificate and version on the device before resuming. Preserve existing lab signer and prior APK, restart an incomplete sample with the same emulator state, and annotate invalid samples without replacing valid slow measurements. Never remove a conflicting installation to manufacture an upgrade pass.
4. Persist first unfinished task, exact command, artifact/version, test/lane, failed invariant, open evidence owner in Android state and progress. Update the assigned matrix rows as behavior/verification changes. Stop at this phase's boundary after its published exit, and make Phase 02 recheck the wrapper, package and API 23 capability. Stage 09 readiness stays in planning.
