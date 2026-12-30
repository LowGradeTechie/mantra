# Phase 02 verification log

[Command](../../planning/prompts/android_phase_02_20261228_184651_182.txt) · [Acceptance](phases/PHASE_02.md) · [Emulator amendment](ROADMAP.md#emulator-verification)

## History

2026-12-28 · Android 02 · [Command](../../planning/prompts/android_phase_02_20261228_184651_182.txt) · P02-A active, B/C pending. Phase 01 source hashes and signed v1 universal hash match. Offline graph, app unit, debug and runner build passed (LOCALAPPDATA/Mantra/P02-1228/pre.log), M23 smoke passed. Repeat M36T smoke after boot, then implement scope and receipt tests. QA owns emulator proof.

2026-12-28 · Android 02 · M36T API 36 x86_64 and M23 API 23 x86 debug smoke status 0 (preemulator-5556.log, preemulator-5530.log, am instrument -w). M36 lacked C drive space, used existing M36T. P02-A U-PER-007 scoped ports written, admission and transaction tests next.

2026-12-28 · Android 02 · P02-A U-PER-007 · Offline :domain:test and storage-android dependency locking passed (locks.log). Added typed settings, scoped command digests, bounded priority dispatch and transaction receipts. P02-B now wiring split DDL and migration checks before integrated tests. No runtime credit yet.

2026-12-28 · Android 02 · P02-A/B U-PER-007/014, U-CAT-012/013, U-INC-003/004 · :domain:test :storage-android:testDebugUnitTest passed offline (unit.log). Host SQLite split assets matched 46/50/66 and 37/41/46 counts with no forward references. Schema manifests, validation, transactional v3 choices and lazy ordinary entry wired. Next verify both framework lanes and P02-C isolation.

2026-12-28 · Android 02 · P02-B/C · M36T debug b4 Upgrade/Scope status 0, WAL, six upgrade paths, ten invalid controls, key loss and ciphertext swap, hardware=false. b3 read-pool synchronous check failed, b4 tests the writer under transaction. Added repair cursor and external cut cases, repeat both profiles. P02-C U-PLT-010, U-CAT-023/024, U-INC-001–004 and U-SYN-017/020 remain under test.

2026-12-28 · Android 02 · P02-A/B/C · M23 x86 debug b5 smoke, Upgrade and Scope status 0, WAL, software-backed Keystore. API 23 bmgr lacks backupnow, use backup plus service state. Added full-page cap fault and reduced schema normalization overhead. Qualification, cut and matched benchmarks pending.

2026-12-28 · Android 02 · P02-B/C · b5 M36T force-stop one trial each across migration, open, write before/after, vault publish/revoke passed (358–2210 ms). Host structural rollback/commit checks 12/12 host-sql.log. b6 M36T full fault failed to constrain writer, move max_page_count to upgrade transaction. Repeat final builds. Preserved installed lab v2 hash matches prior 5ACFF516, use signed version 3 for no-loss upgrade.

## Reproduction

From platforms/android in PowerShell 7 use the external lab environment. Keep original evidence and supply new output directories. The v1 package is for artifact inspection. The emulator already has the Phase 01 version 2 package. Use a lab-signed version 3 update to preserve its marker. Never clear a profile to pass a test.

```powershell
$d="$env:LOCALAPPDATA/Mantra/P01-1227"
. "$d/env.ps1"
$env:GRADLE_USER_HOME="$d/fresh"
$e="$env:LOCALAPPDATA/Mantra/P02-1228"
.\gradlew.bat --offline verifyBuildGraph :domain:test :storage-android:testDebugUnitTest :app:testDebugUnitTest :app:assembleDebug :app:assembleDebugAndroidTest :app:lintDebug :app:assembleRelease
.\gradlew.bat --offline -PmantraTestBuildType=qualification -PmantraVersionCode=3 :app:assembleQualification :app:assembleQualificationAndroidTest
```

Use the brief's signing and test commands with the matching version and artifact directory. One AVD at a time, M23 on emulator-5530, M36T on emulator-5556. The one-trial diagnostic uses -Trials 1, the required suite defaults to 20. The qualification observer uses app/qualification.pro to retain unlinked storage ports. Production release has no observer rules. The external directory contains command logs, per-case outputs and APK receipts. Host results never establish Android timing, durability or Keystore behavior.

## Ownership

- P02-A · U-PER-007. Data owner verifies scoped commands, idempotence, conflict, foreground reservation, cancellation, generation and callback ordering.
- P02-B · U-PER-007/014, U-CAT-012/013, U-INC-003/004. Data owner verifies immutable DDL, cross-row checks, saved positions, activity and manifest repair. QA owns PERF-03/10, constrained emulators, original bytes and independent cut review.
- P02-C · U-PLT-010, U-CAT-023/024, U-INC-001–004, U-SYN-017/020. Security and lifecycle owners verify grant generations, scope directories, transport exclusions, vault cuts and recovery. OPEN-005/LIM-005 and OPEN-007 remain applicable. No product export, grant provisioning, private UI or Phase 03 work.


## Build checks

- b6.log · offline brief task list, 341 tasks, passed. Five XML host test cases across domain, storage and app passed. Lint reported zero errors and one existing launcher-icon warning. Unsigned release 231586 bytes. Qualification lab version 1 receipt in signed3/Artifacts, CE7EA75C252A07DF5B9AD812957D944F82AA8ACFF30F630A74914E3B63803C4F, 258301 bytes, DEX only. The three ABI labels do not establish ARM execution. Compiled manifest confirms allowBackup false and both resources. The aapt xmltree outputs compiled-4j.xml.txt and compiled-Qq.xml.txt verify all nine exclusions per applicable section. No D2D transport was advertised.
- M36T direct b6 Scope passed including revoke and reissue. LocalTransport backupnow denied, see backup36.log. The b6 full control incorrectly set the page limit outside the writer. Test-only correction uses the actual upgrade transaction. The installed lab app before36.apk hashed to Phase 01 version 2. Version 3 first attempt hit a Windows lock on classes.dex. Retried after stopping the dedicated Gradle daemon. No production key or permission change.
- Sources and test inputs are pinned externally in sources.sha256. The test-only v1 runner may precede the writer limit correction. Use the new version 3 receipt and its exact matching observer for runtime verification.

- qual-v3b.log passed, signed-v3/Artifacts 8A642AEB818EDB4F6A2AA133784885800E64B9F34E7CA4585729367FCB9400A3. DEX inspection confirmed both signed3 and signed-v3 observers contained the corrected writer page limit. connected36.log passed one smoke. Upgrade-66ebe1d4 and Scope-4fddd7de passed M36T, including full, revocation and renewed grant.
- Perf03-607e50d5 on M36T · 100 samples, p95 milliseconds for first Library 0.266, chapters 0.270, keyset 0.305, favorite 7.221, progress 3.678 and helper reopen plus Library 45.537. Plans used library_seek and chapter_seek. Closed size 25,264,128 bytes. Combined setup/process PSS 11,814 to 37,361 KiB exceeds 8 MiB growth. Do not claim the matched viewport threshold from this run. Repeat using a separate process per fixture and report both readings.

- observer.log · Recompiled the observer only to measure a matched 40-row viewport outside the bulk fixture generation process and exercise two additional grant boundaries. The app hash remained 8A642AEB818EDB4F6A2AA133784885800E64B9F34E7CA4585729367FCB9400A3. The matching observer in observer/Artifacts is B894F0ED8CF65AE0608BF302B1A46E49CAC2E8F1EDD3F31F472A5D40661B3A7F. Use observer-sources.sha256. Test-Phase02.ps1 -Suite Perf03 now expects this observer.
- Perf03-bb307ffd on M36T · PSS medians from five independent observer processes per size were 7,593 and 7,591 KiB (−2 KiB). The bulk producer still used 11,820 and 37,349 KiB. This does not qualify a product import path. Library, chapter, keyset, favorite and progress p95 were 0.904, 0.753, 1.217, 9.831 and 5.119 ms. Helper reopen plus query p95 23.051 ms. Idle size 25,235,456 bytes. Opening a fresh helper does not flush the OS page cache. The first Phase 01 regression attempt was obscured by an emulator System UI ANR, no performance credit. Wait returned the app and both selectors. Repeat in regression36b.
- The optional planning trace regression reported all 287 requirements, 75 tasks and 771 edges intact. check_stage09.py failed the existing STAGE_09_TRACE.csv equality check. trace-diff.txt isolates 43 brief acceptance text changes since the emulator amendment (including U-PER-014 through other phases). No assignment, scope, source wording or dependency difference. Planning owner to reconcile historical CSV against the amended briefs. Phase 02 has not rewritten historical planning results.

- regression36b/Baseline · 5 warmups and 30 measurements each, p90 cold frame 1931 ms, drawn 2289 ms, warm frame 355 ms, drawn 985 ms. Above weak frame and warm drawn targets on M36T. UIAutomator interaction upper bounds 8646 and 7100 ms include two dumps. 30 PSS samples averaged 23463 KiB, peak 29385 KiB. Ten 30-second CPU windows registered zero ticks. The observer separates dispatch and observed text, no independent usable-time claim.
- API 23 Upgrade-3d4e7677 and Scope-cd31cf31 passed updated fixtures with page limit, renewed generation, software key and inactive backup manager. adb wm clamped the requested override from 720 to 640 pixels width on the initial M23 screen, 1 GiB. These are functional tests.
- Modern Cuts-c5145f33 · 50 passed, then case 51 (writeBefore, v1, private, reboot) had a test process startup ANR before the runner emitted its start, exit36.log. Preserved raw DB, WAL and SHM under cut51. Read-only copy v3 quick_check ok, no FK failures, one receipt, zero preferences and locator hex 00FF01/00FF02. Direct retry on the same original UUID e1d2f64f-9b82-43fc-a9f5-490cc04e6bd8 passed at 373 ms in cut51/retry.log. Keep the original startup failure open. Separate emulator workloads after memory pressure. Resume bounded cut ranges with -FirstCut and -LastCut against the same observer build.

- API 23 Cuts-28511be6 · all 160 debug trials completed. 20 per boundary across both seeds and both persistent profiles. Each boundary includes 5 force-stops, 5 deliberate crashes, 5 OS kills and 5 emulator reboots. Direct DB recovery, schema and golden-fact checks averaged 92.575 ms, maximum 637 ms. Starts after instrumentation begins, excluding emulator startup and subsequent vault operations. The precommit writer fault uses SQL fixture statements, separate from the actual settings-port receipt race. The API 23 endpoint is AOSP x86, measured MemTotal 1,030,740 KiB. Modern M36T is AOSP x86_64, MemTotal 2,019,280 KiB. Both profiles used host SwiftShader and 60 Hz AVD settings.
- Debug source output pinned by APK 10430F071CF017C2B308138489F6A99C630302A05D49E77F508692DC7A10050F and observer A35D72E84F3FD3EF81B7EF6C0318D6C9255CEA2CC96F93D313048E4AF9F61D79. connected23.log passed one test. Initial API 23 Perf03-5d73600b used physical AVD geometry 720×1280 but retained the 640-wide override. Warm SQL and transactions passed, viewport delta 10 KiB. Reset override and confirm 720×1280 in size23final.txt for the next repeat. Verification script gained cut-range options after the previous source pin.

- Perf03-9989a6d7 · M23 720×1280 verified in size.txt. 10k p95 milliseconds 1.521 Library, 1.169 chapter, 1.961 keyset, 3.694 favorite, 4.466 progress and 23.037 helper reopen plus Library. 25,268,224 bytes. Fresh-process median viewport growth 16 KiB. Indexed seeks, no temporary sort. Bulk producer PSS 10,028 and 13,810 KiB.
- Phase 01 regression dependency repair · Original API 23 logcat rejected -v monotonic and getconf was absent. Updated verification/Test-Phase01.ps1 to retain API 23 threadtime with per-sample uptime guard and trim log markers. Verified saved23trace.txt parser on all five events. On AOSP x86 only, read AT_CLKTCK from the probe process auxiliary vector instead of assuming a clock rate. No raw vector is persisted. Added -IdleCpuOnly continuation so the completed startup and memory windows remain distinct. No product behavior changes.
- regression23b/Baseline · 720×1280, 5 warmups and 30 measured each. Cold frame p90 1107 ms, drawn 1150 ms, warm frame 341 ms, drawn 361 ms, observer upper 5310 and 4819 ms. Selected Novels and checked the changed empty state. PSS mean 11,025 KiB, peak 12,207 KiB, 30 samples. Original run stopped at missing getconf. idle23/Baseline on unchanged APK with 180 s stabilization recorded tick rate 100 and zero ticks across ten 30-second windows. M23 config restored to 3EE39CE6AAB623509072301CA608D2B5CE06D5B59822678F02A4044C5CC1E9B3, original wm override absent.
- M36T · Cases 51–72 including a fresh replay of failed case 51 passed under Cuts-7dbd5342. The next range waits for emulator shutdown and uses the same persistent AVD without wiping data. Continue with 73–96, 97–144 and 145–160.

- Cases 73–96 passed (Cuts-ac6043d6). Cases 97–106 passed. API 36 trial 107, ordinary v2 force-stop before commit, token 6d4f328c-692c-4b56-925d-ef252c83ba6b, preserved all facts and receipts but exceeded 3000 ms with reopenMs=3802. The measured interval includes integrity and golden comparisons. Host emulator process working set 2,805,424,128 bytes near the failure, after eight consecutive reboot cuts. This is contextual evidence only, not a proven cause. Retain the failed timing. Reproduce in a fresh AVD process on the same persistent instance and repeat from ordinal 107. No destructive reseeding of the affected DB.

## Resume audit

2026-12-28 · [Resume command](../../planning/prompts/ANDROID_PHASE_02_RESUME_20261228_175425.md). External evidence under %LOCALAPPDATA%/Mantra/P02-1228 advanced beyond the handoff.

- Compared final.sha256. Only StoreDispatcherTest.java and Test-Phase02.ps1 changed, covering concurrent callers, reader bounds and optional post-boot settling. Replayed the offline brief build with the P01 lab environment (resume-build.log, 341 tasks, 11 executed). Debug and test APK hashes still match 10430F07 and A35D72E8 above. Three dispatcher tests passed, including eight simultaneous commands per medium and stale generation denial. Both Android Scope suites submit duplicate commands before waiting and verify revision one.
- Run python "$e/resume-audit.py" "$e" with the reproduction variable above. Checked 321 timed results against target, both full APK hashes, ordinal schedule, token, scope, seed, interruption mode and successful instrumentation records. M23 passed 160, maximum 637 ms. M36T has 160 within limit, mean 287.994 ms, maximum 2884 ms, plus the original 3802 ms failure. Repeat 107 took 163 ms. Cuts-1d964cdc covers 107–152. Trial 153 completed before the next startup failure.
- M36T cut 154 (v2 private opened after reboot) hit startup ANR before instrumentation, exit154.log. Same-token retry e6b434a8-dd85-428b-bb4a-3b4d377a593d passed in 928 ms. Fresh 154 took 114 ms. Cuts-74aaa897 and Cuts-18d18c5a cover 154–160 with 40 seconds additional emulator settling before instrumentation. Timings exclude boot, settling and initial read-only version probe. No claim of uninterrupted success or proven ANR cause.
- Run python "$e/resume-db.py" "$e" from repository root for a separate read-only comparison on temporary copies of cut51 and cut154 including WAL and SHM. resume-db.txt records six SHA-256 values. Both private databases have version 3, 46 application tables, quick_check ok, no FK violations and all 23 expected table contents including unfiltered receipts. No held file modified.

### Independent review and revised candidate

The user authorized a separate read-only reviewer. The reviewer reproduced cross-media listing, edition-root and work-root mismatches despite clean SQLite integrity checks. MigrationChain now checks direct representative mappings, work media, edition membership, chapter membership and active listing/edition alignment before backfill. Historical SQL assets unchanged. Phase02DeviceCases adds five invalid controls per scope and checks exact writeAfter UUID, digest via real preference replay, original commit time, payload and stamp. Re-review reported 28/28 host SQL cases (two scopes × two seeds × valid and six invalid relationships), with no remaining finding on migration integrity or scope fencing in current app paths. The raw helper is for storage and test use only. Review does not substitute for emulator proof.

- Offline brief build repair-build.log succeeded (341 tasks, 49 executed). Lint zero errors, existing icon warning. Lab version 4 qualification build repair-qual.log succeeded, 174 tasks. Test-Phase01.ps1 Artifacts signed-v4/Artifacts/receipt.json, universal 1BD7A7088E40149D96C0CC57113487DB484723597189DF45AAEE10E0E4A8F18D, 258301 bytes. Repaired debug DB9E7F09 and observer F8FDD996, full pins in each suite. Source hashes in repaired.sha256.
- From platforms/android invoke & "$e/repair-lab.ps1" 23 -Boot -Checks -Stop then use 36 with smaller -first and -last ranges on the same M36T AVD. The wrapper invokes Test-Phase02.ps1 Upgrade, Scope, Perf03 and Cuts. Check raw results in repaired23 and repaired36. Do not count the previous build's trials toward the replacement candidate.

- Revised M23 720×1280, MemTotal 1030740 KiB. Upgrade-f26b49d6 (six valid paths and eleven negative controls per scope), Scope-a49a0615 (software key, backup disabled) and Perf03-4f6c3936 passed. At 10k p95 ms Library 0.196, chapter 0.241, keyset 0.214, favorite 2.013, progress 1.611, helper reopen plus query 17.930. 25,280,512 bytes, viewport median delta 152 KiB. No page-cache eviction claim.

- M23 Cuts-e3d9a1d9 passed all 160 external interruptions on the corrected build. Mean reopen 29.85 ms, maximum 91 ms. All 20 writeAfter cuts include exact token, digest, time, value and revision verification. M23 config restored to the original 3EE39CE6 hash. QA continues with M36T ranges 1–28, 29–52, 53–76, 77–100, 101–152, 153–156, 157–160.

- M36T revised Upgrade-4678458e and Scope-e1cb0006 passed. Software Keystore, LocalTransport backup denied, no D2D transport. Signed Perf03-dfd1f464 10k p95 ms Library 0.032, chapter 0.036, keyset 0.060, favorite 2.807, progress 1.696 and helper reopen plus query 8.430. 25,268,224 bytes. Median viewport growth −1 KiB.

- Revised M36T Cuts-d7aaea53, 8a21b987, f3510d7a and 54d07684 passed 1–100 including case 51, maximum 353 ms. Reused persistent M36T, four reboots per batch. Remaining 101–152, 153–156 and 157–160 in the same automatic run.

- Revised M36T remaining cuts passed in one attempt per ordinal. Run python "$e/check-repaired.py" to rebuild repaired.csv. Checked each of 320 ordered results against lane identity, app/observer SHA-256, ordinal, boundary, UUID, version, scope, interruption mode, status code and 3000 ms threshold. API 36 mean 132.794 ms, maximum 353 ms. Cases 51, 107 and 154 took 158, 101 and 102 ms. The 40-second post-boot stabilization used on API 36 precedes the timed portion. Timing starts after a read-only version probe and includes framework open, integrity, golden facts and receipt counts. Exact preference replay and vault operations are separate assertions. No crash-free claim about earlier builds.
- P02-C accepted for tested paths. OPEN-005/LIM-005 QA and OPEN-007 lifecycle owners retain transport-specific limits. AOSP M23 backup manager disabled, M36T backup disallowed. Neither offers D2D. Recheck when a compatible emulator transport is available. Hardware-backed keys were not reported.

## Phase 02 exit

2026-12-29 IST · P02-A, P02-B and P02-C complete under emulator verification. Both revised debug smoke invocations returned status 0 (repaired-smoke23.log and repaired-smoke36.log). Seven host tests, no failures or errors. Rechecked all 56 entries in repaired.sha256. Both signed version 4 runs verified the installed APK against signed-v4/Artifacts. From platforms/android after installing the matching Perf03 artifact, run Test-Phase01.ps1 -Mode Baseline with the corresponding serial, lane, -ArtifactsDir "$e/signed-v4" and a new evidence folder. Raw data in repaired-regression23/Baseline and repaired-regression36/Baseline.

| Offline measurements | M23 | M36T |
| --- | ---: | ---: |
| Cold frame / focused fully drawn p90 ms | 1013 / 1043 | 1075 / 1202 |
| Warm frame / focused fully drawn p90 ms | 332 / 346 | 155 / 855 |
| Observer upper bound cold / warm p90 ms | 4958 / 4610 | 6268 / 5693 |
| Idle PSS mean / max KiB | 11028 / 12144 | 21828 / 27314 |
| Idle CPU ticks, ten 30 s windows | 0 | 0 |

Five warmups and 30 measured starts per scenario. MainActivity emits fully drawn after storage readiness, Library binding, focus and layout with two animation callbacks. Use this as the readiness proxy with the separate successful selector interaction. UIAutomator dump time cannot independently establish the moment of first usable input. Both lanes meet mandatory frame, readiness proxy and idle caps. M36T warm drawn missed the aspirational 550 ms. No repeated latency or PSS regression against the earlier Phase 02 runs. M23 configuration restored and verified. Both emulators stopped.

Phase 03 must verify original fact IDs, locator and origin bytes, version 3 choices, direct component mappings and generation-bound receipts on both lanes before altering projections. Phase 04 inherits the ordinary typed preference port and restore boundary. Phase 10 owns verification of legacy Ready units via repair.manifest.v2. Transport-specific evidence remains as recorded above. No later phase started.
