# A17 implementation readiness review | 2026-12-21
> Historical planning record. All model assignments are retired. The user chooses the model for each whole phase.
[Request](../prompts/09-A17-2026-12-21.md) overrides planning configuration for this continuation only. GPT-6.3 Astra Light unconfirmed. Replay of check_stage09.py matched 287 source keys, 771 edges, archived trace and A03-A16 checks including 70 distinct A16 cases, 181 edges, 44 tasks and 18 briefs. This checks bindings and counts, not runtime behavior or independent recertification of every historical source.

## Acceptance

Each row is fully specified and planned against the cited contract and its individual [trace](STAGE_09_TRACE.csv) tests. Execute with both media and accessible alternatives. Runtime proof remains due.

## Check 1 - U-VIS-001–002

[BRANDING](../../shared/BRANDING.md) [DESIGN_SYSTEM](../../shared/DESIGN_SYSTEM.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-VIS-001 | P04-A P23-C | Compare Inter Tight 3.004 display, system fallback and both palettes with deployed roles. Reject preload-only body substitutions
U-VIS-002 | P04-A P23-C | Inspect two original SVG page paths and negative space. Rasterize all masks and monochrome at smallest size, check Mantra and “Stories without boundaries.” lockup separately


## Check 2 - U-WHL-001–009

[UI_WHEELS](../../platforms/android/UI_WHEELS.md) [UI_COVERS_AND_ONBOARDING](../../platforms/android/UI_COVERS_AND_ONBOARDING.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-WHL-001 | P22-B P04-B | Confirm each hand on first run and restart. Deferral must leave selection editable
U-WHL-002 | P09-A | Mirror rail in RTL on both hands. Measure safe midpoint and 8 dp gesture clearance, force compact fallback
U-WHL-003 | P09-A | Advance from Comics and reverse from Novels. Only commit changes Library medium
U-WHL-004 | P09-A | Wind through zero ten times each way. Compare floorMod parity and ensure no terminal stop
U-WHL-005 | P09-A | Replay identical releases at different frame rates. Compare displacement at equal timestamps and increasing velocity
U-WHL-006 | P09-A | Bracket 1.15 detents/s and half ties. Check k=7.5 decay, 300 ms ceiling and nonovershooting snap
U-WHL-007 | P09-C | Drop frames across several detents. Require same-frame dispatch, 70 ms separation, no late replay and independent mute
U-WHL-008 | P09-A P09-C | Trace rapid drag under pressure. Reject per-frame queries or stale preview and verify reduced motion path
U-WHL-009 | P09-A P09-C | Regrab mid-coast then cancel on resize. Old generation cannot commit, tick or keep transform


## Check 3 - U-WHL-010–013

[UI_WHEELS](../../platforms/android/UI_WHEELS.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-WHL-010 | P09-A P09-C | Sample commit plus 70 ms hold and 180 ms exit. Reactivation interrupts current fade without duplicate commit
U-WHL-011 | P09-A P09-C | Track center every frame on both hands. Any positive vertical translation fails even when nearly transparent
U-WHL-012 | P09-A P09-C | At rest require zero wheel paint, readable checked label and accessible reactivation with no invisible neighbor focus
U-WHL-013 | P09-A P09-C | Compare terminal scales .90 and .96, squared edge opacity and zero elevation. Reduced motion retains final state


## Check 4 - U-LWH-001–004

[UI_WHEELS](../../platforms/android/UI_WHEELS.md) [UI_NAVIGATION](../../platforms/android/UI_NAVIGATION.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-LWH-001 | P09-B P09-C | Measure horizontal selector centered in safe Library content after rotation. Verify direct selector in short split
U-LWH-002 | P09-B P09-C | Cycle all five statuses in both directions with empty and populated lists. Check independent anchors
U-LWH-003 | P06-B P09-B | Favorite an On Hold work and remove star. Status unchanged and Favorites reachable without cycling
U-LWH-004 | P09-B P09-C | Reverse across wrap mid-drag. Compare poster and selector progress on each frame. Cancel restores live list, at most eight constrained stubs per category


## Check 5 - U-NAV-001–007

[UI_NAVIGATION](../../platforms/android/UI_NAVIGATION.md) [UI_SCREENS](../../platforms/android/UI_SCREENS.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-NAV-001 | P04-B P09-A | Switch from Discovery into other medium. Library restores valid tab or fallback even when prior anchor disappeared
U-NAV-002 | P04-B P09-A | Traverse dock twice by keyboard. Verify checked destination, focus return and preserved scroll
U-NAV-003 | P07-A | Inspect Home shelves with two providers for same work. Require canonical result and usable cached/error states
U-NAV-004 | P04-B P15-B P16-C P23-A | Change hand with large text and reopen drawer. Check upper physical corner and focus return
U-NAV-005 | P04-B P15-B P16-C P23-A | Cross RTL and cutout with both hands. Verify same-side header and rail never share touch area
U-NAV-006 | P04-C P09-C | Disable during preview. Require segments and five chips, separate Favorites and no remaining wheel callbacks
U-NAV-007 | P04-C P22-C | Change motion and navigation independently, restart and force write failure. Require effective state or explicit retry


## Check 6 - U-COV-001–004

[UI_COVERS_AND_ONBOARDING](../../platforms/android/UI_COVERS_AND_ONBOARDING.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-COV-001 | P07-C | Measure 108 dp poster at xhdpi and xxxhdpi. Expect 216 px and capped 216 constrained or 432 balanced
U-COV-002 | P07-C | Recycle during oversized response. Bound transfer and sampled decode, discard stale binding and avoid original retention
U-COV-003 | P07-C | Open 112 dp header at xhdpi. Check 224 px request and separate explicit enlargement with offline fallback
U-COV-004 | P07-C | Fill mixed LRU past 24 MiB constrained and 72 balanced. Verify eviction, stable placeholder geometry and pressure trim


## Check 7 - U-ONB-001–003

[UI_COVERS_AND_ONBOARDING](../../platforms/android/UI_COVERS_AND_ONBOARDING.md)

ID | Tasks | Independent acceptance challenge
---|---|---
U-ONB-001 | P22-A P22-B P22-C | Walk seven steps by touch and accessible actions including hand, media, status, dock, source, reading, download and menu
U-ONB-002 | P22-A P22-B P22-C | Transfer bundled chapter then read offline in both fixture works. Verify missing B chapter 2 and no production rows
U-ONB-003 | P22-A P22-B P22-C | Start offline, kill mid-step, resume, skip and replay. Verify no socket, leaked demo work or overwritten ordinary choices


## Check 8 - Architecture

[Shared](../../shared/ARCHITECTURE.md) and [Android](../../platforms/android/ARCHITECTURE.md) agree on portable Java 8 API domain, typed ports and platform-owned Views, RecyclerView, SQLite, SAF, Keystore and OkHttp. Keep one writer per scope and generation checks across canonical corrections, separate metadata/read preferences, authorized one-unit substitutions and Ready publication. Never promote a local handle, provider entitlement or Android route to portable identity. A second UI runtime or cross-platform DB adapter would add footprint without a second target receipt.

2026-12-21 recheck against [AGP 8.13.2 compatibility](https://developer.android.com/build/releases/agp-8-13-0-release-notes) and [RecyclerView 1.4](https://developer.android.com/jetpack/androidx/releases/recyclerview). Gradle 8.13, Build Tools 35.0.0, JDK 17 and SDK 36 fit both constraints. API 23 floor still requires lint and device verification. Retain pinned transport graph pending P01 lock verification. DEX-only copies must match, requalify native arm64-v8a, armeabi-v7a and universal separately at P13 and P23.

[Storage](../../platforms/android/STORAGE.md) clarified P21 minimum v6 versus combined v9. Executed 12 SQL fences in file order on empty host SQLite 3.49.1, 90 tables and integrity_check ok. This syntax smoke test combines independent stores and proves neither scoped subsets nor populated upgrades. P02 must exercise old facts and rollback. P17 can branch at v6, P18 joins v7 before v8.

## Check 9 - Performance

[Budgets](../../shared/PERFORMANCE.md) against [protocol](../../platforms/android/PERFORMANCE.md). Replay PERF-01 through 10 and supplemental cases on Moto G 1 GB API 23, Nokia 1 Go, physical no-GMS and ARM64 control. Require cold frame/usable and warm usable p90 1.8/2.8/0.9 s, idle aggregate PSS 50 MiB, motion p95 34 ms and missed deadlines at most 8%, DEX APK 9 MiB and installed 32 MiB. Split 32 MiB disposable allowance into 24 cover and 8 metadata, never add another detail cache. Keep decode and transfer single-lane during reader and sync contention. Check warm 40-row SQL at 35 ms p95 and cold at 180, warm cover decode 45 ms p95, local viewport 900 ms p90. Compare paired transfer baseline, CPU time, GPU/frame evidence, energy and thermal state under the same scripted workload. Kill at journal boundaries and verify old Ready before retry. Missing counters or physical runs stay OPEN-005, never infer success from emulators.

## Check 10 - Security

[Android trust](../../platforms/android/ARCHITECTURE.md), [storage](../../platforms/android/STORAGE.md) and [sync](../../platforms/android/TRACKING_AND_SYNC.md). Challenge isolated nonexported evaluator with oversized responses and revoked grants between parse and commit. Broker must deny direct authority and drop late generations. Exercise path escape, hostile archive expansion, failed digest and process death before promotion. No partial Ready, durable prior association survives. Replay stale sign-in after account change, wrong dataset and missing vault key. Deny writes, redact logs and retain recoverable local facts. Kill between outbox/apply and receipt then replay once without duplicating progress, file charge or notification. Inspect backup, recents, cache, external browser and notification boundaries on private transitions. Persistent private stays separately keyed, ephemeral has no disk writer. P05, P10-15 and P17-21 need independent negative evidence before affected gates.

## Check 11 - Phases-01–08

Pass means an executable planning boundary conditional on listed gates. No execution credited. Each challenge supplements the exact trace tests. Retain the indicated default for the risk described. Apply economical limits and review triggers in the linked brief.

### [Phase 01](../../platforms/android/phases/PHASE_01.md) - conditional pass

No prerequisite phase. Sol High · SDK/packaging graph, old-device floor and diagnostics. Offline foundation isolates packaging from later shell.

- P01-A pass, Sol High. Rebuild warm cache offline and compare dependency verification with clean online resolution.
- P01-B pass, Sol High. Inspect merged exports and signer across all three artifacts before installation.
- P01-C pass, Sol High. Kill networking on API 23 and relaunch both empty roots, retain physical receipts.

### [Phase 02](../../platforms/android/phases/PHASE_02.md) - conditional pass

Requires 01. Sol High · scoped contracts with ordered migrations; B uses Max. Storage must precede identity and presentation.

- P02-A pass, Sol High. Race stale generation against sole writer, require no commit.
- P02-B pass, Sol Max. Cut each seed upgrade and compare original facts after retry.
- P02-C pass, Sol High. Invalidate vault key and deny backup or private grant reuse.

### [Phase 03](../../platforms/android/phases/PHASE_03.md) - conditional pass

Requires 02. Sol Max · reversible graphs, incomplete evidence and list projections. Keep reversible identity independent of shell.

- P03-A pass, Sol Max. Replay ambiguous same-name works across media without false merge.
- P03-B pass, Sol High. Verify 25/24/23 deficits under ties and unknown availability.
- P03-C pass, Sol Max. Kill during split then Undo, preserve original IDs and progress.

### [Phase 04](../../platforms/android/phases/PHASE_04.md) - conditional pass

Requires 02. Sol High · typed routes, responsive native states, focus and app lifecycle. Conventional shell can ship to lab before wheel and data.

- P04-A pass, Sol Medium. Reject wrong font digest or mask clipping before token approval.
- P04-B pass, Sol High. Restore across RTL and IME change with stale private destination discarded.
- P04-C pass, Sol High. Check 48 dp controls and 4.5:1 text after failed Settings write.

Fresh "Begin phase 4" replay from AGENTS.md -> Android STATE/PROGRESS (0/75) -> ROADMAP -> PHASE_04 -> model rows and acceptance IDs. Stop before P04-A today. Missing P01 lab install and P02 preferences, invalid epoch and retry receipts. P03 is a sibling. With receipts, verify publisher TTF/OFL, master SVG (SHA-256 matched), pinned host tools and isolated evidence directory. Generate, then check reproducibility. Run brief verifyBuildGraph, domain, storage and UI tests, APK/lint and connected debug and qualification sequence. Exercise UI-01/02 then UI-03/14 then UI-27. On interruption preserve prior passes, compare manifest and compiled hashes, reproduce earliest stale route with OS, hand, locale, generation and Back/IME sequence. Save failing command, evidence path, open IDs and exact next operation in STATE, PROGRESS and matrix before independent Astra High review for cross-scope restoration. Close only with both hand and accessibility evidence and no simulated wheel or library success.

### [Phase 05](../../platforms/android/phases/PHASE_05.md) - conditional pass

Requires 03, 04. Sol High · broker/management split; A and B override. Broker needs both identity and accessible consent.

- P05-A pass, Sol Max. Recheck redirect destination and operation after grant rollover.
- P05-B pass, Astra High. Reject unsigned recipes and exhaust isolated evaluator budget without host access.
- P05-C pass, Sol High. Revoke mid-consent and restore last approved package only.

### [Phase 06](../../platforms/android/phases/PHASE_06.md) - conditional pass

Requires 03, 04. Sol High · atomic facts and intent semantics. Library facts precede live reader callbacks.

- P06-A pass, Sol High. Replay 30 transitions per medium with independent star.
- P06-B pass, Sol Medium. Change sort during paging and reject old cursor without losing selected tab.
- P06-C pass, Sol High. Cancel first-read prompt and verify no synthetic completion stamp.

### [Phase 07](../../platforms/android/phases/PHASE_07.md) - conditional pass

Requires 05, 06. Sol High · bounded catalog composition and cache/rights domain overlap. Real catalog and Library join without waiting for publication.

- P07-A pass, Sol High. Disable a provider mid-query and suppress late results.
- P07-B pass, Sol High. Exercise uncertain counts and source ties without rewriting metadata preference.
- P07-C pass, Sol High. Recycle large covers mid-request and enforce measured decode ceiling.

### [Phase 08](../../platforms/android/phases/PHASE_08.md) - conditional pass

Requires 05. Sol High · signed publication/revocations plus accountable route inventory. Directory approval requires signed evidence independently of native access.

- P08-A pass, Sol Max. Attempt old signed index after withdrawal and preserve watermark.
- P08-B pass, Sol Medium. Reject duplicate storefronts or migration slot in the 50 active count.
- P08-C pass, Sol Medium. Exercise ineligible account and verify no native success credit for external route.


## Check 12 - Phases-09–16

Pass means an executable planning boundary conditional on listed gates. No execution credited. Each challenge supplements the exact trace tests. Retain the indicated default for the risk described. Apply economical limits and review triggers in the linked brief.

### [Phase 09](../../platforms/android/phases/PHASE_09.md) - conditional pass

Requires 06. Sol Max · physical motion, event races, frame coupling. Use Library fixtures before production readers.

- P09-A pass, Sol Max. Reverse during snap, verify signed rebase and zero downward movement.
- P09-B pass, Sol Max. Cancel card transition at wrap and keep Favorites separate.
- P09-C pass, Sol High. Drop frames and verify feedback suppression and equivalent direct controls.

### [Phase 10](../../platforms/android/phases/PHASE_10.md) - conditional pass

Requires 04, 06. Sol High · seekable/media isolation and durable publication; A uses Max. SAF scope precedes reader attachment.

- P10-A pass, Sol Max. Revoke handle between inspection and publication without losing previous generation.
- P10-B pass, Sol High. Bound hostile expansion and reject unsupported baseline encodings explicitly.
- P10-C pass, Sol High. Relink after restart and verify export target identity before overwrite.

### [Phase 11](../../platforms/android/phases/PHASE_11.md) - conditional pass

Requires 07, 10. Sol High · shared lifecycle and comic UI plus specialist rendering/continuity. Attach proven local and source inputs first.

- P11-A pass, Sol High. Race two sessions and accept progress from authoritative writer only.
- P11-B pass, Sol Max. Zoom tall strips under pressure and account all live tile allocations.
- P11-C pass, Sol Max. Fail alternate chapter and return to exact primary locator.

### [Phase 12](../../platforms/android/phases/PHASE_12.md) - conditional pass

Requires 11. Sol Max · reflow, different render modes and revisioned anchors. Reuse reader session without conflating text and page coordinates.

- P12-A pass, Sol Max. Reflow million-word fixture across font changes preserving semantic position.
- P12-B pass, Sol High. Stop speech on scope change and validate accessible fixed-page and export paths.
- P12-C pass, Sol High. Rejoin after one missing unit and compare both-media restart stamps.

### [Phase 13](../../platforms/android/phases/PHASE_13.md) - conditional pass

Requires 12. Sol High · known sources/toolchain qualification and separate isolated native work. Native distribution is independent of download orchestration.

- P13-A pass, Sol High. Verify ABI imports and 16 KiB alignment before enabling decoders.
- P13-B pass, Astra High. Reject truncated RAR and oversized 7z without escaping allocator budget.
- P13-C pass, Astra High. Separate protected inputs from valid MOBI and KF8 with exact corpus receipts.

### [Phase 14](../../platforms/android/phases/PHASE_14.md) - conditional pass

Requires 12. Sol Max · durable queue lifecycle, HTTP and filesystem fencing. Transfer depends on both reader paths, no native format presumption.

- P14-A pass, Sol Max. Cancel one subscriber during duplicate selection and preserve remaining intent.
- P14-B pass, Sol Max. Change validator on resumed range and prohibit mixed-generation append.
- P14-C pass, Sol High. Cut before Ready switch and reopen prior readable copy.

### [Phase 15](../../platforms/android/phases/PHASE_15.md) - conditional pass

Requires 14. Sol High · scoped feature integration with specialized reducer/privacy tasks. Separate observed activity from private lifecycle.

- P15-A pass, Sol Max. Overlap sessions and clock changes without double-counting visible time.
- P15-B pass, Astra High. Kill during wipe and prove private state cannot restore through ordinary routes.
- P15-C pass, Sol High. Verify protected preview and widget redaction after background switch.

### [Phase 16](../../platforms/android/phases/PHASE_16.md) - conditional pass

Requires 15. Sol High · inexact scheduling and grouped local delivery. Coverage comparison follows activity projections.

- P16-A pass, Sol Max. Replay partial scan without manufacturing new chapters.
- P16-B pass, Sol High. Race periodic and foreground admission within one second and avoid duplicate work.
- P16-C pass, Sol High. Deny notification permission while preserving eligible Reading and Completed feed.


## Check 13 - Phases-17–24

Pass means an executable planning boundary conditional on listed gates. No execution credited. Each challenge supplements the exact trace tests. Retain the indicated default for the risk described. Apply economical limits and review triggers in the linked brief.

### [Phase 17](../../platforms/android/phases/PHASE_17.md) - conditional pass

Requires 15. Sol High · phased formats, staged apply and reconciliation. Migration can run independently of update scans.

- P17-A pass, Sol Max. Kill during archive staging and replay receipt without duplicate apply.
- P17-B pass, Sol High. Distinguish producer variants by pinned evidence and reject unknown schema.
- P17-C pass, Sol High. Keep Mihon and LNReader family evidence distinct despite similar fields.
- P17-D pass, Sol Max. Review each classification and keep unmatched titles separate on retry.

### [Phase 18](../../platforms/android/phases/PHASE_18.md) - conditional pass

Requires 16, 17. Sol Max · cross-profile portable state, receipts, exact wire and reducers; C uses Astra Max. Join update and import before remote replication.

- P18-A pass, Sol Max. Compare independent canonical envelope vectors and deny wrong dataset.
- P18-B pass, Sol Max. Replay reordered operations twice without duplicated stats or lost tombstones.
- P18-C pass, Astra Max. Withhold prune on incomplete checkpoint or absent independent recovery proof.
- P18-D pass, Sol Max. Interrupt paired fixture and resume from durable receipt through normal UI.

### [Phase 19](../../platforms/android/phases/PHASE_19.md) - conditional pass

Requires 18. Sol Max · provider integration and lifecycle; A starts at High for documented independent Drive operations. Provider authority follows validated wire.

- P19-A pass, Sol High. Require appDataFolder-only consent and real authorized CRUD.
- P19-B pass, Sol Max. Check personal account PKCE return and ambiguous upload against restricted inventory.
- P19-C pass, Sol Max. Interrupt rekey and preserve prior dataset until exact replacement proof.

### [Phase 20](../../platforms/android/phases/PHASE_20.md) - conditional pass

Requires 19. Sol High · scoped consent and transfer integration; Max for cross-device allocation and publication; C uses Astra High. Selected files need distinct consent after pairing.

- P20-A pass, Sol High. Race quota reservation and rejection, conserve charged capacity.
- P20-B pass, Sol Max. Restore interrupted ranges only after immutable generation verification.
- P20-C pass, Astra High. Delay old writer past terminal release and prevent resurrection or early reclamation.

### [Phase 21](../../platforms/android/phases/PHASE_21.md) - conditional pass

Requires 08, 15. Sol High · supported metadata and provider transitions in distinct grant gates. Conditional approvals require directory and private controls, no cloud prerequisite.

- P21-A pass, Sol High. Publish only approved operations and rerun after grant withdrawal on v6.
- P21-B pass, Astra High. Switch account during entitlement refresh and deny stale product scope.
- P21-C pass, Astra High. Withdraw license during offline read and reject reuse without deleting unrelated content.

### [Phase 22](../../platforms/android/phases/PHASE_22.md) - conditional pass

Requires 09, 14. Sol Medium · specified steps and reuse of normal UI flows. Sol High for lifecycle, scope and Ready integration.. Bundled demo uses wheel and download paths without real credentials.

- P22-A pass, Sol Medium. Validate signed fixture bytes and no ordinary writer capability.
- P22-B pass, Sol High. Kill at each lesson boundary and resume without changing real preferences on replay.
- P22-C pass, Sol Medium. Complete both journeys with assistive controls and network denied.

### [Phase 23](../../platforms/android/phases/PHASE_23.md) - conditional pass

Requires 13, 20, 21, 22. Sol High · release integration, device reports and acceptance verification. Release joins native formats, cloud, licensed paths and tutorial.

- P23-A pass, Sol High. Trace all 47 inherited cases after upgrade with no mock exits.
- P23-B pass, Sol High. Recheck exact signed ABI inventory and physical 16 KiB behavior.
- P23-C pass, Sol High. Compare public source, notices, signer and independently fetched release bytes.

### [Phase 24](../../platforms/android/phases/PHASE_24.md) - conditional pass

Requires 08; P23-C for production wave publication. Sol High · systematic evidence filtering, distinct catalog/territory decisions and publication. Intake follows directory, production publication waits for P23-C.

- P24-A pass, Sol High. Require two reviewers and measured first twenty before extrapolating capacity.
- P24-B pass, Sol High. Verify 50 to 100 predecessor and rollback rejection.
- P24-C pass, Sol High. Verify 100 to 200 continuity after withdrawals and recount distinct catalogs.
- P24-D pass, Sol High. Verify 200 to 300 readback and funded maintenance cadence.


## Check 14 - Registers

[Coverage](STAGE_09_COVERAGE.csv) joins current source and acceptance to individual verdicts. A03 supersedes the initial ZAN-009 entry. [current phase workflow](../../platforms/android/ROADMAP.md#running-a-phase) expand grouped recommendations to one row per task with individual brief overrides, including P19-B Max and P22-B High. Added missing phase defaults directly to briefs 21 and 22. Preserve P08-B/C Medium only for reviewed fields, raise disputes to High. P24 waves retain High for actual publication, routine repeated checks can use Medium. No lower tier substitutes for independent P18-C destructive eligibility review. Cross-document relative file and heading scan found no unresolved Markdown destinations in planning, audits, shared, Android and AGENTS. Checkpoint history is chronological, current handoff takes precedence.

## Check 15 - Readiness

**Planning exit passed for Phase 01 entry only.** No implementation authorized by this audit. All 287 rows have a planned path (180 user, 47 inherited, 51 provider records including one migration, nine operation cases). No missing, partial or conflicting planning rows after corrections. External restrictions remain on the operations below. 735 ordinary plus 36 conditional edges. 47 external and three partial active paths, zero full native credits. No assumption of live availability or permission.

Reproduce with `python docs/planning/audits/check_stage09.py`. Separate empty-store replay now checks ordinary v1-v9 (77 tables), public index (8) and watermark block (5), preparing delete statements to detect invalid foreign keys without executing them. Host success leaves device and historical-data gates open.

### Outstanding blockers and evidence

| Gate and owner | Evidence required for the affected acceptance |
| --- | --- |
| OPEN-001/003/006 and LIM-001/003/004 · reference, producer, format, reader, queue and storage QA | Pinned producer cases, permitted recipes and specimens, eight-format Android profile/reader and both-media real viewport/locator/Ready receipts, importer/backup identity and apply/cut proof. Keep supported local, lawful format and clearly held/unmatched cases available through the owning paths. |
| OPEN-002/004/010 · catalog, operator/compliance, adapter and security | Exact grant/route/eligibility, credential and negative controls by operation and market. The 50 active catalogs are assessments. P08/P23 require actual signed launch receipts and device/route proof. P24 requires three published waves and independent readback, staffing and first 20 actual qualification throughput. The 18 Phase 21 candidate provider rows retain their pending scopes and applicable official fallbacks. |
| OPEN-005 / LIM-005 · Android build and device lab | Actual signed binaries on API 23 ARM32, Go, physical no-GMS and ARM64 including verified 16 KiB, measured PERF-01–10 with thermal and energy controls, OS and supported-lane evidence and appropriate assistive route results. |
| OPEN-007/009 and LIM-002 · lifecycle/data, design, asset and accessibility owners | Real cut, park/wipe, widgets/notifications, adaptive/media/assistive and capture behavior, original licensed art/font and compiled demo receipts. Validate both-media UI-28 journeys, scope barriers and exact source/reader return with device evidence. |
| OPEN-008 · cloud compliance, Android auth, security and storage | Exact production/test registrations and supported least-scope accounts, eligible Drive workload terms/permissions and provider CRUD, head/tail pruning and rekey/two-writer proof, exact scoped selected-file rights, restore, terminal release and reclaim. Local/offline and portable paths retain their own acceptance. |
| OPEN-011 · project, distribution and release owners | Production application ID and signing certificate/custody, project and compiled component licensing, exact sources/notices and user-key libmobi recombination evidence, distribution approval and verified public bytes. Development identity/signing is handled in Phase 01. |

Before P01-A, archive explicit authorization and check existing work, JDK 17, SDK 36, Build Tools 35.0.0, Gradle 8.13 digest, license and repository access. Missing inputs hold the affected build. Disposable lab key only. Device shortages hold P01-C acceptance, not graph setup. Android remains 0/24 started, 0/75 done. No release or store publication approval.

## Final Implementation Model Recommendation

[current phase workflow](../../platforms/android/ROADMAP.md#running-a-phase) and [phase workflow](../../platforms/android/ROADMAP.md#running-a-phase). GPT-6.2 throughout implementation. This supersedes earlier 6.3 reviewer suggestions including A16, without changing the requested audit configuration. Use Sol High for P01-A and general integration. Across 75 tasks retain Sol Medium 6, High 38, Max 23, Astra High 7 and Max 1. Reserve Medium for fixed assets, previously reviewed inputs and deterministic evidence. Use Sol Max for hard-to-detect ordering, identity, motion, durability and convergence errors. Independent Astra review covers hostile parsers, isolation, credentials, withdrawal and irreversible loss. P18-C needs separate Astra Max review before pruning. Hold failed operations and preserve the smallest failing replay, IDs, build and last durable state before escalation. Verify availability and allowance per run. No assumed cost or automatic model change.
