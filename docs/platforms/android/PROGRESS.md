# Android implementation progress

**Phase 04** · [User authorization](../../planning/prompts/ANDROID_PHASE_04_BEGIN.txt) · [Host evidence and remaining gates](PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes). Four phases started. Eight of 75 checkpoints verified. P03-C remains open in full. Earlier stop instructions below describe their original checkpoints.

2026-12-29 · [Phase 03 continuation](../../planning/prompts/ANDROID_PHASE_03_CONTINUE_20261229_180403_241.txt) · Three phases started. Eight of 75 tasks verified. P03-A and B passed at the port boundary. P03-C remains open on [API 36 readiness](#phase-03-readiness-comparison).

During continuation a host encoding error interrupted a write. The task list was reconstructed from the roadmap and verified briefs. Earlier checkpoint detail is preserved in [Phase 01 state](STATE.md#phase-01-evidence), [Phase 02 evidence](PHASE_02_EVIDENCE.md) and the recovered Phase 03 record below.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · Phase 03 open. Recheck delta.sha256 and signed5, then reproduce solo23 stage20 and delta36 stage99. Storage and identity owners must review AND-DEC-023 before changing live index shape. Keep the last safe revision and replay all gates in the [verification record](#phase-03-verification-record). No Phase 04 work.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · Before batching, signed3 measure23 and measure36 hit the 25 ms guard at two listings with nine chapters each. No partial receipt. Prepared chapter matches outside the transaction and grouped fresh inserts. batch.log build, host tests, lint and release pass. Verify signed4 activation, rerun P02 interrupted writes and both-media projection on both lanes.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · Final23/36 debug Identity, Chapter, Projection, smoke and P02 Upgrade pass. Both Cuts runs passed 20 process deaths after pending and 20 receipt aborts per medium. In-process reopen max 222 ms and 2733 ms. Full3 build and lint pass. Rerun signed staging after isolating the synthetic edition UUID from the 10k fixture.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · M23 and M36T fixed23/fixed36 Projection, Cuts (20 SQL aborts per medium) and Upgrade passed. Signed qualification v5 perf23/perf36 10k query gates and median PSS passed. Next test stage recovery and measure pending writer boundary, then rerun changed sources.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · build2.log debug, release and lint pass. Both lanes validated 18581 normalization vectors. First projection run preserved Comics hashes but fixture leaked a scope on reopen. Revoke on close and rerun both media. Large activation still pending.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · P03-B host tests and P02 storage unit regression passed (chapter2.log) after correcting incomplete parts-only inventory. P03-C implement scoped writer and exercise both emulator ports.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · verifyBuildGraph and domain tests passed with external Unicode 7 normalization and identity replay (domain.log). Check chapter and coverage tests then bind scoped ports. Device and publication gates open.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · M23 x86 and M36T x86_64 pre23/pre36 Upgrade and Scope passed including fresh, v1/v2 to v3 and reopen. Both signed v4 hashes match. Generator verified all six UCD inputs. Run domain tests with MANTRA_UCD7_DIR set to external ucd.

2026-12-29 · Android 03 · [Command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · P03-A active, B/C pending. Phase 02 repaired sources and signed v4 receipt hashes matched. M23 Upgrade passed six cases. Finish Scope and M36T prerequisite checks, then verify Unicode and resolution. QA owns emulator checks under LOCALAPPDATA/Mantra/P03-1229.

2026-12-27 · [User amendment](../../planning/prompts/ANDROID_PHASE_01_24_EMULATOR_AMENDMENT_20261227.md) · [Emulator-only verification](ROADMAP.md#emulator-verification) applies to all 24 Android phases through release and maintenance. Earlier waiver and resumption instructions are historical. QA owns emulator coverage under OPEN-005/LIM-005. At amendment time Phase 02 remained open. The initial baseline repeat is recorded in the Phase 02 evidence.

[Stage 08 planning progress](../../planning/PLANNING_PROGRESS.md#stage-08-phase-generation-checks) · [Stage 09 exit](../../planning/audits/STAGE_09_A17.md) · [Roadmap](ROADMAP.md) · [State](STATE.md)

## Phase 01 · Build, packages and verification

[Verified brief](phases/PHASE_01.md) · [Dependencies and exit](ROADMAP.md#phase-01) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phases-0104-brief-batch-verification)

2026-12-27 18:04 IST. Phase 01 closed under [temporary waiver](../../planning/prompts/ANDROID_PHASE_01_AMENDMENT_20261227_180402_148.md). P01-B/C physical tests deferred, no physical pass. [Lab handoff](STATE.md#physical-resumption). The emulator amendment supersedes this waiver. [Verification history](STATE.md#phase-01-evidence).

P01-A graph passed, 562 files checked. Fresh resolution exposed two missing metadata pins, reconciled in [state](STATE.md#phase-01-evidence). P01-C API 23 direct debug smoke and offline Back passed. P01-B/C · 2026-12-27 v2 and M23 upgrade, rejection, connected debug and signed smoke verified. API 36 AOSP x86_64 connected 1/1, signed v1→v2 and rejections passed. Initial observer and storage visibility gaps and functional retests documented in state. No physical credit.

- [x] P01-A · Wrapper, exact dependencies, Android and portable module graph.
- [x] P01-B · Process roles, application identity, test signing and APK variants.
- [x] P01-C · Build and benchmark harness, environment and emulator qualification.

## Phase 02 · Scoped persistence and recovery

[Verified brief](phases/PHASE_02.md) · [Dependencies and exit](ROADMAP.md#phase-02) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phases-0104-brief-batch-verification)

2026-12-29 · Android Phase 02 complete. P02-A/B/C passed on emulators. Recovery passed 320/320. [Phase 02 exit](PHASE_02_EVIDENCE.md#phase-02-exit).

- [x] P02-A · Single writer, typed ports, scope generations, receipts.
- [x] P02-B · Core/media/tracking schema chain, scope exclusions and backfill.
- [x] P02-C · Keystore, backup exclusions, profile fences and crash recovery.

## Phase 03 · Identity, editions and chapter evidence

[Verified brief](phases/PHASE_03.md) · [Dependencies and exit](ROADMAP.md#phase-03) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phases-0104-brief-batch-verification)

- [x] P03-A · Aliases, evidence scores, constrained components and reversible correction.
- [x] P03-B · Compatible chapter inventory, coverage, deficits and positive gap rules.
- [ ] P03-C · Keyset queries and revisioned reproject of original facts.

### Phase 03 verification record

[Original command](../../planning/prompts/ANDROID_PHASE_03_20261229_065332.txt) · [Brief](phases/PHASE_03.md) · [Emulator amendment](ROADMAP.md#emulator-verification) · [Large publication decision](DECISIONS.md)

Evidence root is %LOCALAPPDATA%/Mantra/P03-1229 on the Windows build host. Reuse the lab environment in sibling P01-1227/env.ps1 and set MANTRA_UCD7_DIR to the evidence root's ucd directory. Source input is https://www.unicode.org/Public/zipped/7.0.0/UCD.zip. The generator reads all six SHA-256 pins in the brief. Only frozen tables enter the domain library. NOTICE-unicode.txt accompanies the derived data. The observer APK alone includes the shared corpus and NormalizationTest.txt. No Git metadata. No live listings or provider bodies.

#### Inputs and commands

- All 56 entries in P02-1228/repaired.sha256 matched at entry. The two signed-v4 hashes matched the receipt. Pre23 and pre36 ran Test-Phase02.ps1 Upgrade and Scope on M23 emulator-5530 API 23 x86 720×1280 and M36T emulator-5556 API 36 x86_64. Both covered fresh v3, seeded v1/v2 migration, original facts, exact choice backfill, reopen and scope/receipt controls. No changes to admitted SQL or schemas.
- From platforms/android run the brief's generator --check and Gradle command with --offline --max-workers=1 and the two test APK tasks. Run :app:connectedDebugAndroidTest with ANDROID_SERIAL bound individually. See final23 and final36 connected.log. Debug suite commands use Test-Phase03.ps1 with Identity, Chapter, Projection and Cuts, the selected serial, EMU-API23 or EMU-MODERN and an external evidence directory. Repeat P02 Upgrade and Cuts ordinals 1–4 with the same target options. The latter exercise migration, reopened database and before/after receipt writes on ordinary v1. The earlier full Phase 02 transport and vault evidence stays separate.
- Use qualification version 5 because signed v4 is installed. Build with -PmantraTestBuildType=qualification -PmantraVersionCode=5 :app:assembleQualification :app:assembleQualificationAndroidTest then Test-Phase01.ps1 -Mode Artifacts -BuildType qualification -VersionCode 5. The qualification-only keep rule preserves domain.identity for the lab observer. Test-Phase03.ps1 -Suite Perf03 validates both APK digests and installs from -ArtifactsDir. The sandbox app composition exposes the ports lazily. No Discovery UI or live authorization is claimed.

#### Verified behavior and scope

- P03-A covers U-MED-001/002, U-CAT-002/003/004/020. Host confidence, 80 versus 95, tie, truncated buckets, unique identifiers, six correction orders, concurrent conflict, resolution and Undo, fixed-seed 64-way ambiguity and nine controlled form fixtures. Both emulator lanes tested the 18,581 normalization lines, attributed Dungeon Reset and the original Salt Atlas fixture. The fixtures supply reviewed signatures and active chapter evidence, never live metadata. Phase 11/12 still own media opens and locator rendering.
- P03-B covers U-REF-003, REF-F-RED-006, U-CAT-008–011 and 014–017. Host checks include exact and tied counts, parts, duplicates, grant loss, incomplete inventories, upper bounds, pending, expiry and ambiguous numbering. Both media returned 25/24/23 with −1/−2 and successive 21, 22, 23 then normal at 24. Gap decisions are pure. Actual decode and session transitions remain with readers.
- P03-C covers U-PER-007, U-CAT-005/020 and U-SYN-008. Both final23 and final36 debug runs check split, Undo, receipt replay, revoked source and stale cursor rejection, independent category/favorite stamps and SHA-256 over original facts, preference, progress, bookmark and content reference rows. Hash pairs matched across reopening. Each lane induced 20 SQLite receipt aborts per medium plus 20 actual process deaths after the pending pointer and before scratch preparation. Each recovery checked the original locator, receipt and roots then superseded the interrupted command with a smaller fresh snapshot, split and Undo. Maximum in-process time to first verified data was 221,742 µs on M23 and 2,732,701 µs on M36T. This excludes OS process startup and includes host contention. See Cuts-430d5b34 and Cuts-769f4d05 recovery-us.txt and interruptions.log. The process-death series precedes the new-edition batching optimization.
- Early attempts remain in separate directories. The first observer left a scope active between two media. The corrected fixture closes it. A later benchmark assigned one synthetic edition to two original works. The guard rejected reassignment and the fixture now uses disjoint UUIDs. Phase 02 regression regress36 initially failed to attach before the first cut. Keep these failures out of successful measurements.

#### Measurement method

The signed 1k and 10k matched sets scale to 18,000 listings and 120,000 chapters at 10k with 10,000 chapters for one work. The 50k stress adds 40k non-Library works. The sample order in results.log is Library, chapter, keyset, prefix, Favorites. Each query uses five warmups and 100 timed port calls, including dispatcher and cursor materialization. Helper reopening uses 100 calls without flushing OS caches. Viewport PSS compares five independent processes per size. Plans check the base ordered ranges on library_seek, chapter_seek and title_posting. The full joined SQL needs independent plan inspection. The benchmark identifies eviction candidates without deleting user data. The lab timings measure port overhead beyond the Phase 02 raw SQL baseline. Recheck release readiness separately. No performance credit for failed attempts.

#### 2026-12-29 signed results and disposition

Signed run source set in delta.sha256 (36 files). Only GapDecisionTest changed afterward. exit.sha256 records the final set. Rechecked all entries. delta.log passed verifyBuildGraph, 17 host tests with zero failures or skips, debug and observer assembly, lintDebug and release. qual5.log passed both qualification builds. signed5/Artifacts receipt hashes rechecked for app E48E486F3B9360BD6A83543C800EA947552D507483BCD1F77FBB1A77B672B720 and observer 8D50F3C2418306F66D27B95A66B63202066F6DBC7828E745C16BD06AFF26CDE0. delta23 and delta36 contain signed Identity, Chapter, Projection, Cuts (20 SQL aborts per medium), p02.Upgrade and smoke status 0. Both sets have matched before/after hashes. The preceding debug build passed both connected tests. replay23 and replay36 passed the four affected P02 interruption boundaries. M36T smoke timed out waiting for Library under build load, passed on retry and in both signed lanes. Both AVDs stopped and M23 original config hash restored.

| Signed 10k port calls | M23 delta23 | M23 solo23 | M36T delta36 |
| --- | ---: | ---: | ---: |
| Library p95 ms | 5.628 | 6.745 | 9.995 |
| Chapters p95 ms | 13.973 | 20.384 | 14.706 |
| Keyset p95 ms | 5.280 | 9.706 | 7.045 |
| Prefix p95 ms | 20.662 | 20.139 | 10.232 |
| Favorites p95 ms | 6.680 | 7.981 | 6.199 |
| Helper reopen plus first page p95 ms | 35.633 | 48.260 | 21.717 |
| Median viewport delta KiB | 18 | 30 | 8 |
| SQLite pages in bytes | 30,294,016 | 30,253,056 | 30,326,784 |

All tabulated values meet the associated caps. At 50k, measured prefix p95 was 27.529 ms on delta23 and 10.192 ms on delta36. Compare Phase 02 repaired SQL-only p95 Library/chapter/keyset/open of 0.196/0.241/0.214/17.930 ms and 0.032/0.036/0.060/8.430 ms. The two measurements cover different work. Phase 02 readiness baselines remain historical. No fresh 30-start readiness series or cancellation latency qualification on the final build.

**P03-C activation gate remains open.** The scripted graph is two compatible editions with one listing each on a 10k base. Sizes are chapters per listing. The initial measure23 and measure36 held at 9. After batched inserts both batch23 and batch36 published 9 then held at 10. The final code prepares chapter mappings outside activation and verifies unchanged rows before append. delta23/Perf03-230d7375 held at 9 under overlapping load. solo23/Perf03-d1ef39c1 with M36T stopped published 9 and 10 then rolled back at 20. delta36/Perf03-ab5c69c3 published 9/10/20/50 then rolled back at 99. Both held 100. These are sampled failure sizes, not production thresholds. The 25 ms guard fired inside the transaction. totalUs includes preparation, dispatch and scratch, so it cannot establish exact lock occupancy. Pending revisions did not advance the receipt count. Scratch stores prospective roots and a frontier. The live writer still calculates some SQL changes inside activation. Transactions with over 200 changed chapter and edition subjects remain pending.

#### Historical follow-up before continuation

1. Storage and identity owners, U-PER-007, U-CAT-005/020, U-SYN-008. Recheck delta.sha256, signed5 receipt, Phase 02 schema and pending metadata first. Replay Test-Phase03.ps1 Perf03 starting with the sizes above. Measure begin through endTransaction on repeated append and actual large connected split/Undo. Review remaining repeated writes, immutable row deltas and a generation-indexed alternative under AND-DEC-023. A new live shape needs review and migration fixtures before landing. Do not raise the limit or mark pending as committed. Exercise complete same-operation scratch resume and stale input/authorization recovery, postcommit cleanup and death during activation on the final artifact. Recheck the full joined plans, ephemeral scope bounds, portable-anchor continuity, cancellation and readiness.
2. Identity QA, P03-A. The current writer consumes complete affected sets with one snapshot per original edition. Verify automatic expansion against persisted candidates, shared authoritative groups beyond pairs, durable scoped evidence and a negative after independent restart. Verify work-only links, typed adaptations, multi-listing originals and ambiguous action attribution before calling all identity paths complete. The fixtures supply trusted evidence descriptors. A match is never a content grant.
3. P03-B verified at the pure port boundary. boundaries.log passed the expanded paired checks for a rejected alternative, retained preferred source and current subject, filtered rows, expiry, specials, volume resets, unknown labels, incompatible editions, duplicate aliases and intentional omissions. 18 total host tests with the storage regression. Signed SQL fixture hashes separately verify the preferred listing and locator. Reader QA owns OPEN-003/LIM-003 for actual rendering, decode failures and cancellation in the reader phases. Keep downstream handoffs provisional until Phase 03 passes.

#### Phase 03 continuation

Rechecked exit.sha256 and delta.sha256 except the documented later GapDecisionTest. Both signed5 APKs match. M23 resume23 at 720×1280 and 1 GiB held 9 through 99 at the time guard and 100 at the subject guard. M36T resume36 published all sizes. Median viewport growth was −107 and +92 KiB. Timing varies even with identical artifacts.

##### Signed continuation measurements

The external P03-1229/cont1.sha256 source set, qualcont1.log, signedcont1/Artifacts/receipt.json, cont1-23 and cont1-36 record the qualification v5 runs. App SHA-256 057DD6B776EE5D4713ECE62FCE76E98752419821DC3339F360EFAAF98C448DF2. Observer BF6D9BB8D80D1AD51912503E458FE0C7DD14377E0079EF215ED4B27BE9BF3ABF. verify.log repeats the brief's offline Gradle build on the revised source. The runner now also marks missing, pending and over-budget samples open.

| Signed test | M23 x86 | M36T x86_64 |
| --- | ---: | ---: |
| 10k Library / chapter / keyset p95 ms | 6.933 / 17.336 / 6.017 | 4.062 / 6.646 / 2.679 |
| 10k prefix / Favorites / reopen p95 ms | 16.688 / 5.601 / 30.652 | 5.306 / 2.444 / 10.717 |
| 50k prefix p95 ms | 17.638 | 5.107 |
| 10k database bytes / viewport growth KiB | 30351360 / 20 | 30330880 / 0 |
| Transaction µs at 9, 10, 20, 50, 99, 100 | 11193, 4407, 16108, 8423, 11702, 8640 | 5580, 3578, 9630, 3048, 5325, 5619 |
| Split / Undo µs at 100 per listing | 24803 / 23277 | 5681 / 4868 |

All eight operations on each lane committed with the expected receipt and pending counts. Timing spans begin through endTransaction. One series per lane, with only 197 µs headroom on the M23 split. The 200-subject guard remains on the actual change set. No new primary schema shape. Prepared inserts compare exact evidence and binding inputs. Remaps keep original chapter rows and update the projected placements. A generation-indexed live shape would need reviewed migration and fixture replay under AND-DEC-023.

Both signed lanes returned status 0 for Identity, Chapter, Projection, Cuts, p02.Upgrade and smoke. Verified cursor relocation after split using the authorized original chapter, a saved negative after independent reopen, and both before/after hash pairs. Signed Cuts here covers 20 receipt aborts per medium. Host replay now includes a three-member issuer group with a rejection between non-root members. The process death series is tracked separately.

##### Recovery and candidate replay

The cont1 debug artifact in verify-23 and verify-36 passed 20 process deaths per lane after publishing the pending pointer. In-process recovery maxima were 60,027 and 372,855 µs respectively. P02 interrupted writes use separate Cuts subdirectories. The M23 connected run passed 1/1. Host joins.py extracted the production projections and authorization joins against core_v1_shared.sql on SQLite 3.49.1. joins.log covers 16 plans, including all six chapter seek ranges and both Library and Favorites tails. No scan or temporary sort was reported by the host planner.

Candidate work under candidate.sha256 adds indexed persisted issuer and term matching for single public arrivals, scoped evidence without public postings, multi-listing originals, explicit adaptation evidence, receipt-checked scratch cleanup and oversized replay with revoked authority. Larger incoming batches still require the complete affected set. Rebuild and repeat both lanes on the new source. Earlier passes above identify their own builds.

#### Phase 03 candidate verification

The reproducible candidate is %LOCALAPPDATA%/Mantra/P03-1229/candidate.sha256. Recompute each of its 36 hashes relative to the project root. All eight SQL files in P02-1228/repaired.sha256 matched. Use the original verification commands above with the lab env.ps1 and MANTRA_UCD7_DIR, qualification version 5 and a new EvidenceDir. The external candidate.ps1 records the exact offline build and test sequence. Reuse neither old output directories nor prior receipt IDs. audit-candidate.py verifies the source, signed hashes, status codes, both original-fact hash pairs and per-lane results.

candidate.log passed generator prerequisites, verifyBuildGraph, host tests (20 across 10 XML suites, no failures/errors/skips), debug and observer, release and lint (0 errors, pre-existing MissingApplicationIcon with branding in Phase 04). The generator separately confirmed six pinned inputs and 1,180 folds. qualcandidate.log built both qualification APKs. signedcandidate/Artifacts/receipt.json matched the app SHA-256 9992C1D2FA353FAB9E346EF767D7BB44D46FB3FD2283857DDE32E0EF2FD555DA and observer B65BC7C1B4FDF93D778ABBFD4EFE1404AE29AD637E2DAEE97825F58ABDE16645. No live provider body, new primary schema, dependency or physical qualification.

| Signed candidate, 10k unless stated | candidate-23 M23 x86 | candidate-36 M36T x86_64 |
| --- | ---: | ---: |
| Library / chapter p95 ms | 6.003 / 11.829 | 3.030 / 5.748 |
| Keyset / prefix / Favorites p95 ms | 3.920 / 11.905 / 3.492 | 2.622 / 5.461 / 3.106 |
| Reopen / 50k prefix p95 ms | 12.525 / 10.961 | 10.830 / 6.161 |
| DB bytes / median viewport delta KiB | 30314496 / 201 | 30347264 / 4 |
| Transaction µs at 9, 10, 20, 50, 99, 100 | 7199, 3578, 7504, 8980, 8868, 6947 | 4420, 3715, 6861, 3819, 7415, 4940 |
| 100 per listing split / Undo µs | 15055 / 10621 | 14649 / 4012 |

Both runs published every sampled graph with one receipt per applied command and no residual pending pointer. The signed test measures begin through endTransaction including commit, excluding preparation and scratch. These are observed individual activations. The guard measures elapsed time before commit and cannot bound OS scheduling or commit latency on untested graphs. A fresh oversized replacement (202 changed edition and chapter subjects) stayed pending on two attempts. Reopened scoped epochs invalidate old scratch. A disabled source prevented publication and a newer complete snapshot superseded the pending operation.

P03-A · Both signed Identity logs report 18,581 normalization lines, incrementalCOMICS, incrementalNOVELS and both pendingReplay checks. Single public arrivals look up issuer keys then title and alias postings. Oversized or unverifiable candidate sets require review. Bulk changes require a closed affected set. Shared-authority roots, incompatible editions sharing a work, several listings for one original, typed adaptations and conflicted votes are covered in domain tests. Restricted evidence receives no public title postings. Reopen, saved DENY and independent category/favorite stamps are checked on actual SQLite. Causal conflicts remain typed PENDING and retain original subjects. The tests use reviewed synthetic descriptors. Identity carries no content authority.

P03-B · Paired domain runs retained chapter ordinal, uncertain inventory and positive-gap assertions. Both signed Chapter suites passed. Reader transitions, actual decode failures, UI and OPEN-003/LIM-003 continue under Phases 07, 11 and 12.

P03-C · Both signed Projection and Cuts logs match original hashes. The authorized chapter anchor moves to the split component on revision change. The signed SQL abort series covers 20 failures per medium per lane. Debug process cuts are distinct. The activation cut stretches only the disposable test fixture's receipt insert using a trigger. The debug observer identifies ReceiptTable.insert on the writer stack before killing its own process. Reopen checks the previous receipt count, roots and original locator, then retries the interrupted UUID and applies Undo.

##### Candidate interruption and regression evidence

Both candidate debug Cuts runs passed 41 checks per lane, comprising the SQL-abort suite and 40 post-death recoveries. Each interruption log has 20 process deaths, independently for staging and live receipt insertion. M23 maxima were 40,922 µs and 41,223 µs respectively. M36T maxima were 1,101,143 µs and 523,639 µs. This measures the in-process reopen path, excluding Android process startup. Each lane passed four affected Phase 02 cuts, six upgrade paths, smoke, incremental matching and both-media chapter and projection checks. M23 connected debug passed 1/1 on the final observer. M36T connected debug passed 1/1 on the same production source immediately before the added activation cut observer. The final M36T observer then passed direct debug smoke and all 40 recoveries.

The external ready.ps1 runs the Phase 01 baseline startup portion (Readiness.ps1 stops before idle memory and CPU), verifying the installed candidate hash and offline radio setting. It waits 180 seconds, performs five warmups plus 30 measured starts per scenario and verifies the Novels selector after each start. The focused fully drawn mark proxies readiness. UIAutomator polling is an upper bound, not the readiness time. Test-Phase02.ps1 Perf03 then compares the raw SQL path using the same signed APKs and matching fingerprints. Evidence in ready23 and ready36. Phase 02 baselines are in [Phase 02 exit](PHASE_02_EVIDENCE.md#phase-02-exit).

#### Phase 03 readiness comparison

2026-12-29 IST · P03-A and P03-B pass at the specified port boundary. P03-C remains open. Source and fixture verification, query budgets, split/Undo, interrupted publication, recovered original rows and the affected P02 storage regressions passed. The additional matched Phase 02 startup comparison missed two PERF-01 limits on M36T. Retain this failure even after a subsequent pass.

| Signed version 5 observation | M23 | M36T |
| --- | ---: | ---: |
| Phase 02 raw SQL Library / chapter / keyset p95 ms | 0.214 / 0.280 / 0.253 | 2.139 / 1.411 / 0.911 |
| Raw reopen p95 ms / viewport delta KiB | 16.173 / 69 | 37.156 / −4 |
| Cold frame p90 ms, limit 1800 | 1450 | **2180** |
| Cold focused fully drawn p90 ms, limit 2800 | 1483 | 2707 |
| Warm frame / focused fully drawn p90 ms, readiness limit 900 | 727 / 749 | 1204 / **1670** |
| Phase 02 signed v4 cold frame / cold drawn / warm drawn p90 ms | 1013 / 1043 / 346 | 1075 / 1202 / 855 |

ready23 and ready36 completed all 70 starts each, including warmups and selector checks. Both raw SQL replays returned 11 successful statuses with no open.txt. Both profiles slowed from Phase 02. The API 36 cold-30 system trace includes slow ActivityManager process creation and attachment. The warm input observation upper bound increased from 5693 to 10228 ms. This also covers two external UI dumps and is not a direct input latency measurement. A fresh boot on the identical M36T, same installed digest and same harness, failed before the first valid sample. repeat36/Baseline/commands.log records the Android System UI nonresponse dialog over the app. The package reported Status ok. Neither the overlay nor host pressure proves the cause of the measured regression. After shutdown the 8 GB host reported about 2443 MiB available with 1947 pages/s input. No other apps were closed. M23 config restored to SHA-256 3EE39CE6AAB623509072301CA608D2B5CE06D5B59822678F02A4044C5CC1E9B3. Both AVDs stopped.

**Next action (P03-C, U-PER-007 with U-PER-001 regression, QA and Android storage).** Use a quiet host with capacity for the same 2 GiB M36T. From the project root load the P01 lab env.ps1, set the PowerShell variable $d to the external P03-1229 directory and run python -X utf8 "$d/audit-candidate.py". Verify the repaired36 fingerprint and the installed signedcandidate receipt. Use repeat.ps1 with a fresh evidence directory instead of repeat36. Keep the same offline launch protocol, 180-second settling, five warmups and 30 real observations per scenario, and verify the Novels action. If the failure repeats under stable load, compare v4 and v5 on separate matched emulator copies, preserving the installed data, and trace process start, storage composition and focus before changing code. Rerun affected gates on any changed build. Record the original misses and new measurements together. No schema review needed for the measured delta path.

**Handoff.** Phases 05–07, 10–12 and 17–18 may use the identity writer, revisioned catalog, original-subject correction records and chapter evidence as provisional inputs. Preserve the pending path and cover future UI, sync, real-source grants, ambiguous-action resolution UI and ephemeral consumers in their owning phases. The current Android binding is for persistent scopes. The single-arrival expansion is bounded and can return candidate-review. Do not infer approval for live sources, general large-graph timing, or Phase 04 implementation.

## Phase 04 · Brand, accessible shell and conventional routes

[Authorization](../../planning/prompts/ANDROID_PHASE_04_BEGIN.txt) preserves P03-C in full. Phase 02 evidence reviewed (M23 and M36T smoke and Scope). Linux x86_64 JDK 17 offline bash scripts/cloud.sh check passed baseline. P04-A matched all three input hashes, generated 68 assets. Debug and release APK compressed font plus notice measured 161,740 and 161,633 bytes. Asset byte replay, palette and silhouette gates passed. P04-B/C wired to Phase 02 scoped storage and host tests passed. Qualification built and signed locally. Runtime pending. No KVM or AVD installed.

[Verified brief](phases/PHASE_04.md) · [Dependencies and exit](ROADMAP.md#phase-04) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phases-0104-brief-batch-verification)

- [ ] P04-A · Brand exports, type, tokens and components.
- [ ] P04-B · Handed shell, conventional choices, Back/focus/resize restoration.
- [ ] P04-C · Settings and adaptive, accessibility and motion controls.

### Phase 04 host and lab handoff

2026-12-30 · Linux x86_64, Temurin 17, SDK 36, build tools 35.0.0, offline. From root with JAVA_HOME set, bash scripts/cloud.sh check passed (209 tasks, 28 tests in 15 suites, no failures, errors or skips). Lint 0 errors, 3 warnings for API 33 Back flag and two v26 launcher definitions. Both v33 overrides contain monochrome. bash scripts/cloud.sh gradle :app:assembleRelease and bash scripts/cloud.sh gradle -PmantraTestBuildType=qualification :app:assembleQualification :app:assembleQualificationAndroidTest passed. Unsigned release 558,607 bytes. No production signer or publication.

Local cloud evidence under /workspace/scratch/phase04 includes logs, XML, assets and Artifacts/receipt.json. Linux zipalign and apksigner verified v1/v2/v3 using one disposable key for both lab APKs. The key was discarded. Qualification 632,530 bytes, font plus notice 161,633 bytes matching generated source when decompressed. Single exported launcher, no permissions or native payload. SHA-256 app 50e3021bcf3cdc90754a5c159f0fb6b3de15c872bc5e4b116f21ed744be52922 and observer 18409a1fa083e10eb0e97f8558340eca676899fadd0e5e7d958f225c2f28e2f7. Rebuild together with the established lab signer for installed-data regressions.

- P04-A · Run the [brief](phases/PHASE_04.md#verification-commands) with its exact external publisher inputs and pinned requirements. Linux Python ran verification/brand/generate_brand.py --write then --check with the input and evidence directories outside Git. [Manifest](../../shared/branding/production/asset-manifest.json) records file hashes and origin. Corrupted notice rejected. Master bounds 6–58 × 15–50, translated radius 31.34087 dp. Two connected components at both 16 and 20 px. Store PNG opaque RGBA sRGB 512 square, 290 px ink. Static Mantra Display Bold 3.004 weight 700, 2,504 cmap entries. Minimum host text token ratio 5.71 and outline 3.304. Actual compositor, scripts, masks and theme screenshots require the lab. Production owner retains OPEN-009/LIM-002 and OPEN-011 clearance.
- P04-B · Launch and scoped typed writes use ordinary Phase 02 storage. The only admitted saved routes are local and versioned. Exported launcher extras are ignored. No external deep links, network permission or private mode. One root and one child bound the stack. Offline destinations contain no catalog or provider data. ShellRouterTest and ShellStateCodecTest cover commits, duplicate suppression, failures, history, anchors and rejected scopes. Phase 01 smoke now waits off the main thread for acknowledged radios and their empty states. Preserve all prior Phase 01/02 launch, invalid epoch, retry, scope and interrupted-write checks.
- P04-C · Local theme, navigation, render preferences and validated anchors explicitly excluded by ExportEligibility. Existing portable keys unchanged. SettingsIndexTest and RenderPolicyTest cover localized terms, pressure, recovery and injected geometry. JUnit 4.13.2 and Hamcrest 1.3 added to UI test configurations only. ResourcesCompat resolved through the existing Core 1.13.0 graph. API 23–32 legacy Back lint exception localized to the fallback override. Platform dispatch owns 33+ app Back when needed. Conventional remains effective until Phase 09. No live provider, wheel renderer, tutorial, private or reader binding.
- QA next · Reproduce [all Phase 04 commands and acceptance](phases/PHASE_04.md#verification-commands) from the accepted lab environment, starting with signature and APK entry checks and debug connected smoke. Run signed Assets, Layout, Shell, Settings, Frames and P02 Scope on M23 and M36T. Use EMU-FEATURE with ExpectedAvd for extra API 26/low RAM, 31, 33+, 34+ and fold profiles. No guest connected to adb here, no installed AVD or /dev/kvm. No runtime or PowerShell pass claimed. Use isolated lab copies with matching signer and synthetic data. Never overwrite the Phase 03 candidate.
- QA and accessibility · Keep UI-01/02/03/14/27 and Stage 09 A03/A04/A06 open. Record native captures and focus, clipping, contrast, script fallback, launcher masks, insets, RTL and both hands, IME, predictive abort/commit, keyboard, TalkBack, Switch Access, failed Settings retry, cold and instance restore across all sizes and type scales in the brief. The layout sweep requests display sizes. Confirm actual safe dimensions. The separator hook is fixture-ready only. Qualify unspanned windows or supply measured platform separators before claiming spanning under OPEN-009.
- Performance owner · Harness round trips include polling. Collect independent frame, tap and swap traces, effective tier and pressure/recovery timeline on each constrained 60 Hz emulator. Repeat 20 windows, p95 frame ≤34 ms, misses ≤8%, zero frames ≥700 ms, p95 response ≤100 ms, API 23 swap p95 ≤8 ms. Compare PERF-01/02/04 startup, idle PSS and package size against Phase 01. Retain release and P23-A evidence. No phase exit credited.
- Independent P03-C · Keep the complete [readiness comparison and repeat protocol](#phase-03-readiness-comparison) including failed and interrupted results. Use the pre-04 tree at 0650dfa78adac34e01b3459dd34ab22c80133e6b for matching candidate inspection, subject to the original receipt checks. Phase 04 timing cannot close that regression.


## Phase 05 · Source broker and declarative extensions

[Verified brief](phases/PHASE_05.md) · [Dependencies and exit](ROADMAP.md#phase-05) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-05-checkpoint)

- [ ] P05-A · Typed transport, destination policy and operation/grant admission.
- [ ] P05-B · Signed recipes, bounded isolated evaluator and package state.
- [ ] P05-C · Configuration, consent and rollback UI, qualified ports and restore hints.

## Phase 06 · Library, Favorites and reading intent

[Verified brief](phases/PHASE_06.md) · [Dependencies and exit](ROADMAP.md#phase-06) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-06-checkpoint)

- [ ] P06-A · Exclusive category and independent favorite facts.
- [ ] P06-B · Library projections, sorting, filters and contextual controls.
- [ ] P06-C · First-Read prompt and completion intent/stamps for actual reader consumers.

## Phase 07 · Discovery, details, source choice and covers

[Verified brief](phases/PHASE_07.md) · [Dependencies and exit](ROADMAP.md#phase-07) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-07-checkpoint)

- [ ] P07-A · Enabled-only Discovery/Search, shelves, dedup and recommendation dismissal/Undo.
- [ ] P07-B · Details, chapter controls, metadata fallback and ranked first-Read source choice.
- [ ] P07-C · Scoped card/detail renditions, explicit enlargement and cache.

## Phase 08 · Official Sources directory and launch roster

[Verified brief](phases/PHASE_08.md) · [Dependencies and exit](ROADMAP.md#phase-08) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-08-checkpoint)

- [ ] P08-A · Public signed index, independent revocations and local search.
- [ ] P08-B · Validate and publish the 50 active providers and legacy record, per-ID evidence.
- [ ] P08-C · Eligibility disclosures, official handoffs and coverage counters.

## Phase 09 · Media and Library wheels

[Verified brief](phases/PHASE_09.md) · [Dependencies and exit](ROADMAP.md#phase-09) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-09-checkpoint)

- [ ] P09-A · Gesture arbitration, analytic phase, coasting, snap and in-place media retraction.
- [ ] P09-B · Library detents, synchronized cards and independent Favorites.
- [ ] P09-C · Feedback and equivalent assistive, reduced-motion and pressure paths.

## Phase 10 · Managed local content and baseline formats

[Verified brief](phases/PHASE_10.md) · [Dependencies and exit](ROADMAP.md#phase-10) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-10-checkpoint)

- [ ] P10-A · SAF, scoped handles, isolated parser, publication and repair lane.
- [ ] P10-B · CBZ, safe folders, EPUB, PDF and TXT.
- [ ] P10-C · Import/relink UI, supported fallback, authorized export binding and corpus.

## Phase 11 · Common reader lifecycle and Comics viewport

[Verified brief](phases/PHASE_11.md) · [Dependencies and exit](ROADMAP.md#phase-11) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-11-checkpoint)

- [ ] P11-A · Common reader entry/lifecycle, locators, bookmarks, completion and source choice.
- [ ] P11-B · Tile/page/strip, navigation, controls, reversible masking and supported page share.
- [ ] P11-C · Inline gap, eligible temporary alternate and warm/cold restore.

## Phase 12 · Novels viewport and fixed formats

[Verified brief](phases/PHASE_12.md) · [Dependencies and exit](ROADMAP.md#phase-12) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-12-checkpoint)

- [ ] P12-A · Bounded reflow, pagination, typography and exact semantic seek.
- [ ] P12-B · Accessible text and fixed layouts, TTS and eligible EPUB export.
- [ ] P12-C · Novel source-gap integration and both-media reinstatement tests.

## Phase 13 · Native archive and ebook codecs

[Verified brief](phases/PHASE_13.md) · [Dependencies and exit](ROADMAP.md#phase-13) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-13-checkpoint)

- [ ] P13-A · NDK/toolchain, ABI/16 KiB, dependency and licensing closure.
- [ ] P13-B · RAR4/RAR5/7z comic archives with bounded solid decode.
- [ ] P13-C · Unencrypted MOBI/KF8, restored locators and supported variant limits.

## Phase 14 · Durable downloads and offline reading

[Verified brief](phases/PHASE_14.md) · [Dependencies and exit](ROADMAP.md#phase-14) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-14-checkpoint)

- [ ] P14-A · Subscriber requests, snapshot selections, leases and dedup.
- [ ] P14-B · HTTP resume, JobScheduler and eligible visible transfers.
- [ ] P14-C · Verified Ready replacement, Downloads, storage controls and reader bridge.

## Phase 15 · Activity, history and private lifecycle

[Verified brief](phases/PHASE_15.md) · [Dependencies and exit](ROADMAP.md#phase-15) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-15-checkpoint)

- [ ] P15-A · Monotonic spans, time uncertainty, overlap/masks and Statistics/History.
- [ ] P15-B · Private sessions, safe wipe, capture controls and app protection.
- [ ] P15-C · Privacy-safe widgets/Recent and scoped UI.

## Phase 16 · Update scheduling and notifications

[Verified brief](phases/PHASE_16.md) · [Dependencies and exit](ROADMAP.md#phase-16) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-16-checkpoint)

- [ ] P16-A · Coverage comparison, baseline/delta and dedup receipts.
- [ ] P16-B · Coalesced startup and ~3 h Android wakeup, saved backoff/fairness.
- [ ] P16-C · Feed, priority notifications, safe intents and opt-in auto-download.

## Phase 17 · Native archive and foreign migration

[Verified brief](phases/PHASE_17.md) · [Dependencies and exit](ROADMAP.md#phase-17) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-17-checkpoint)

- [ ] P17-A · Portable archive and staging/receipts.
- [ ] P17-B · Exact Zangetsu, Kotatsu, Redo and Mangayomi paths including qualified legacy/encrypted formats.
- [ ] P17-C · Mihon/Tachiyomi and LNReader.
- [ ] P17-D · Explicit matching, classification, Unmatched and undo.

## Phase 18 · Encrypted state and convergence

[Verified brief](phases/PHASE_18.md) · [Dependencies and exit](ROADMAP.md#phase-18) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-18-checkpoint-replay)

- [ ] P18-A · Canonical wire, cryptographic envelopes/vault and independent vectors.
- [ ] P18-B · Semantic reducers, apply journal and outbox.
- [ ] P18-C · Checkpoints, replay/fork and acknowledged pruning.
- [ ] P18-D · Provider-neutral runner, paused/restarted paired fixture.

## Phase 19 · Drive and OneDrive metadata sync

[Verified brief](phases/PHASE_19.md) · [Dependencies and exit](ROADMAP.md#phase-19) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-19-checkpoint)

- [ ] P19-A · Drive consent and appDataFolder.
- [ ] P19-B · Microsoft personal browser PKCE, App Folder and limited inventory.
- [ ] P19-C · Pair/reconnect/rekey, exact-dataset deletion and provider failure UI.

## Phase 20 · Selected-file synchronization

[Verified brief](phases/PHASE_20.md) · [Dependencies and exit](ROADMAP.md#phase-20) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-20-checkpoint)

- [ ] P20-A · Explicit consent, manifest and quota admission.
- [ ] P20-B · Verified parts, dedup, bounded slice resume and local restore.
- [ ] P20-C · Terminal release, detach/reclaim and repair.

## Phase 21 · Authorized official in-app capabilities

[Verified brief](phases/PHASE_21.md) · [Dependencies and exit](ROADMAP.md#phase-21) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-21-checkpoint)

- [ ] P21-A · Approved catalog/feed operations, attribution and optional Discovery.
- [ ] P21-B · Approved accounts, product scopes and entitlements.
- [ ] P21-C · Licensed readers/offline and withdrawal tests.

## Phase 22 · Offline onboarding and journey integration

[Verified brief](phases/PHASE_22.md) · [Dependencies and exit](ROADMAP.md#phase-22) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-22-checkpoint)

- [ ] P22-A · Original two-media bundled assets and bounded demo scope.
- [ ] P22-B · Seven steps over normal controls, reader and queue with skip/replay/resume.
- [ ] P22-C · Complete guided journeys and equivalent accessible routes.

## Phase 23 · Release integration and emulator qualification

[Verified brief](phases/PHASE_23.md) · [Dependencies and exit](ROADMAP.md#phase-23) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-23-checkpoint)

- [ ] P23-A · Full cross-feature regression, accessibility and upgrade.
- [ ] P23-B · Signed ABI/16 KiB qualification and emulator release workloads.
- [ ] P23-C · Public APKs, corresponding source and notices, verified launch directory counts.

## Phase 24 · Broader Official Sources directory

[Verified brief](phases/PHASE_24.md) · [Dependencies and exit](ROADMAP.md#phase-24) · [Planning checkpoint](../../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-24-checkpoint)

- [ ] P24-A · Intake, capacity and evidence queues.
- [ ] P24-B · Publish 100 cumulative verified active records.
- [ ] P24-C · Publish 200.
- [ ] P24-D · Publish 300 and qualify maintenance.
