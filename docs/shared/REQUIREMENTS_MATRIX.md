# Requirements matrix

## Android 02 implementation evidence

| Checkpoint | Assigned requirements | Implementation | Runtime disposition |
| --- | --- | --- | --- |
| P02-A | U-PER-007 | Scoped settings, foreground admission, writer fences and receipts | Host and emulator cases passed. Eight concurrent callers passed for each medium. Independent review passed. |
| P02-B | U-PER-007, U-PER-014, U-CAT-012, U-CAT-013, U-INC-003, U-INC-004 | Scoped v1–3 migrations, recovery and repair cursor | Framework checks passed on both APIs. Independent review closed after cross-media validation repair. Revised API 23 Upgrade and Perf03 passed. M23 160/160 passed. Revised M36T Upgrade, Scope and Perf03 passed. M36T 160/160 passed. Signed v4 startup regression passed using focused fully drawn marks. UI observation latency is an upper bound. |
| P02-C | U-PLT-010, U-CAT-023, U-CAT-024, U-INC-001, U-INC-002, U-INC-003, U-INC-004, U-SYN-017, U-SYN-020 | Vault, memory store, export allowlist, backup exclusions and lazy app open | Lab grants and compiled exclusions exercised. Revised lifecycle cuts passed first attempt. M23 backup disabled, M36T denied. D2D unavailable, QA retains transport check. Independent review passed. |


2026-12-29 · Android Phase 02 complete. P02-A/B/C passed. Next on request is Phase 03, starting with prerequisite verification. [Phase 02 evidence](../platforms/android/PHASE_02_EVIDENCE.md#resume-audit).

2026-12-21 · [Stage 09 planning exit](../planning/audits/STAGE_09_A17.md) · [Individual coverage](../planning/audits/STAGE_09_COVERAGE.csv). All 24 phases pending. [Android evidence](../platforms/android/PROGRESS.md#phase-01--build-packages-and-verification)

Each U row links to its authoritative wording and source history. All U IDs come from [the original Stage 01 baseline](../planning/USER_REQUIREMENTS.stage-01-original.md), the [Stage 01 amendment](../planning/prompts/01-project-foundation-amendment-2026-12-08.md), or both. The [amendment audit](../planning/audits/STAGE_01_AMENDMENT_2026-12-08.md) lists new IDs and retained baseline clauses. The planning stages name the owners of future contracts and evidence. Dependencies name related requirements that must be available or reconciled to verify the row. Where IDs depend on each other, verify the joint behavior in the owning stages.

The acceptance column defines evidence to gather. Each section links to its current product specification. Add the specific contract and test link as an owner closes planning. Use both Comics and Novels wherever applicable under U-MED-003.

## Delivery and verification

Android amendment 2026-12-27 · All phase assignments use [emulator-only verification](../platforms/android/ROADMAP.md#emulator-verification), including U-PLT-008, U-PER-001–014, U-WHL-013 and OPEN-005/LIM-005. This supersedes earlier target and measurement gates. Historical receipts retain their original scope.

These defaults apply individually to every requirement. The [Android delivery assignments](#stage-08-android-delivery-assignments) map each ID to its phase/tasks and acceptance. Add an evidence-linked override keyed by ID as implementation or verification changes. Use independent statuses for behavior, external prerequisites, device measurements and release qualification.

| Applies to | Planning coverage | Android implementation phase | Implementation status | Verification status |
| --- | --- | --- | --- | --- |
| All U, REF-F, OFF-S and OFF-P IDs unless updated below | U wording covered. REF-F and OFF carry source evidence. Outstanding planning and release gates have named owners. | Assigned to 75 checkpoints. Verified briefs cover Android Phases 01–24. [Roadmap](../platforms/android/ROADMAP.md) · [Stage 08 exit and open evidence](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#stage-08-exit-and-stage-09-entry-readiness). | Pending | Runtime unverified |
| U-PLT-005, U-PLT-013, U-PLT-014, U-PLT-015 | As above | [P01-A](../platforms/android/STATE.md#phase-01-evidence) | Locked Android graph and Java 8 domain boundary implemented | Offline graph and debug tests rechecked 2026-12-27. Host clean online and offline builds passed. Feature portability and later workloads pending. |
| U-PLT-001, U-PLT-002, U-PLT-003, U-PER-004 | As above | [P01-B](../platforms/android/STATE.md#phase-01-evidence) | DEX-only lab packages and upgrade checks implemented | Signed v1/v2, rejection and marker passed on x86 and x86_64 emulators. Both versions and observer signatures rechecked 2026-12-27. [Phase 01 waiver](../platforms/android/STATE.md#phase-01-waiver) allows development to proceed. Physical ABI, installed size and later release evidence open. |
| U-PLT-004, U-PLT-006, U-PLT-007, U-PLT-008, U-PLT-009, U-PLT-012, U-PER-001, U-PER-002 | As above | [P01-C](../platforms/android/STATE.md#phase-01-evidence) | Library and platform harness implemented for empty roots | API 23 and 36 emulator smoke passed. No attached target on 2026-12-27 recheck. [Phase 01 waiver](../platforms/android/STATE.md#phase-01-waiver) allows development to proceed. Physical lanes, full measurement series and later workloads open. |

## Product identity

[Product specification and scenarios](PRODUCT_SPEC.md#product-identity)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-IDN-001](../planning/USER_REQUIREMENTS.md#u-idn-001) | 01, 07 | — | App identity and release materials use Mantra. |
| [U-IDN-002](../planning/USER_REQUIREMENTS.md#u-idn-002) | 01, 07 | U-IDN-001 | Approved brand and launch materials carry “Stories without boundaries.” |
| [U-IDN-003](../planning/USER_REQUIREMENTS.md#u-idn-003) | 01, 08, 09 | U-REF-007 | Release audit confirms public availability, corresponding source and redistributable assets with license notices. |
| [U-IDN-004](../planning/USER_REQUIREMENTS.md#u-idn-004) | 01, 07 | U-MED-003, U-RDR-001, U-LIB-001 | A Comics and a Novels journey each reaches discovery, reading, library management and built-in tracking. |

## Reference Applications

[Product specification and scenarios](PRODUCT_SPEC.md#reference-applications)

The [Stage 02 coverage and evidence index](../planning/research/REFERENCE_HANDOFF.md) records source and snapshot dates, open claims and validation owners. The REF-F rows below cover inherited behavior. ENH records are optional and require approval to enter implementation scope.

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-REF-001](../planning/USER_REQUIREMENTS.md#u-ref-001) | 02, 05, 07 | U-REF-008 | Inventory covers animations, UI, menus, navigation, Discovery, details, reader and smaller features with source provenance. |
| [U-REF-002](../planning/USER_REQUIREMENTS.md#u-ref-002) | 02, 07 | U-REF-007, U-REF-008 | Inventory identifies the actual font families, hierarchy and color schemes from deployed assets or inspected source. |
| [U-REF-003](../planning/USER_REQUIREMENTS.md#u-ref-003) | 02, 05 | U-REF-008 | Inventory traces downloads and recovery, chapter management and source comparison to inspected implementation paths. |
| [U-REF-004](../planning/USER_REQUIREMENTS.md#u-ref-004) | 02, 05 | U-REF-008 | Inventory includes reader modes, customization, gestures and smaller controls from inspected evidence. |
| [U-REF-005](../planning/USER_REQUIREMENTS.md#u-ref-005) | 02, 04, 06 | U-REF-008 | Inventory separates extension formats, runtime capabilities, interoperability and backup parsing with evidence for each. |
| [U-REF-006](../planning/USER_REQUIREMENTS.md#u-ref-006) | 02, 09 | U-REF-001–U-REF-005, U-MED-003 | Each relevant feature, including small quality-of-life behavior, reaches an acceptance case or cites the specific conflicting Mantra requirement. |
| [U-REF-008](../planning/USER_REQUIREMENTS.md#u-ref-008) | 02, 09 | U-REF-001–U-REF-005 | Important claims point to inspected code, deployed artifacts or reproducible observations with revision or date. Unverified claims have a validation owner. |
| [U-REF-007](../planning/USER_REQUIREMENTS.md#u-ref-007) | 02, 07, 09 | U-IDN-003, U-VIS-002 | License and asset review accounts for IP, notices and redistribution rights. Mantra uses original identity assets. |

## Platforms and Performance

[Product specification and scenarios](PRODUCT_SPEC.md#platforms-and-performance)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-PLT-001](../planning/USER_REQUIREMENTS.md#u-plt-001) | 04, 08, 09 | U-PLT-004, U-PLT-012 | Verify the signed arm64-v8a artifact and install, read and upgrade it on its target. |
| [U-PLT-002](../planning/USER_REQUIREMENTS.md#u-plt-002) | 04, 08, 09 | U-PLT-004, U-PLT-012 | Verify the signed armeabi-v7a artifact and install, read and upgrade it on a 32-bit target. |
| [U-PLT-003](../planning/USER_REQUIREMENTS.md#u-plt-003) | 04, 08, 09 | U-PLT-001, U-PLT-002 | Install and upgrade the signed universal artifact on both target classes and verify all shipped native libraries if applicable. |
| [U-PLT-004](../planning/USER_REQUIREMENTS.md#u-plt-004) | 04, 07, 09 | U-PLT-001–U-PLT-003, U-PLT-012 | Run core journeys across supported version boundaries, screen sizes and hardware, including old 32-bit and no-Play-Services targets. Record feasibility limits. |
| [U-PLT-012](../planning/USER_REQUIREMENTS.md#u-plt-012) | 04, 09 | U-PLT-004, U-PLT-008, U-PLT-010 | Compare lower candidate versions against supported features, dependencies, security and measured performance. Verify the selected floor by build and device acceptance. |
| [U-PLT-005](../planning/USER_REQUIREMENTS.md#u-plt-005) | 04, 08 | U-MED-003 | Architecture traces platform-independent specifications, portable contracts and reusable domain rules separately from Android bindings, with Windows, Linux, macOS, iOS and iPadOS treated as future options. |
| [U-PLT-013](../planning/USER_REQUIREMENTS.md#u-plt-013) | 04, 06 | U-PLT-005, U-SYN-016 | A non-Android consumer can decode the same versioned IDs, locators and sync fixtures without adopting Android storage or UI types. |
| [U-PLT-014](../planning/USER_REQUIREMENTS.md#u-plt-014) | 04, 09 | U-PLT-005, U-PLT-008 | Stack review justifies each abstraction with a present need and verifies Android size, startup and memory costs against the budgets. |
| [U-PLT-006](../planning/USER_REQUIREMENTS.md#u-plt-006) | 04, 09 | U-PLT-007, U-PLT-008 | Release meets the startup, interaction and resource gates on the weakest supported profile. |
| [U-PLT-007](../planning/USER_REQUIREMENTS.md#u-plt-007) | 04, 08, 09 | U-PLT-006, U-PLT-008, U-PER-001–U-PER-014 | Phase checkpoints run low-end workloads when they change, and regression evidence accompanies relevant milestones from the first runnable build. |
| [U-PER-001](../planning/USER_REQUIREMENTS.md#u-per-001) | 04, 09 | U-PLT-007, U-PLT-008 | Measure cold and warm startup on named low-end profiles using defined start and ready events. |
| [U-PER-002](../planning/USER_REQUIREMENTS.md#u-per-002) | 04, 09 | U-PLT-007, U-PLT-008 | Measure stabilized idle RAM and active steady-state and peak RAM across both readers and app navigation. |
| [U-PER-003](../planning/USER_REQUIREMENTS.md#u-per-003) | 04, 09 | U-PLT-007, U-PLT-008 | Capture CPU and GPU work across repeatable reading and scrolling workloads. |
| [U-PER-004](../planning/USER_REQUIREMENTS.md#u-per-004) | 04, 09 | U-PLT-001–U-PLT-003, U-PLT-008 | Record compressed APK bytes for every artifact and installed footprint on the expected profile. |
| [U-PER-005](../planning/USER_REQUIREMENTS.md#u-per-005) | 04, 07, 09 | U-PLT-008, U-WHL-008, U-LWH-002 | Record frame timing and input response during scrolling, both wheels and conventional navigation on a low-end device. |
| [U-PER-006](../planning/USER_REQUIREMENTS.md#u-per-006) | 04, 05, 07, 09 | U-PLT-008, U-RDR-004, U-COV-001 | Measure decode work, rendered size and peak allocation for card covers and high-resolution comic pages. |
| [U-PER-007](../planning/USER_REQUIREMENTS.md#u-per-007) | 04, 09 | U-PLT-008, U-CAT-005 | Run named indexed queries and browse a representative large collection while recording query latency and retained memory. |
| [U-PER-008](../planning/USER_REQUIREMENTS.md#u-per-008) | 04, 05, 09 | U-PLT-008, U-CAT-017, U-RDR-004 | Measure first render, chapter transition and restore latency for large chapters and lengthy novels. |
| [U-PER-009](../planning/USER_REQUIREMENTS.md#u-per-009) | 04, 05, 06, 09 | U-PLT-008, U-DLD-008, U-UPD-005 | Run downloads and scheduled work alongside active reading, recording resource, completion and responsiveness costs. |
| [U-PER-010](../planning/USER_REQUIREMENTS.md#u-per-010) | 04, 09 | U-PLT-008, U-PER-009 | Compare battery cost over reproducible idle and active scenarios with relevant jobs enabled and disabled. |
| [U-PER-011](../planning/USER_REQUIREMENTS.md#u-per-011) | 04, 05, 09 | U-PLT-008, U-DLD-008, U-COV-004 | Account for app data, content and cache separately, then exercise eviction and a constrained-storage workflow. |
| [U-PER-012](../planning/USER_REQUIREMENTS.md#u-per-012) | 04, 09 | U-PLT-008, U-CAT-001, U-SYN-015 | Count network requests and transferred bytes for repeat visits, updates and a small synchronization delta. |
| [U-PER-013](../planning/USER_REQUIREMENTS.md#u-per-013) | 04, 06, 09 | U-PLT-008, U-SYN-015, U-SYN-018 | Measure cloud storage, requests, transfer bytes and completion under tiny edits, conflicts and recovery. |
| [U-PER-014](../planning/USER_REQUIREMENTS.md#u-per-014) | 04, 05, 06, 09 | U-PLT-008, U-PLT-010, U-DLD-007 | Force low-memory process recovery during reading and queued work. Measure restoration and verify committed data and progress. |
| [U-PLT-008](../planning/USER_REQUIREMENTS.md#u-plt-008) | 04, 08, 09 | U-PLT-004, U-PER-001–U-PER-014 | Name Android emulator profiles, fixtures, metric units, reproducible procedures, budgets and regression thresholds for all workloads. |
| [U-PLT-009](../planning/USER_REQUIREMENTS.md#u-plt-009) | 04, 05, 07 | U-PLT-008, U-NAV-007 | Under memory, scroll and concurrency stress, confirm bounded allocation, caching and concurrency, lazy and incremental work, virtualized lists and a measured adaptive rendering path. |
| [U-PLT-015](../planning/USER_REQUIREMENTS.md#u-plt-015) | 04, 08, 09 | U-PLT-008, U-PLT-014 | Dependency and work inventory justifies each runtime, service and abstraction and checks for redundant processing during repeated operations. |
| [U-PLT-010](../planning/USER_REQUIREMENTS.md#u-plt-010) | 04, 05, 06 | U-DLD-007, U-INC-003, U-SYN-019 | Open core local flows offline, interrupt writes and recover committed state. Review modular boundaries, secure storage, failure paths and maintenance ownership. |
| [U-PLT-011](../planning/USER_REQUIREMENTS.md#u-plt-011) | 04, 06 | U-SYN-001 | Exercise reading and tracking with sync disabled and cloud sync using a supported user account without a dedicated server. |

## Media Categories

[Product specification and scenarios](PRODUCT_SPEC.md#media-categories)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-MED-001](../planning/USER_REQUIREMENTS.md#u-med-001) | 04, 05, 07 | U-IDN-004 | Comics category and test fixtures account for manga, manhwa, manhua, comics and webtoons. |
| [U-MED-002](../planning/USER_REQUIREMENTS.md#u-med-002) | 04, 05, 07 | U-IDN-004 | Novels category and test fixtures account for novels, web novels, books and ebooks. |
| [U-MED-003](../planning/USER_REQUIREMENTS.md#u-med-003) | 04–09 | U-MED-001, U-MED-002 | Each applicable acceptance case covers both categories or records a specific, evidence-backed exception. |

## Discovery, Extensions and Canonical Titles

[Product specification and scenarios](PRODUCT_SPEC.md#discovery-extensions-and-canonical-titles)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-CAT-001](../planning/USER_REQUIREMENTS.md#u-cat-001) | 02, 03, 04, 07 | U-REF-001, U-OFF-001, U-CAT-018 | Show the intended Home flows. With each source disabled, verify its contribution and requests are absent, then verify explicit opt-in. |
| [U-CAT-002](../planning/USER_REQUIREMENTS.md#u-cat-002) | 04, 07 | U-CAT-001, U-CAT-004 | Blend enabled sources into a unified searchable projection with one card per compatible work and retained listing provenance. |
| [U-CAT-003](../planning/USER_REQUIREMENTS.md#u-cat-003) | 04, 07 | U-CAT-002, U-CAT-004 | A Dungeon Reset fixture listed by Atsumaru and Weeb Central surfaces once. A title unique to either source remains discoverable. |
| [U-CAT-004](../planning/USER_REQUIREMENTS.md#u-cat-004) | 04, 05 | U-MED-003, U-CAT-020 | Resolve normalized titles, aliases, source mappings and metadata with evidence. Keep incompatible languages, translations or editions distinct using positive and negative fixtures. |
| [U-CAT-020](../planning/USER_REQUIREMENTS.md#u-cat-020) | 04, 06, 07 | U-CAT-004, U-CAT-005, U-SYN-008 | Reject a known false merge and let the user correct an existing wrong mapping. Check library, progress, download and sync invariants after the correction. |
| [U-CAT-005](../planning/USER_REQUIREMENTS.md#u-cat-005) | 04, 06, 07 | U-CAT-004, U-LIB-007, U-STA-001, U-SYN-008 | Two compatible listings resolve to the same work across Discovery, search, library, tracking, progress, statistics and sync while retaining edition data needed for reading. |
| [U-CAT-006](../planning/USER_REQUIREMENTS.md#u-cat-006) | 04, 07 | U-CAT-007, U-CAT-013 | Find and change the default metadata source inside Extensions settings. |
| [U-CAT-007](../planning/USER_REQUIREMENTS.md#u-cat-007) | 04, 07 | U-CAT-004, U-CAT-006, U-COV-003 | Switch the default and verify synopsis, cover and other supported fields. Remove a preferred field and exercise the documented fallback. |
| [U-CAT-021](../planning/USER_REQUIREMENTS.md#u-cat-021) | 02, 07 | U-REF-001, U-VIS-001, U-CAT-007 | Compare Mantra details layout and available operations to the inspected Zangetsu behaviors, with Mantra branding and interaction styling. |
| [U-CAT-008](../planning/USER_REQUIREMENTS.md#u-cat-008) | 04, 05, 07 | U-CAT-004, U-OFF-008 | The first Read action includes every compatible reading source containing the title. Exercise source enablement, edition and entitlement boundaries, and label external access accurately. |
| [U-CAT-009](../planning/USER_REQUIREMENTS.md#u-cat-009) | 04, 05 | U-CAT-008, U-CAT-017 | Count distinct available chapters across duplicate listing entries and rank compatible sources by descending count. |
| [U-CAT-010](../planning/USER_REQUIREMENTS.md#u-cat-010) | 05, 07 | U-CAT-009 | The highest coverage source appears first with a star. Equal coverage follows a documented tie rule. |
| [U-CAT-011](../planning/USER_REQUIREMENTS.md#u-cat-011) | 02, 05, 07 | U-REF-003, U-CAT-009 | Counts 25, 24 and 23 produce a starred leader and row deficits −1 and −2. An unknown count displays its actual state. |
| [U-CAT-012](../planning/USER_REQUIREMENTS.md#u-cat-012) | 04, 05, 06 | U-CAT-008, U-CAT-013, U-SYN-008 | Select a source, restart and re-open that title. Verify the selection persists at title scope. |
| [U-CAT-013](../planning/USER_REQUIREMENTS.md#u-cat-013) | 04, 05, 07 | U-CAT-006, U-CAT-012 | Changing metadata leaves the title source intact. Changing a title source leaves metadata settings intact. |
| [U-CAT-014](../planning/USER_REQUIREMENTS.md#u-cat-014) | 04, 05 | U-CAT-008, U-CAT-017 | Paged and continuous reading stop on a verified intermediate gap before later content with that source. |
| [U-CAT-015](../planning/USER_REQUIREMENTS.md#u-cat-015) | 05, 07 | U-CAT-014, U-CAT-016 | With chapters 21–23 missing from the preferred source, the reader shows “Chapter 21 is missing. Load from another source?” inline at the chapter boundary. |
| [U-CAT-016](../planning/USER_REQUIREMENTS.md#u-cat-016) | 05, 06, 07 | U-CAT-012, U-CAT-014, U-CAT-017 | Choose a compatible substitute at the gap, resume reading with progress recorded and reopen the same title with its permanent preference intact. |
| [U-CAT-017](../planning/USER_REQUIREMENTS.md#u-cat-017) | 04, 05, 06 | U-CAT-004, U-RDR-002 | Verify gap detection and progress continuity with volumes, decimals, specials, translations, editions and source-specific numbering. |
| [U-CAT-022](../planning/USER_REQUIREMENTS.md#u-cat-022) | 05, 07 | U-MED-003, U-CAT-006–U-CAT-017 | Repeat first-read source selection, metadata choice, missing-chapter prompting, substitution and restore with a comic and a novel. |
| [U-CAT-018](../planning/USER_REQUIREMENTS.md#u-cat-018) | 02, 04, 06, 07 | U-CAT-023, U-CAT-024, U-SYN-007 | Exercise installation, configuration, management, enabling, disabling, upgrading and removal with scoped state and rollback on failure. |
| [U-CAT-019](../planning/USER_REQUIREMENTS.md#u-cat-019) | 02, 04 | U-REF-005, U-CAT-023, U-REF-007 | Publish a per-ecosystem compatibility assessment for catalog import, installation and permitted runtime operations with licensed Comics and Novels fixtures. |
| [U-CAT-023](../planning/USER_REQUIREMENTS.md#u-cat-023) | 04, 06 | U-CAT-018, U-CAT-024, U-PLT-010 | Exercise permission denials, quota exhaustion, version mismatch, credential access controls and fault recovery for isolated extensions. |
| [U-CAT-024](../planning/USER_REQUIREMENTS.md#u-cat-024) | 04, 06, 09 | U-CAT-023, U-OFF-005, U-INC-003 | Verify successful, denied, interrupted and failed extension operations preserve unrelated data confidentiality and integrity, official account authority and application integrity across restart. |

## Official Sources

[Product specification and scenarios](PRODUCT_SPEC.md#official-sources)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-OFF-001](../planning/USER_REQUIREMENTS.md#u-off-001) | 03, 04, 07 | U-MED-003, U-OFF-005, U-OFF-008 | Search the distinct official directory for free and paid providers across all listed media. Show an existing-account sign-in path when supported. |
| [U-OFF-002](../planning/USER_REQUIREMENTS.md#u-off-002) | 03, 08, 09 | U-OFF-003, U-OFF-006–U-OFF-009 | Verify 50 approved distinct active launch catalogs have individual evidence, a truthful access classification and the best documented permitted path. Preserve merger and succession history and resolve the resulting distinct-slot gaps before release. |
| [U-OFF-003](../planning/USER_REQUIREMENTS.md#u-off-003) | 03 | U-OFF-002, U-OFF-009 | Retain dated selection evidence for popularity, readership, region and market relevance, with a defensible cutoff review. |
| [U-OFF-009](../planning/USER_REQUIREMENTS.md#u-off-009) | 03, 09 | U-OFF-002, U-OFF-003 | Compare the roster against significant regional and global candidates. Any substitution retains a named predecessor, supporting market evidence and a recorded decision. |
| [U-OFF-004](../planning/USER_REQUIREMENTS.md#u-off-004) | 03, 04, 08 | U-OFF-001, U-OFF-002 | Publish a rollout for hundreds of verified free and paid providers with targeted waves of 100, 200 and 300 active searchable records. Measure verified records separately from integration count and validate publication, refresh, retirement and offline search. |
| [U-OFF-005](../planning/USER_REQUIREMENTS.md#u-off-005) | 03, 04, 05 | U-OFF-006–U-OFF-008, U-DLD-011 | For each provider and entitlement, verify allowed authentication, subscriptions, purchases, browsing, search, reading and permitted downloading with an actionable alternative for unavailable actions. |
| [U-OFF-006](../planning/USER_REQUIREMENTS.md#u-off-006) | 03, 04 | U-OFF-005, U-OFF-007 | Record the official API or SDK and authorization for native use, or test the best permitted official reader or link handoff. |
| [U-OFF-007](../planning/USER_REQUIREMENTS.md#u-off-007) | 03, 04, 09 | U-OFF-002, U-OFF-008 | Audit omissions and unsupported conditions. Restricted access remains gated, including DRM, paywalls and account permissions. |
| [U-OFF-008](../planning/USER_REQUIREMENTS.md#u-off-008) | 03, 04, 07 | U-OFF-005–U-OFF-007 | Matrix and user-facing UI agree on full native, partial and external access. External reading is labeled with its destination and never counted as native. |

## Readers and Local Content

[Product specification and scenarios](PRODUCT_SPEC.md#readers-and-local-content)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-RDR-001](../planning/USER_REQUIREMENTS.md#u-rdr-001) | 02, 05 | U-REF-001, U-REF-004, U-MED-003 | Trace both reference reader inventories through reachable settings and use cases, including smaller behaviors and explicit exceptions. |
| [U-RDR-002](../planning/USER_REQUIREMENTS.md#u-rdr-002) | 02, 05, 07 | U-RDR-001, U-RDR-006, U-MED-003 | Exercise modes, navigation, gestures, customization, accessibility, bookmarks, preloading, restoration, offline use and applicable research features with both media. |
| [U-RDR-006](../planning/USER_REQUIREMENTS.md#u-rdr-006) | 02, 05, 07 | U-RDR-001, U-VIS-001 | Exercise applicable typography controls on a long novel and verify position remains stable during relayout and restoration. |
| [U-RDR-003](../planning/USER_REQUIREMENTS.md#u-rdr-003) | 05 | U-RDR-004, U-REF-007 | Import fixtures for CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3. For each, record supported variants, restrictions and actionable failure behavior. |
| [U-RDR-004](../planning/USER_REQUIREMENTS.md#u-rdr-004) | 04, 05 | U-PER-006, U-PER-008, U-RDR-003 | On constrained Android emulators, measure large comic chapters and high-resolution images alongside long novels within the agreed reader budgets. |
| [U-RDR-005](../planning/USER_REQUIREMENTS.md#u-rdr-005) | 05, 07 | U-CAT-021, U-MED-003 | In both media, chapter-name rows omit publication dates beneath the name across details and reader chapter selection. |

## Downloads

[Product specification and scenarios](PRODUCT_SPEC.md#downloads)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-DLD-001](../planning/USER_REQUIREMENTS.md#u-dld-001) | 02, 05 | U-REF-003, U-REF-007 | Map actual Kotatsu-Redo scheduling, storage and recovery behavior to Mantra contracts and cases. Record necessary deviations and the evidence backing them. |
| [U-DLD-002](../planning/USER_REQUIREMENTS.md#u-dld-002) | 05, 09 | U-DLD-001, U-DLD-006–U-DLD-008, U-DLD-012 | Review feature and failure cases against the reference-derived queue and offline contracts. |
| [U-DLD-003](../planning/USER_REQUIREMENTS.md#u-dld-003) | 05, 07 | U-DLD-004, U-MED-003 | Long-press a chapter name and chapter number to reach its download action with an accessible equivalent. |
| [U-DLD-004](../planning/USER_REQUIREMENTS.md#u-dld-004) | 05, 07 | U-DLD-003, U-DLD-008 | Download one chapter and a chosen set of chapters. Verify only selected eligible items enter the queue. |
| [U-DLD-005](../planning/USER_REQUIREMENTS.md#u-dld-005) | 05, 07 | U-DLD-008, U-CAT-012 | Queue an entire title and verify eligible entries and treatment of already-downloaded or restricted content. |
| [U-DLD-006](../planning/USER_REQUIREMENTS.md#u-dld-006) | 05 | U-DLD-008, U-DLD-012 | Persist pending work and show resumability, retries and cancellation with deterministic fault and queue fixtures. |
| [U-DLD-012](../planning/USER_REQUIREMENTS.md#u-dld-012) | 05 | U-DLD-006–U-DLD-008, U-PLT-010 | Interrupt both a transfer and finalization, with recoverable and terminal failures. Retry without losing confirmed offline data or leaving false completion. |
| [U-DLD-007](../planning/USER_REQUIREMENTS.md#u-dld-007) | 04, 05 | U-DLD-006, U-DLD-012, U-PER-014 | Terminate the app and reboot mid-job. Recover persisted work and keep completed items intact once the OS permits a resume. |
| [U-DLD-008](../planning/USER_REQUIREMENTS.md#u-dld-008) | 04, 05 | U-CAT-017, U-PLT-008, U-DLD-012 | Stress simultaneous requests, verify bounded concurrency and reject duplicates. Exercise missing permission, unavailable storage and full storage without corrupting downloads. |
| [U-DLD-010](../planning/USER_REQUIREMENTS.md#u-dld-010) | 05 | U-DLD-008, U-RDR-002 | In airplane mode after cold launch, open a completed eligible comic chapter and novel chapter and resume progress. |
| [U-DLD-009](../planning/USER_REQUIREMENTS.md#u-dld-009) | 05, 07 | U-DLD-006, U-NAV-004 | Open Downloads and inspect pending, running, interrupted, failed and completed jobs with supported actions. |
| [U-DLD-011](../planning/USER_REQUIREMENTS.md#u-dld-011) | 05, 07 | U-MED-003, U-DLD-003–U-DLD-010, U-DLD-012 | Run individual, multiselect, whole-title, recovery and offline cases for Comics and Novels wherever supported. |

## Library, Tracking and Favorites

[Product specification and scenarios](PRODUCT_SPEC.md#library-tracking-and-favorites)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-LIB-001](../planning/USER_REQUIREMENTS.md#u-lib-001) | 06, 07, 09 | U-IDN-004, U-CAT-005 | Mantra handles local reading and tracking. Inspect integrations and network traces for absence of external tracker services. [TRK-01/03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-002](../planning/USER_REQUIREMENTS.md#u-lib-002) | 06, 07 | U-LIB-007 | Assign a canonical title to Plan to Read and find it in that category. [TRK-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-003](../planning/USER_REQUIREMENTS.md#u-lib-003) | 06, 07 | U-LIB-007, U-UPD-001 | Assign a canonical title to Reading and find it in that category. [TRK-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-004](../planning/USER_REQUIREMENTS.md#u-lib-004) | 06, 07 | U-LIB-007 | Assign a canonical title to On Hold and find it in that category. [TRK-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-005](../planning/USER_REQUIREMENTS.md#u-lib-005) | 06, 07 | U-LIB-007, U-UPD-004 | Assign a canonical title to Completed and find it in that category. [TRK-01/03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-006](../planning/USER_REQUIREMENTS.md#u-lib-006) | 06, 07 | U-LIB-007 | Assign a canonical title to Dropped and find it in that category. [TRK-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-007](../planning/USER_REQUIREMENTS.md#u-lib-007) | 04, 06 | U-CAT-005, U-LIB-002–U-LIB-006, U-SYN-016 | Reassignment, import and concurrent sync preserve at most one category per canonical title. [TRK-01/03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-008](../planning/USER_REQUIREMENTS.md#u-lib-008) | 06, 07 | U-LIB-003, U-LIB-007 | Begin reading, choose each supported prompt outcome and restart. Retain the choice and follow the documented re-prompt policy. [TRK-02](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-009](../planning/USER_REQUIREMENTS.md#u-lib-009) | 06, 07 | U-LIB-007, U-LIB-010 | Long-press title surfaces to assign, reassign, remove category, favorite and unfavorite, with an accessible alternative. [TRK-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-LIB-010](../planning/USER_REQUIREMENTS.md#u-lib-010) | 06, 07 | U-LIB-007, U-SYN-003 | An uncategorized favorite appears in the separate Favorites tab. Reassignment or category removal leaves it favorited. [TRK-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |

## Updates and Notifications

[Product specification and scenarios](PRODUCT_SPEC.md#updates-and-notifications)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-UPD-001](../planning/USER_REQUIREMENTS.md#u-upd-001) | 04, 06 | U-LIB-003, U-LIB-005, U-UPD-005 | Eligible titles are checked on cold start and foreground opening through the specified coalescing behavior. [UPD-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-UPD-002](../planning/USER_REQUIREMENTS.md#u-upd-002) | 04, 06 | U-UPD-001, U-PLT-004 | Schedule near a three-hour cadence with the visible window closed. Test permitted deferral and recovery under Android lifecycle and battery limits. UI describes the cadence as approximate. [UPD-01](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-UPD-003](../planning/USER_REQUIREMENTS.md#u-upd-003) | 06, 07 | U-CAT-017, U-UPD-004 | A fixture with new chapters across overlapping sources reports the canonical net-new count per eligible title. [UPD-02/03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-UPD-004](../planning/USER_REQUIREMENTS.md#u-upd-004) | 06 | U-LIB-002–U-LIB-007, U-UPD-003 | When new chapters arrive in all categories, only Reading and Completed can notify, with Completed receiving priority. [UPD-03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |
| [U-UPD-005](../planning/USER_REQUIREMENTS.md#u-upd-005) | 04, 06 | U-UPD-001–U-UPD-004, U-PER-009, U-PER-012 | Replay checks, process recovery and overlapping source responses. Verify deduplicated notifications and measure requests, processing and battery impact. [UPD-02/03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) |

## Statistics

[Product specification and scenarios](PRODUCT_SPEC.md#statistics)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-STA-001](../planning/USER_REQUIREMENTS.md#u-sta-001) | 06, 07 | U-CAT-005, U-MED-003, U-STA-002 | Statistics displays measured active time for individual canonical titles and each primary media category. [STA-01](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |
| [U-STA-002](../planning/USER_REQUIREMENTS.md#u-sta-002) | 06 | U-CAT-005, U-STA-001, U-INC-003 | Compare active and idle intervals to history and aggregates. Inactive time contributes zero and reopening the same session does not inflate totals. [STA-01–03](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |
| [U-STA-003](../planning/USER_REQUIREMENTS.md#u-sta-003) | 06 | U-STA-001, U-STA-002, U-SYN-005, U-SYN-016 | Reconcile retries and overlapping two-device sessions after offline use. Verify stable title, category and aggregate totals under the specified accounting policy. [STA-02/03](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |

## Incognito

[Product specification and scenarios](PRODUCT_SPEC.md#incognito)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-INC-001](../planning/USER_REQUIREMENTS.md#u-inc-001) | 04, 06, 07 | U-INC-003, U-INC-004 | Select isolated persistence, restart and confirm private records remain within that mode only. [INC-01](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |
| [U-INC-002](../planning/USER_REQUIREMENTS.md#u-inc-002) | 04, 06, 07 | U-INC-003, U-INC-004 | Select ephemeral mode, end the session and simulate process death. Application browsing and reading activity is absent after reopening. [INC-02](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |
| [U-INC-003](../planning/USER_REQUIREMENTS.md#u-inc-003) | 04, 05, 06 | U-INC-001, U-INC-002, U-SYN-017 | Check ordinary history, library, statistics, notifications, caches and outgoing sync after use of each private mode. No private activity leaks into those surfaces. [INC-01–03](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |
| [U-INC-004](../planning/USER_REQUIREMENTS.md#u-inc-004) | 04, 06 | U-INC-003, U-PLT-010 | Document storage, request and cleanup boundaries per mode. Exercise exit, restart and interruption with private state and caches. [INC-01–03](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) |

## Cloud Synchronization

[Product specification and scenarios](PRODUCT_SPEC.md#cloud-synchronization)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-SYN-001](../planning/USER_REQUIREMENTS.md#u-syn-001) | 04, 06 | U-PLT-011, U-SYN-002, U-SYN-020 | Opt into syncing via existing free Google Drive and OneDrive accounts. Core features work with sync disabled, and configured sync needs no separate backend or self-hosting. [CLD-01–02](contracts/CLOUD_STORAGE.md#acceptance-cases) |
| [U-SYN-002](../planning/USER_REQUIREMENTS.md#u-syn-002) | 04, 06 | U-SYN-001, U-SYN-016 | Run the same provider contract cases against Google Drive and OneDrive. An additional adapter can implement the contract without changing the shared merge policy. [CLD-01–02](contracts/CLOUD_STORAGE.md#acceptance-cases) |
| [U-SYN-003](../planning/USER_REQUIREMENTS.md#u-syn-003) | 06 | U-LIB-007, U-LIB-010, U-SYN-016 | Move category and favorite state across two devices independently, including concurrent edits and removal. [SYN-01/02](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-004](../planning/USER_REQUIREMENTS.md#u-syn-004) | 06 | U-CAT-017, U-RDR-002, U-SYN-016 | Restore portable reading locators and history for both media on another device, including an unavailable source. [SYN-01/02](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-005](../planning/USER_REQUIREMENTS.md#u-syn-005) | 06 | U-STA-003, U-SYN-016 | Replay duplicate statistics records and verify totals converge under the accepted accounting policy. [SYN-02](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-006](../planning/USER_REQUIREMENTS.md#u-syn-006) | 06 | U-NAV-007, U-SYN-016, U-SYN-017 | Restore supported settings and preferences with the defined conflict rules and exclude secrets or device-only values. [SYN-01/02](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-007](../planning/USER_REQUIREMENTS.md#u-syn-007) | 04, 06 | U-CAT-018, U-CAT-023, U-SYN-017 | Restore manifests, versions, supported settings and safe installation state. Verify confirmation and trust boundaries for missing or changed packages. [SYN-01/05](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-008](../planning/USER_REQUIREMENTS.md#u-syn-008) | 04, 06 | U-CAT-004, U-CAT-012, U-CAT-020 | Sync a preferred reading source choice and canonical mapping, including a corrected mapping and a temporarily unavailable source. [SYN-01/02](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-009](../planning/USER_REQUIREMENTS.md#u-syn-009) | 06 | U-SYN-016, U-SYN-017 | A data inventory accounts for other persistent fields, tagging sync scope, retention, owner and justified exclusions. [SYN-01](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-010](../planning/USER_REQUIREMENTS.md#u-syn-010) | 05, 06 | U-DLD-010, U-RDR-003, U-SYN-016, U-SYN-017 | Select eligible downloaded and imported files, encounter quota and conflict states, resume a delta and deduplicate it. Restore eligible files on a second device. [FIL-01–03](contracts/CLOUD_STORAGE.md#acceptance-cases) |
| [U-SYN-011](../planning/USER_REQUIREMENTS.md#u-syn-011) | 06 | U-SYN-002, U-SYN-012 | Verify app-specific storage using Google Drive appDataFolder and the supported private alternative where available. [CLD-01](contracts/CLOUD_STORAGE.md#acceptance-cases) |
| [U-SYN-012](../planning/USER_REQUIREMENTS.md#u-syn-012) | 06 | U-SYN-011, U-SYN-013 | Where the provider supports hiding its internal data, confirm ordinary file access cannot manipulate it. Verify the supported management and deletion paths. [CLD-01–02/FIL-03](contracts/CLOUD_STORAGE.md#acceptance-cases) |
| [U-SYN-013](../planning/USER_REQUIREMENTS.md#u-syn-013) | 06 | U-SYN-002, U-SYN-011, U-SYN-020 | For any provider lacking equivalent hidden storage, record visibility and access constraints and demonstrate the secure app-specific alternative. [CLD-02](contracts/CLOUD_STORAGE.md#acceptance-cases) |
| [U-SYN-014](../planning/USER_REQUIREMENTS.md#u-syn-014) | 04, 06 | U-SYN-001, U-SYN-016, U-PER-001 | Starting with pending local and remote changes triggers reconciliation after startup. Check offline, disconnected and expired-session handling. [SYN-03/05](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-015](../planning/USER_REQUIREMENTS.md#u-syn-015) | 04, 06 | U-PER-012, U-PER-013, U-SYN-018 | Measure cloud bytes, requests and storage for a small change, idle restart and repeated transfer. Verify compression and updates in both directions. [SYN-01/03](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-016](../planning/USER_REQUIREMENTS.md#u-syn-016) | 06 | U-SYN-015, U-SYN-019, U-CAT-005 | Use two offline devices to reconcile conflicts and deletion. Retry queued events, exercise old and unknown schema versions and detect and recover corrupted data. [SYN-02/04](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-019](../planning/USER_REQUIREMENTS.md#u-syn-019) | 06 | U-SYN-016, U-PLT-010 | Inject an interruption at each durable sync boundary and verify the old or fully committed new state, idempotent replay and recovery. [SYN-03–05](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-020](../planning/USER_REQUIREMENTS.md#u-syn-020) | 04, 06 | U-SYN-001, U-SYN-017, U-CAT-024 | Exercise consent, expired or revoked credentials, secure storage and data removal. Confirm account isolation across devices and provider scopes. [SYN-01/05](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-018](../planning/USER_REQUIREMENTS.md#u-syn-018) | 04, 06 | U-SYN-015, U-SYN-016 | Network inspection shows small edits and ordinary reconciliation send only needed records or chunks. Any exceptional snapshot transfer has a documented purpose. [SYN-03/04](contracts/SYNC_PROTOCOL.md#acceptance-cases) |
| [U-SYN-017](../planning/USER_REQUIREMENTS.md#u-syn-017) | 04, 06 | U-INC-003, U-OFF-007, U-SYN-010, U-SYN-020 | Inspect payloads and restored state for plaintext credentials, unnecessary caches, ephemeral activity and restricted provider content. All are excluded. [SYN-01/05](contracts/SYNC_PROTOCOL.md#acceptance-cases) |

## Backup Import and Migration

[Product specification and scenarios](PRODUCT_SPEC.md#backup-import-and-migration)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-MIG-001](../planning/USER_REQUIREMENTS.md#u-mig-001) | 02, 06 | U-MIG-002, U-MIG-003, U-MED-003 | Import supported backups from Mangayomi, Zangetsu, Kotatsu and Kotatsu-Redo and any additional readers approved from the evidence. [MIG-01/02](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-002](../planning/USER_REQUIREMENTS.md#u-mig-002) | 02, 06 | U-REF-008, U-MIG-001 | Inspect actual formats and versioned fixtures. Record evidence and selection rationale for additional widely used backup families. [MIG-01/02/05](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-003](../planning/USER_REQUIREMENTS.md#u-mig-003) | 06 | U-MIG-002, U-CAT-017 | Recover available metadata, progress and source identifiers from a fixture with some fields missing. [MIG-01/02/05](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-004](../planning/USER_REQUIREMENTS.md#u-mig-004) | 04, 06 | U-CAT-001, U-CAT-004, U-MIG-003 | Match against enabled sources. Preserve an ambiguous result and a result present only in a disabled source for resolution. [MIG-03](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-005](../planning/USER_REQUIREMENTS.md#u-mig-005) | 06, 07 | U-MIG-004, U-MIG-006 | Each matched canonical title gets an individual classification step with recoverable state. [MIG-03](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-006](../planning/USER_REQUIREMENTS.md#u-mig-006) | 06, 07 | U-COV-001, U-LIB-002–U-LIB-006, U-MIG-005 | Verify cover left, title right and labeled color-coded categories below the title. Exercise text scaling and offline cover fallback. [MIG-03](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-007](../planning/USER_REQUIREMENTS.md#u-mig-007) | 06, 07 | U-MIG-005, U-LIB-007 | Choose a category for each matched title and verify it is applied once to the canonical title. [MIG-03/04](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-008](../planning/USER_REQUIREMENTS.md#u-mig-008) | 06, 07 | U-MIG-004, U-MIG-007 | Unmatched titles appear in a separate list after matched-title classification. [MIG-03](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-009](../planning/USER_REQUIREMENTS.md#u-mig-009) | 06 | U-MIG-003, U-MIG-008, U-CAT-020 | Reopen an unresolved record with recoverable fields intact and resolve it when a compatible source becomes available. [MIG-03/04](contracts/BACKUP_IMPORT.md#acceptance-cases) |
| [U-MIG-010](../planning/USER_REQUIREMENTS.md#u-mig-010) | 06 | U-MIG-003–U-MIG-009, U-LIB-007 | Run duplicate, incorrect match, malformed, interrupted and partial imports. Keep existing library data consistent through retry. [MIG-01/04/05](contracts/BACKUP_IMPORT.md#acceptance-cases) |

## Visual Identity

[Product specification and scenarios](PRODUCT_SPEC.md#visual-identity)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-VIS-001](../planning/USER_REQUIREMENTS.md#u-vis-001) | 02, 07 | U-REF-001, U-REF-002, U-REF-007 | Compare actual Exquisive fonts, type roles and colors and inspected Zangetsu interaction patterns against documented design tokens and component behaviors. |
| [U-VIS-002](../planning/USER_REQUIREMENTS.md#u-vis-002) | 07, 08 | U-IDN-001–U-IDN-003, U-REF-007, U-VIS-001 | Deliver inspectable original logo and launcher/adaptive icons with required variants, licensed typography, color and semantic tokens, iconography and reusable styles. Check legibility, launcher masks and usage rules. |

## Signature Media Navigation Wheel

[Product specification and scenarios](PRODUCT_SPEC.md#signature-media-navigation-wheel)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-WHL-001](../planning/USER_REQUIREMENTS.md#u-whl-001) | 07 | U-ONB-001, U-WHL-002 | On a fresh install the first-launch flow asks left or right and applies the choice to edge placement. |
| [U-WHL-002](../planning/USER_REQUIREMENTS.md#u-whl-002) | 07 | U-WHL-001, U-NAV-005 | Both handedness choices place the vertically oriented wheel at the corresponding edge midpoint across supported layouts. |
| [U-WHL-003](../planning/USER_REQUIREMENTS.md#u-whl-003) | 07 | U-MED-003, U-NAV-001 | Either wheel selection opens Library for the chosen media category. |
| [U-WHL-004](../planning/USER_REQUIREMENTS.md#u-whl-004) | 07 | U-WHL-003, U-WHL-006 | Continuous rotation crosses multiple wraps in either direction with no unintended stop or selection jump. |
| [U-WHL-005](../planning/USER_REQUIREMENTS.md#u-whl-005) | 07 | U-WHL-006, U-WHL-013 | Run the specified low- and high-velocity gesture traces and inspect acceleration and deceleration against the approved weighted motion profile. |
| [U-WHL-006](../planning/USER_REQUIREMENTS.md#u-whl-006) | 07 | U-WHL-013, U-PER-005 | Compare drag, fling, friction and settle traces to documented physics, bounds and snap targets over different frame intervals. |
| [U-WHL-007](../planning/USER_REQUIREMENTS.md#u-whl-007) | 07 | U-WHL-013, U-NAV-007 | Feedback is synchronized with the defined selection events and follows sound and haptic settings, including muted or unavailable output. |
| [U-WHL-008](../planning/USER_REQUIREMENTS.md#u-whl-008) | 04, 07 | U-PER-005, U-WHL-006 | Measure input response and frame timing after fast, interrupted and repeated spins on a low-end profile. |
| [U-WHL-009](../planning/USER_REQUIREMENTS.md#u-whl-009) | 07 | U-WHL-006, U-WHL-013 | Interrupt during drag, fling, snap and retraction. Repeated activation produces one consistent final selection with no obsolete animations. |
| [U-WHL-010](../planning/USER_REQUIREMENTS.md#u-whl-010) | 07 | U-WHL-006, U-WHL-011, U-WHL-013 | Record the settled wheel visually receding into the application surface while maintaining the specified position. |
| [U-WHL-011](../planning/USER_REQUIREMENTS.md#u-whl-011) | 07 | U-WHL-010 | Frame and transform checks confirm no downward fall, slide or vertical translation during retraction. |
| [U-WHL-013](../planning/USER_REQUIREMENTS.md#u-whl-013) | 07 | U-WHL-006, U-WHL-007, U-NAV-007 | Verify thresholds, activation, reactivation, physical timings, opacity, scale and depth effects, feedback settings and the reduced-motion behavior. |
| [U-WHL-012](../planning/USER_REQUIREMENTS.md#u-whl-012) | 07 | U-WHL-010, U-WHL-013 | At rest the wheel is fully hidden and the selected media label stays visible and usable to reactivate it. |

## Library Navigation Wheel

[Product specification and scenarios](PRODUCT_SPEC.md#library-navigation-wheel)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-LWH-001](../planning/USER_REQUIREMENTS.md#u-lwh-001) | 07 | U-WHL-013, U-LIB-002–U-LIB-006 | Layout inspection confirms a horizontal wheel centered at the top of Library. |
| [U-LWH-002](../planning/USER_REQUIREMENTS.md#u-lwh-002) | 07 | U-LWH-001, U-LWH-004, U-PER-005 | Rotate through all five categories. Inspect the card rotation or coordinated rotational transition during motion and after interrupted selection. |
| [U-LWH-004](../planning/USER_REQUIREMENTS.md#u-lwh-004) | 07 | U-WHL-006, U-WHL-013, U-NAV-007 | Verify drag, snapping, interruptions and card transitions against the documented Library physics and its shared motion conventions. |
| [U-LWH-003](../planning/USER_REQUIREMENTS.md#u-lwh-003) | 07 | U-LIB-010 | Favorites stays independently reachable from each Library category and with wheel navigation disabled. |

## General Navigation

[Product specification and scenarios](PRODUCT_SPEC.md#general-navigation)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-NAV-001](../planning/USER_REQUIREMENTS.md#u-nav-001) | 07 | U-MED-003, U-WHL-003, U-NAV-006 | Switching media from Library or Discovery lands in the selected media's Library through wheel and conventional controls. |
| [U-NAV-002](../planning/USER_REQUIREMENTS.md#u-nav-002) | 07 | U-NAV-001, U-NAV-003 | A compact bottom control switches Library and Discovery and remains accessible in relevant layouts. |
| [U-NAV-003](../planning/USER_REQUIREMENTS.md#u-nav-003) | 02, 07 | U-REF-001, U-CAT-001, U-CAT-002 | Fixture cards use the enabled unified catalog and the agreed Discovery layout based on observed Home patterns. |
| [U-NAV-004](../planning/USER_REQUIREMENTS.md#u-nav-004) | 07 | U-NAV-005, U-STA-001, U-CAT-018, U-DLD-009, U-INC-001, U-INC-002 | Both handedness layouts expose near-top access to Statistics, Extensions, Settings, Downloads and incognito controls. |
| [U-NAV-005](../planning/USER_REQUIREMENTS.md#u-nav-005) | 07 | U-WHL-001, U-WHL-002, U-NAV-004 | Screen and reach review covers the hamburger relative to fixed wheel and thumb edge for left and right handedness. |
| [U-NAV-006](../planning/USER_REQUIREMENTS.md#u-nav-006) | 02, 07 | U-REF-001, U-NAV-001, U-NAV-007 | Disable both wheels. Conventional labeled controls retain every media and category destination and remain reachable after restart. |
| [U-NAV-007](../planning/USER_REQUIREMENTS.md#u-nav-007) | 04, 07 | U-VIS-002, U-PLT-009, U-WHL-013 | Settings expose relevant controls for accessibility, reduced motion and adaptive performance. Confirm effect and persistence across both navigation modes. |

## Cover Images

[Product specification and scenarios](PRODUCT_SPEC.md#cover-images)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-COV-001](../planning/USER_REQUIREMENTS.md#u-cov-001) | 04, 05, 07 | U-PER-006, U-COV-004 | At representative card sizes and densities, inspect transferred, stored and decoded thumbnails against target dimensions and byte budgets. |
| [U-COV-002](../planning/USER_REQUIREMENTS.md#u-cov-002) | 04, 05 | U-COV-001, U-COV-003, U-PER-011 | Trace requests, decoding and cache contents while browsing dense grids. Record any unavoidable original fetch and its disposition. |
| [U-COV-003](../planning/USER_REQUIREMENTS.md#u-cov-003) | 04, 05, 07 | U-CAT-007, U-COV-001, U-COV-004 | Details use suitable imagery and explicit enlargement loads the original. With a source lacking thumbnails, confirm a necessary original fetch yields a sized card decode. |
| [U-COV-004](../planning/USER_REQUIREMENTS.md#u-cov-004) | 04, 05, 07 | U-PLT-009, U-PER-011, U-COV-001 | Verify compression, cache hit and eviction behavior, placeholder states and offline operation with and without a cached cover. |

## Onboarding

[Product specification and scenarios](PRODUCT_SPEC.md#onboarding)

| User requirement and origin | Planning stages | Dependencies | Acceptance evidence |
| --- | --- | --- | --- |
| [U-ONB-001](../planning/USER_REQUIREMENTS.md#u-onb-001) | 07 | U-WHL-001, U-LWH-001, U-NAV-002, U-CAT-008, U-RDR-002, U-DLD-003 | A first-launch walk-through interactively covers handedness, both wheels, destination switching, sources, reading, downloading and essential controls. |
| [U-ONB-002](../planning/USER_REQUIREMENTS.md#u-onb-002) | 05, 07 | U-DLD-003, U-ONB-003 | Run the demo chapter download with bundled content and reach a readable result with network access blocked. |
| [U-ONB-003](../planning/USER_REQUIREMENTS.md#u-onb-003) | 07 | U-ONB-001, U-ONB-002, U-PLT-010 | In airplane mode, complete or skip first-launch onboarding, resume normal use and replay onboarding later. |

## Zangetsu inherited features

For each REF-F row, the linked inventory records origin and inspected evidence. The [reference parity flows](PRODUCT_SPEC.md#reference-parity-inherited-in-stage-02) locate product behavior. Parent IDs name the requirement dependencies. The delivery defaults apply until an evidence-backed override is recorded.

Planning evidence only. Implementation and runtime verification pending. [Source inventory](../planning/research/Zangetsu.md).

| Feature | Acceptance target | Parent |
| --- | --- | --- |
| REF-F-ZAN-001 | Featured banner with panel, edge and carousel variants, ordered poster rows, local Continue row, paginated See All and browse-sources empty state. Build rows near the viewport. | U-CAT-001, U-NAV-003 |
| REF-F-ZAN-002 | Keep item identity when library tiles move following a layout change. Animate displacement between grid slots. | U-VIS-001 |
| REF-F-ZAN-003 | Details offer related works, overview, genre and tag chips. Open a filtered search where the catalog supports it and explain an unsupported filter. | U-CAT-001, U-CAT-021, U-VIS-001 |
| REF-F-ZAN-004 | Select next N eligible chapters from resume, skipping duplicate URLs and queued/downloaded entries without consuming N. Inclusive row ranges distinguish releases sharing a number. Prefer exact resume ID/URL before numeric fallback within a filtered group. | U-DLD-004, U-DLD-008 |
| REF-F-ZAN-005 | Paged comics, landscape spreads and continuous strips with a seek anchor. Double-tap zoom, long-press page actions, movable auto-scroll control, adjustable speed and touch pause/resume. | U-RDR-001, U-RDR-004 |
| REF-F-ZAN-006 | Live fit, direction, background and color filters, custom blend and system-brightness reset. Reader chrome transitions around 200 ms and labels Back and Settings controls with tooltips. | U-NAV-007, U-VIS-001 |
| REF-F-ZAN-007 | Novel font, size, line height, word/letter/paragraph spacing, margins, alignment and automatic or explicit bidi direction. Paginated or scrolling text, optional paper turn, pull to change chapter, keep screen awake and read aloud. | U-RDR-002 |
| REF-F-ZAN-008 | Recognize JSON object with app=zangetsu, version=1, createdAt and optional named bundles (library, sources, settings, notifications). Recover myList/history, profile variants, keyed readHistory/readPositions and listStatus. Detect newer versions and malformed roots before migration. | U-MIG-001, U-MIG-010 |
| REF-F-ZAN-009 | Preserve scroll position across conventional tabs and expose labeled dock actions and an accessible equivalent for long press. DEC-041 excludes live profile switching and retains explicit import selection under REF-F-ZAN-008. | U-NAV-006, U-NAV-007 |
| REF-F-ZAN-010 | Keep the cover/scrim, clear Read or Resume, source-aware actions and Overview/Chapters hierarchy on phone and tablet. Retain visible metadata and other authorized reading options through a single-source failure. Expose loading, empty and retry states and preserve focus and position across refresh. Verify both media and large text. | U-CAT-007, U-CAT-021, U-CAT-022, U-COV-003 |
| REF-F-ZAN-011 | Reverse, filter by release group or bookmark, jump to a chapter and access a specific release's actions through both long press and a labeled path. Check equal numbering across groups, selection after refresh and the chapter-date prohibition. | U-CAT-017, U-RDR-002, U-RDR-005, U-DLD-003 |
| REF-F-ZAN-012 | Filter and sort local library titles with stable counts and remembered sort. Search Settings to reach a specific control and return predictably with Back. Verify localized labels, large text and keyboard or TalkBack use. | U-LIB-002–010, U-NAV-007 |
| REF-F-ZAN-013 | Put visible chapter demand ahead of prefetch. Verify capped reader cache, interruptible decoding, stale prefetch disposal and long text layout after rapid seeking, rotation and exiting before initialization completes. | U-RDR-004, U-PLT-009, U-PER-002, U-PER-006, U-PER-008 |
| REF-F-ZAN-014 | Offer allowed title sharing and the attributable source site link. Enable novel EPUB export or comic page save/share only for eligible content. Exercise permission denial, offline eligible content, cancellation, no duplicate transfer and credential-free shares. | U-RDR-002, U-REF-006, U-REF-007, U-OFF-005–007 |

## Exquisive inherited features

Planning evidence only. Implementation and runtime verification pending. [Source inventory](../planning/research/Exquisive.md).

| Feature | Acceptance target | Parent |
| --- | --- | --- |
| REF-F-EXQ-001 | Display uses Inter Tight with Geist and sans-serif fallbacks. Hero foreground 700, tracking −.03em and line-height 1. Background lettering 900 at .85 leading. Body role 400 at 1.75 leading, eyebrow 500 uppercase with .22em spacing. | U-VIS-001 |
| REF-F-EXQ-002 | Dark background/foreground/accent #0a0a0c/#fdfdfd/#c41e3a; light #f9f8f5/#12121a/#b91c3a. Dark seams #fdfdfd1f, light #12121a17. Thin 1px grid, fluid gutters, fixed pill navigation with 16px backdrop blur, uppercase links and 200ms opacity feedback. | U-VIS-001, U-NAV-007 |
| REF-F-EXQ-003 | Use verified display, body and supporting hierarchy, original pill/bordered component styling and adaptive spacing. Check actual theme contrast, focus, font coverage and a flat opaque control surface under reduced effects. Record official font version and OFL notices. | U-VIS-001–002, U-NAV-007, U-PLT-009 |

## Kotatsu inherited features

Planning evidence only. Implementation and runtime verification pending. [Source inventory](../planning/research/Kotatsu.md).

| Feature | Acceptance target | Parent |
| --- | --- | --- |
| REF-F-KOT-001 | Configure reader mode detection, zoom controls, webtoon zoom out and gaps, tap actions, volume-key navigation and inversion, pull gesture, crop, preload count, page numbers and chapter-change message. | U-RDR-001, U-NAV-007 |
| REF-F-KOT-002 | Toggle a bookmark at the current position, jump to a selected chapter or specific page, advance or back up by chapter. Keep toolbar bookmark state synchronized with the current position. | U-RDR-001, U-RDR-002 |
| REF-F-KOT-003 | Import and cold-open an ordinary CBZ offline with natural page ordering and stable position. Exercise missing permission, corrupt input and renamed content. App protection, saved history, filtered recommendations and the chapter feed have source entry points, with behavior subject to Mantra's privacy and update policies. | U-RDR-003, U-UPD-003, U-NAV-007 |
| REF-F-KOT-004 | Detect .bk.zip and process ZIP sections independently: index, history, categories, favourites, settings, reader grid settings, bookmarks, enabled sources, scrobbling, statistics and saved filters. Writer streams serialized arrays plus separate settings strings; restore accepts a section selection. | U-MIG-002, U-MIG-003 |
| REF-F-KOT-005 | Exercise remappable tap and long-tap, keyboard/D-pad and volume keys, optional direction inversion, fullscreen and page information, screen-on and orientation controls, and user interruption of adjustable auto-scroll. Provide equivalent labeled actions. | U-RDR-001–002, U-NAV-007 |
| REF-F-KOT-006 | Remember per-title reader mode and offer optional bounded mode detection from image metadata with a default fallback. Verify bounded adjacent descriptor and decoded work, retry, and exact bookmark/page recovery after rapid jumps. | U-RDR-002, U-RDR-004, U-PER-006, U-PER-008 |

## Kotatsu-Redo inherited features

For RED-001–005 the worker, retry numbers, concurrency, layout and live command details below describe Redo. Mantra preserves the outcomes through [DOWNLOADS](contracts/DOWNLOADS.md), durable intent and the Android scheduler. Apply [A03 checks](../planning/audits/STAGE_09_A03.md) alongside the delivery cases.


Planning evidence only. Implementation and runtime verification pending. [Source inventory](../planning/research/Kotatsu-Redo.md).

| Feature | Acceptance target | Parent |
| --- | --- | --- |
| REF-F-RED-001 | Persist title first, then enqueue tagged one-time WorkManager jobs with title, optional chapter IDs (absent means whole title), destination, format, initial pause and silent flag. Observe by tag/UUID, retain results ≥30 days. Metered preference selects connected or unmetered constraint; expedited work can fall back to regular work. | U-DLD-005, U-DLD-006 |
| REF-F-RED-002 | Foreground worker resolves title, starts indeterminate, reports chapter/page progress, ETA and stalled state, then finalizes or exposes failure. Pause/resume/skip/skip-all target a live worker; cancel one or all, clear completed history. Render these distinctions in Downloads. | U-DLD-006, U-DLD-009 |
| REF-F-RED-003 | Serialize title writes with a title lock. Iterate chapters, limit simultaneous page operations to four per active chapter, reuse URL cache, download to temporary files and write by page index. Release temporary resources on exit. | U-DLD-008 |
| REF-F-RED-004 | Retry I/O locally with two retry opportunities and a 2s default delay. Rate-limit errors supply their delay; out-of-range delays or exhausted attempts enter a user decision path unless skipping all. Scheduled linear 10s backoff is distinct from in-worker retry. | U-DLD-006 |
| REF-F-RED-005 | Read completed chapter IDs from local metadata, select by requested IDs per branch, reject missing IDs. Store cover and branch/chapter/page-addressed files with index.json in a folder or CBZ. Folder can flush a chapter and notify local library; ZIP merges existing entries and writes index on finish. | U-DLD-007, U-DLD-008, U-DLD-010 |
| REF-F-RED-006 | Display count and signed deficit from the highest compatible source using distinct chapter IDs and a clear availability state. Redo's separate biggest-branch, reference-relative count is the evidence baseline. Exercise alternate branches, ties, missing inventory and separation of source reliability. | U-CAT-009, U-CAT-010, U-CAT-011, U-CAT-022, U-REF-003 |
| REF-F-RED-007 | Recognize backup sections by basename, accepting nested paths and optional .json. Redo adds identity, hidden_images and dismissed sections to the common Kotatsu layout. Exclude community secrets from ordinary migration and synchronization. | U-MIG-002, U-SYN-017 |
| REF-F-RED-008 | Reader and library documentation includes e-ink mode, recent-title and shelf widgets, opt-in auto-download, chapter feed, pinned sources, mirror switching and filtered recommendations. | U-REF-006, U-NAV-007 |
| REF-F-RED-009 | After overlapping enqueues, stop/kill/restart, missing pages and failed replacement, preserve prior readable bytes and stable retry/cancel state. Reuse verified units and exclude skipped units from offline counts. Exercise volume loss, no space and metering with both media. | U-DLD-002, U-DLD-006–008, U-DLD-010–012 |
| REF-F-RED-010 | Resolve committed content via an incremental local index and bounded repair. Verify restart and airplane mode on Comics and Novels, stale paths, external removal and storage rebuild off the write transaction. | U-DLD-007, U-DLD-010, U-PER-007, U-PER-011 |
| REF-F-RED-011 | Exercise local recommendation dismissal/Undo, reversible comic page masking, optional e-ink feedback, and privacy-safe recently read/category widgets. Gate image animations by device capabilities and preferences. | U-REF-006, U-RDR-002, U-INC-003, U-NAV-007 |
| REF-F-RED-012 | Choose a chapter, a range, next unread or first N, a branch or the whole title. Check selected stable chapter IDs across refresh, ignore duplicates and carry device-supported destination and metering options to the durable queue. | U-DLD-003–006, U-DLD-008 |
| REF-F-RED-013 | Verify update origin, version, file integrity and compatible interface before activation. Simulate corrupted, incompatible and interrupted revisions. Preserve the prior authorized source, keep unrelated credentials inaccessible and surface recovery in Extensions. | U-CAT-018–019, U-CAT-023–024 |

## Mangayomi inherited features

Planning evidence only. Implementation and runtime verification pending. [Source inventory](../planning/research/Mangayomi.md).

| Feature | Acceptance target | Parent |
| --- | --- | --- |
| REF-F-MAY-001 | Normalize repository entries into typed source records with ID, language, base/API URL and version metadata. Loader supports protobuf and legacy JSON indexes, including Aidoku and Mihon shapes. Model distinguishes Dart, JavaScript, Mihon, LNReader and Aidoku. Keep format detection separate from runtime execution. | U-CAT-018, U-CAT-019, U-SYN-007 |
| REF-F-MAY-002 | Expose extension-specific settings and confirm uninstallation. Preserve installed and available version distinctions; catalog metadata alone cannot establish binary or source execution compatibility. | U-CAT-018, U-SYN-007, U-REF-005 |
| REF-F-MAY-003 | Recognize native .backup as ZIP containing UTF-8 JSON named *.backup.db. Optional password protection. Selective keys include manga, categories, chapters/download records, history, updates, settings, extensions and extensions_preferences. Treat records of downloads separately from files. | U-MIG-001, U-MIG-003 |
| REF-F-MAY-004 | Preview foreign imports for conflicting categories, unmatched sources and new/updated works or chapters before writing. Foreign .tachibk/.proto.gz uses gzip + protobuf models; Kotatsu uses ZIP members. Handle unknown dialects and renamed inputs explicitly. | U-MIG-002, U-MIG-010 |
| REF-F-MAY-005 | Release notes document navigating a zoomed image row by row, slicing tall webtoon images, skipping read/filtered/duplicate chapters, download-ahead and reduced motion. Native reading supports comics and novels. | U-RDR-001, U-RDR-004, U-NAV-007 |
| REF-F-MAY-006 | For each claimed dialect and API, demonstrate paged list/search, title and chapter list, actual ordered comic pages or sanitized novel text and scoped preferences. Verify unsupported methods, offline usability and denied credentials separately. | U-CAT-019, U-CAT-023–024, U-MED-003 |
| REF-F-MAY-007 | Show the installed and offered origin and version independently. Require a user-confirmed trust decision for origin changes. Recover from failed install/update and preserve title/progress mappings when disabling, removing or reinstalling. | U-CAT-018, U-CAT-023–024, U-SYN-007 |
| REF-F-MAY-008 | Step through a zoomed comic without losing row position, filter eligible next chapters, honor reduced motion and surface an actual gap inline on both media. Exercise Chapter 21, intended numbering gaps, filtered chapters, volume resets and capped download-ahead. | U-CAT-014–017, U-CAT-022, U-RDR-002–004, U-PER-006, U-PER-008 |
| REF-F-MAY-009 | Cold-open a completed comic or novel with the extension absent and network off. Recover ordered comic pages, EPUB spine or stored text and the intended progress locator. Distinguish corrupt or incomplete files from a readable rendition. | U-RDR-002–004, U-DLD-010–011 |

## Additional inherited backup formats

Planning evidence only. Stage 06 owns fixture-backed availability and release-version boundaries. [Format and version inventory](../planning/research/BACKUP_MIGRATION.md).

| Feature | Acceptance target | Parent |
| --- | --- | --- |
| REF-F-MIG-001 | Recognize the common Mihon/Tachiyomi gzip/Protobuf family on a pinned producer fixture. Stage source, exact 64-bit identity, categories, favorite, selected progress/history and bookmarks. Resolve missing source, unsupported variants and repeated import without enabling extensions. | U-MIG-001–004, U-MIG-009–010 |
| REF-F-MIG-002 | Recognize versioned LNReader ZIP and classify legacy data with its actual available fields. Stage library, category, bookmark and prose progress, verify optional files separately, and preserve unresolved plugin and path identity. Prevent code activation from nested plugin archives. | U-MIG-001–004, U-MIG-009–010, U-SYN-007 |

## Stage 04 architecture coverage

The rows below link the existing requirement and inherited IDs to selected Stage 04 contracts and checks. Planning coverage, implementation and runtime evidence are tracked independently. [Stage 04 audit](../planning/audits/STAGE_04_ARCHITECTURE.md)

| Stable requirement trace | Stage 04 contract and check | Remaining acceptance |
| --- | --- | --- |
| U-PLT-001–005, U-PLT-010–015, U-IDN-003, U-MED-001–003 | [Android build and edges](../platforms/android/ARCHITECTURE.md) and [portable contracts](ARCHITECTURE.md). AND-DEC-001–005 cover pins, API 23, three signed ARM distributions, scoped Keystore, native state/storage and future interoperation. | Complete resolved release build, manifest and both ARM installs/upgrades. Qualify non-GMS platform and per-service feasibility. |
| U-PLT-006–009, U-PLT-015, U-PER-001–014, U-COV-001–004, U-RDR-004, REF-F-KOT-001–002/005–006, REF-F-MAY-005/008–009 | [PERF-01–10](PERFORMANCE.md#reference-workloads) bind all 14 metrics to fixture, mandatory/aspirational values and adaptive policy. [Android profiles and regression protocol](../platforms/android/PERFORMANCE.md) cover platform instruments. | Physical RAM, response, CPU/GPU, storage, CPU/energy, thermal, frame and compatibility runs. Stages 05–07 bind reader, sync and visual paths. |
| U-CAT-001–005, U-CAT-020–022, U-SYN-008, U-MIG-004, REF-F-ZAN-002–004/011, REF-F-KOT-004, OFF-S-005–006/009 | [ID-MEDIA-01/02](contracts/MEDIA_IDENTITY.md) and DEC-014 give deterministic identity, aliases, partial responses, edition exclusions, false-merge correction and the Dungeon Reset case. | Real rights-approved catalog and translated, regional, mixed-media and correction round trips. |
| U-CAT-006–017, U-CAT-021–022, U-RDR-002/005, REF-F-RED-006, REF-F-MAY-008 | [ID-MEDIA-03](contracts/MEDIA_IDENTITY.md#reading-source-selection-and-chapter-ordering) and DEC-015 cover Extensions settings, fallback, census, star, relative deficits, chapters 21–23 and temporary substitutions. | Stage 05 reader and chapter fixtures, Stage 06 synced preference, Stage 07 details/control design. |
| U-CAT-018–019, U-CAT-023–024, U-SYN-007/017/020, REF-F-MAY-001–002/006–007, REF-F-RED-013, LIM-001 | [SRC-01/02/04](contracts/SOURCES.md#declarative-extensions) and DEC-016 specify signed install/restore, typed brokers, evaluator bounds and scope. | Current licensed foreign formats, APK provenance where available, runtime/OS security and both media. |
| U-OFF-001–009, OFF-S-001–009, OFF-P-001–051 | [SRC-03](contracts/SOURCES.md#official-directory-and-integration-reconciliation) carries individual Stage 03 evidence, market/account scopes, rights and external alternatives into the architecture. [Directory schema](../platforms/android/STORAGE.md#directory-index) supports the 500-provider data-only check. | Keep 50 release directory gates separate from assessed and authorized integration counts. Rights, signed snapshots and eligible routes/reader/checkout/offline fixtures remain open. |
| U-DLD-001–012, U-LIB-001–010, U-UPD-001–005, U-STA-001–003, U-INC-001–004, REF-F-RED-001–005/009–012 | [DATA-01/02](contracts/DATA_AND_SYNC.md#durable-facts-projections-and-jobs) and [STORE-01–03](../platforms/android/STORAGE.md#file-and-job-journal) specify single writer, journal, locators, no external tracker, notification privacy and incognito. | Stage 05 offline publication and process/volume cuts. Stage 06 verifies time accounting, concurrency, reopens, cadence and notification dedup. |
| U-SYN-001–020, U-MIG-001–010, REF-F-ZAN-008, REF-F-KOT-004, REF-F-RED-007, REF-F-MAY-003–004, REF-F-MIG-001–002 | [DATA-03/04](contracts/DATA_AND_SYNC.md#portable-wire-cloud-and-optional-files) and DEC-018 specify encrypted incremental events and opt-in files, provider app spaces, migration and corrective resolution. | Stage 06 verifies registered Google/Microsoft clients, key recovery, multiwriter lifecycle, real legacy/encrypted fixtures and low-end budgets. |
| U-WHL-001–013, U-LWH-001–004, U-NAV-001–007, U-ONB-001–003 and applicable REF-F-ZAN/EXQ/RED rows | [Portable behavior](ARCHITECTURE.md#portability-and-product-behaviors) and [PERF-01/04/05](PERFORMANCE.md) preserve shared commands, stable anchors, adaptive visual motion, covers, focus and offline launch. | Stage 07 owns dimensions, physics, licensed production assets, a complete accessible tutorial and physical UI runs. |

## Stage 05 reader, local content and download coverage

These cases trace the Stage 05 design and review to existing requirement IDs. Format, app parity, provider rights and Android device performance retain their actual evidence status. [Audit and ownership](../planning/audits/STAGE_05_READERS_AND_OFFLINE.md)

| Requirements | Explicit Stage 05 contract and acceptance |
| --- | --- |
| U-RDR-001–002, U-RDR-004–006, U-MED-001–003, U-NAV-007 | RDR-01 tests comics modes, scaling and small controls. RDR-02 tests typography, pagination, bidi and accessible/TTS text. RDR-03 tests navigation, chapter dates, bookmark/jump and input parity. RDR-04 tests durable progress, failures and pressure on both media. RDR-05 verifies permitted page/EPUB export and sharing. [Reader cases](contracts/READERS.md#acceptance-cases) |
| U-RDR-003, U-RDR-004, U-PLT-001–005/010/012–015 | LOC-01–08 exercise CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3. LOC-09–12 cover index, input errors, optional files and lawful/permission-dependent route. Qualify API 23, ARM32/ARM64, 16 KiB, large and offline variants. [Format fixtures](contracts/LOCAL_CONTENT.md#format-profiles-and-fixtures) · [Android binding](../platforms/android/MEDIA_STORAGE.md) |
| U-CAT-006–017/020–022, U-RDR-005, U-SYN-008 | CNT-01–04 cover first Read, count and ordering, source and metadata preference independence, chapters 21–23, exact and approximate anchor mapping, changes/failure and temporary origin. Test Comic and Novel using ID-MEDIA-03. [Boundary cases](contracts/READERS.md#source-continuity-at-chapter-boundaries) |
| U-DLD-001–005, U-DLD-008–009, U-DLD-011 | DLD-01/02 cover actual Redo inheritance, chapter and title selection, stable dedup, visible queue and actions, scoped destination/metering/recovery behavior in both media. [Selection and cases](contracts/DOWNLOADS.md#acceptance-cases) |
| U-DLD-006–012, U-PER-007/009/011/014, U-PLT-010 | DLD-02–06, STORE-01–03, PERF-07A/10A verify constrained work, Range/Retry-After, checkpoints, two-store publication, history/storage management, process/reboot and offline index. [Android journal](../platforms/android/MEDIA_STORAGE.md#filesystem-checkpoints-and-publication) · [Bench workloads](PERFORMANCE.md#stage-05-reader-and-download-workloads) |
| U-PER-001–012/014, U-PLT-006–009/015, U-COV-001–004, U-VIS-001 | Apply PERF-05–07/10 and 06A/07A/10A to cold, warm, reader-plus-download and pressure cases. Tie UI capacity to pixel/text budgets, accessible input, 1 GB devices and the established covers contract. Stage 07 verifies licensed design tokens, control geometry and interactions. [Physical protocol](../platforms/android/PERFORMANCE.md#stage-05-reader-and-transfer-replay) |
| U-OFF-005–008, OFF-S-003/006–007, U-CAT-018–019/023–024 | LOC-12, CNT-04 and DLD-05/06 cover explicitly granted or denied read/download routes, separate external/app/offline status, revoked generation, expired loan and approved extension data only. [Limits and trust](contracts/LOCAL_CONTENT.md#limits-and-content-trust) |
| U-LIB-001/008, U-STA-001–003, U-UPD-001–005, U-INC-001–004, U-SYN-004–010/015–020, U-MIG-003/009–010 | Preserve attributed committed locators and events, common queue request input for approved opt-in updates, and optional files with consent and manifest version. Stage 06 owns active time/clock, stats dedup, migration, cloud file selection, encryption/merge and clients. [Reader handoff](contracts/READERS.md#progress-bookmarks-and-positions) · [File handoff](contracts/LOCAL_CONTENT.md#portable-content-manifest-v1) |

| Inherited feature IDs | Specific Stage 05 evidence target and related scope |
| --- | --- |
| REF-F-ZAN-004 | U-DLD-004/008 · DLD-01 proves range, next-N, resume IDs and stable duplicate/eligible counts. |
| REF-F-ZAN-005–006 | U-RDR-001–002/004, U-NAV-007 · RDR-01/03 prove spreads, continuous anchor/seek, page actions, zoom, crop/fit/direction, filters, movable auto-scroll/interrupt, brightness reset, timing and labeled chrome. |
| REF-F-ZAN-007 | U-RDR-002/006 · RDR-02/03 prove typography and optional page turn, TTS, pull, keep-awake and access. |
| REF-F-ZAN-009–012 | U-CAT-007/017/021–022, U-RDR-002/005, U-DLD-003, U-NAV-006–007 · CNT-01 and RDR-03 preserve stable entry focus and partial metadata, filters/chapters/actions and settings route bindings. Stage 07 owns site-independent layout, library/conventional controls and settings search UI. |
| REF-F-ZAN-013–014 | U-RDR-002/004, U-PLT-009, U-PER-002/006/008, U-REF-007, U-OFF-005–007 · RDR-04/05 and PERF-06A prove visible promotion and canceled lookahead, locally allowed exports/page sharing and no authority leakage. |
| REF-F-KOT-001–003/005–006 | U-RDR-001–004, U-NAV-007 · RDR-01/03/04 and LOC-01/09 prove remapped reader inputs, modes/preload, bookmark/jump, ejection, rename and basic local order. Chapter feed and history/app privacy contexts retain their Stage 06/07 ownership. |
| REF-F-RED-001–005 | U-DLD-005–010 · DLD-01–04/06 cover durable schedule payload, bounded work, cancellation/skip/error actions, retry delays, file ordering, independent chapter availability and safe replacement. |
| REF-F-RED-006/008 | U-CAT-009–011/022, U-REF-003/006, U-NAV-007 · CNT-01/02 covers ranks and eligible origin or mirror alternatives. RDR-03 covers optional e-ink. Stage 06 consumes opt-in automatic enqueue. Recent/shelf surfaces and feed presentation are Stage 07 with Stage 04 scope. |
| REF-F-RED-009–012 | U-DLD-002–012, U-RDR-002, U-INC-003 · DLD-01–06 and LOC-09/11 cover stable selections, damage, replacement, indexed repair, same-source restart and missing source. RDR-01/03 covers masking/Undo and e-ink motion. Widgets and recommendation dismissal route to Stage 07. |
| REF-F-MAY-005–006/008–009 | U-RDR-001–004, U-CAT-014–019/022–024, U-DLD-010–011 · RDR-01/04, CNT-02/04, LOC-11 and DLD-05 cover zoom step, tall slicing, filtered successors, offline-ahead, both authorized payload shapes and cold open without extension. LIB/module execution compatibility retains LIM-001. |
| REF-F-EXQ-001–003 | U-VIS-001–002, U-NAV-007 · RDR-02/03 expose typography/style roles, contrast and focus checks for Stage 07's license-cleared styling. |

## Stage 06 tracking, sync and migration coverage

Planning contracts are complete for the 52 linked U rows above. Android implementation is unassigned. Verification comprises documented Android/SDK capabilities, pinned foreign format evidence, host design and schema checks and the separate review. Device performance, identity fixture interoperability, release provider authorization and release-produced migration round trips require their own evidence. [Stage 06 audit](../planning/audits/STAGE_06_TRACKING_SYNC_MIGRATION.md)

| Scope | Contract, retained evidence and open qualification |
| --- | --- |
| U-LIB-001–010, U-UPD-001–005 · DEC-025/026, AND-DEC-010 | [TRK-01–03 and UPD-01–03](contracts/TRACKING_AND_UPDATES.md#acceptance-cases) establish five categories, independent Favorites, first-Read persistence, chapter coverage and prioritized local alerts. Android scheduling/force-stop, permissions and PERF-09A stay open under OPEN-007. |
| U-STA-001–003, U-INC-001–004 · DEC-027, AND-DEC-011 | [STA-01–03 and INC-01–03](contracts/STATISTICS_AND_INCOGNITO.md#acceptance-cases) cover scoped time, overlaps and privacy. Physical clocks, scope guards, OEM backup/transfer and user-facing accuracy qualify release. |
| U-SYN-001–009/014–020 · DEC-028/029, AND-DEC-012 | [SYN-01–05](contracts/SYNC_PROTOCOL.md#acceptance-cases) and [CLD-01–02](contracts/CLOUD_STORAGE.md#acceptance-cases) cover transport, local/auth scopes, portable types and provider limitations. OPEN-008 tracks signed free accounts, least-privilege operations, golden independent implementations and safe compaction. |
| U-SYN-010–013/015/017–020 · DEC-029/030 | [Provider storage and FIL-01–03](contracts/CLOUD_STORAGE.md) cover hidden/visible management and selected content. Evidence requires rights-cleared exact revisions, quota, restore, scoped deletion and duplicate/corrupt bytes. |
| U-MIG-001–010 · DEC-031, AND-DEC-012 | [MIG-01–05](contracts/BACKUP_IMPORT.md#acceptance-cases) cover named formats, evidence and matching, per-title decisions and unmatched, restart and compensation. LIM-004 retains producer/version/password and device proof. |
| REF-F-ZAN-008, REF-F-KOT-004, REF-F-RED-007, REF-F-MAY-003–004, REF-F-MIG-001–002 | [Migration adapter registry](contracts/BACKUP_IMPORT.md#adapter-interface-and-format-registry) and [fixture evidence gates](../planning/research/BACKUP_MIGRATION.md#stage-06-qualification-and-open-fixtures) preserve inherited backup recognition and staging behavior. |
| U-CAT-005/012–017/018–024, U-DLD-001/006–012, U-RDR-001–005, U-PLT-005/010–011/013, U-PER-007/009–014 | [DATA-01–04](contracts/DATA_AND_SYNC.md), [v3 storage](../platforms/android/STORAGE.md#stage-06-tracking-and-sync-schema) and [PERF-09A–D/10B](PERFORMANCE.md#stage-06-tracking-and-sync-workloads) share identity, versioned locators, consent, lease fencing, file publication and fallback. Original Stage 04/05 runtime and provider grants retain their gates. |

## Stage 07 Android UI coverage

Direct design evidence. The inherited IDs below retain their existing user-parent mappings, source revisions and earlier contract acceptance. A UI binding adds observable presentation and cases. Android build, runtime and phase status remain governed by [Delivery and verification](#delivery-and-verification). [Audit](../planning/audits/STAGE_07_UI_AND_DESIGN.md)

| Canonical scope | Implementation specification | UI acceptance |
| --- | --- | --- |
| U-IDN-001–003, U-REF-007, U-VIS-001–002 | [Original mark and provenance](BRANDING.md#original-mark-and-lockups) · [Colors and styles](DESIGN_SYSTEM.md#color-tokens) | [UI-01](../platforms/android/UI_ACCEPTANCE.md#ui-01), [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02) |
| U-IDN-004, U-MED-001–003 | [Both media end to end](../platforms/android/UI_NAVIGATION.md#destinations-and-entry-points) · [Shared reader route](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |
| U-REF-001–006, U-REF-008 | [Pinned research](../planning/research/REFERENCE_HANDOFF.md#coverage-and-evidence) · [Surface acceptance](../platforms/android/UI_ACCEPTANCE.md) | [UI-01](../platforms/android/UI_ACCEPTANCE.md#ui-01), [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |
| U-PLT-001–005, U-PLT-012–015 | [Platform and portable semantics](ARCHITECTURE.md#portability-and-product-behaviors) · [Adaptive native view binding](../platforms/android/UI_ACCEPTANCE.md#motion-and-weak-device-policy) | [UI-01](../platforms/android/UI_ACCEPTANCE.md#ui-01), [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14) |
| U-PLT-006–009, U-PER-001–014 | [Existing measured limits](PERFORMANCE.md#mandatory-release-budgets) · [UI tier behavior](../platforms/android/UI_ACCEPTANCE.md#motion-and-weak-device-policy) | [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-13](../platforms/android/UI_ACCEPTANCE.md#ui-13), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-24](../platforms/android/UI_ACCEPTANCE.md#ui-24) |
| U-PLT-010–011 | [Scope isolation](../platforms/android/UI_ACCOUNT_SCREENS.md#incognito) · [Optional account flows](../platforms/android/UI_ACCOUNT_SCREENS.md#cloud-sync-and-pairing) | [UI-15](../platforms/android/UI_ACCEPTANCE.md#ui-15), [UI-23](../platforms/android/UI_ACCEPTANCE.md#ui-23), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |
| U-CAT-001–005, U-CAT-020 | [Catalog, search and correction](../platforms/android/UI_SCREENS.md#discovery-and-cross-source-search) | [UI-08](../platforms/android/UI_ACCEPTANCE.md#ui-08), [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09) |
| U-CAT-006–007, U-CAT-013, U-CAT-021 | [Metadata selector and Details](../platforms/android/UI_SCREENS.md#details-chapter-list-and-source-choice) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12), [UI-13](../platforms/android/UI_ACCEPTANCE.md#ui-13) |
| U-CAT-008–012 | [Rank, star, deficits and preference](../platforms/android/UI_SCREENS.md#details-chapter-list-and-source-choice) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16) |
| U-CAT-014–017, U-CAT-022 | [Continuous typed chapter boundary and equivalent media](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |
| U-CAT-018–019, U-CAT-023–024 | [Consent and compatible sources](../platforms/android/UI_SCREENS.md#extensions-and-metadata-settings) | [UI-11](../platforms/android/UI_ACCEPTANCE.md#ui-11), [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12) |
| U-OFF-001–009, OFF-S-001–009 | [Directory, account, operation and qualified routes](../platforms/android/UI_SCREENS.md#official-sources-and-provider-details) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-11](../platforms/android/UI_ACCEPTANCE.md#ui-11), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| U-RDR-001–002, U-RDR-004–006 | [Comics](../platforms/android/UI_READING_SCREENS.md#comics-viewport) · [Novels](../platforms/android/UI_READING_SCREENS.md#novels-viewport) · [Settings and dates exclusion in chapter surfaces](../platforms/android/UI_READING_SCREENS.md#reader-settings) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17), [UI-18](../platforms/android/UI_ACCEPTANCE.md#ui-18) |
| U-RDR-003 | [Local formats and recovery](../platforms/android/UI_READING_SCREENS.md#local-files-and-format-recovery) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-20](../platforms/android/UI_ACCEPTANCE.md#ui-20) |
| U-DLD-001–012 | [Stable selections, queue, storage and offline Ready](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-20](../platforms/android/UI_ACCEPTANCE.md#ui-20), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |
| U-LIB-001–010 | [Library categories and Favorites](../platforms/android/UI_SCREENS.md#library-and-favorites) · [First visible reading prompt](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-08](../platforms/android/UI_ACCEPTANCE.md#ui-08), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |
| U-UPD-001–005 | [Updates, cadence, permissions and opt-in files](../platforms/android/UI_ACCOUNT_SCREENS.md#updates-and-notifications) | [UI-21](../platforms/android/UI_ACCEPTANCE.md#ui-21) |
| U-STA-001–003 | [Time, history and correction](../platforms/android/UI_ACCOUNT_SCREENS.md#statistics-and-history) | [UI-22](../platforms/android/UI_ACCEPTANCE.md#ui-22) |
| U-INC-001–004 | [Persistent and ephemeral scopes](../platforms/android/UI_ACCOUNT_SCREENS.md#incognito) · [Widget and app protection](../platforms/android/UI_SCREENS.md#settings-accessibility-shortcuts-and-widgets) | [UI-15](../platforms/android/UI_ACCEPTANCE.md#ui-15) |
| U-SYN-001–009, U-SYN-011–020 | [Cloud setup, metadata and recovery](../platforms/android/UI_ACCOUNT_SCREENS.md#cloud-sync-and-pairing) · [File quotas and ownership](../platforms/android/UI_ACCOUNT_SCREENS.md#selected-content-files) | [UI-23](../platforms/android/UI_ACCEPTANCE.md#ui-23), [UI-24](../platforms/android/UI_ACCEPTANCE.md#ui-24) |
| U-SYN-010 | [Explicit content selection and restore](../platforms/android/UI_ACCOUNT_SCREENS.md#selected-content-files) | [UI-24](../platforms/android/UI_ACCEPTANCE.md#ui-24) |
| U-MIG-001–010 | [Layouts, per-item classification and final Unmatched](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| U-WHL-001 | [First-launch handing choice](../platforms/android/UI_COVERS_AND_ONBOARDING.md#offline-onboarding) | [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03), [UI-26](../platforms/android/UI_ACCEPTANCE.md#ui-26) |
| U-WHL-002–003 | [Edge placement and two media](../platforms/android/UI_WHEELS.md#geometry-and-activation) | [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03), [UI-04](../platforms/android/UI_ACCEPTANCE.md#ui-04) |
| U-WHL-004–009 | [Continuous bidirectional spin, coast and snap](../platforms/android/UI_WHEELS.md#angular-model) · [Interruption](../platforms/android/UI_WHEELS.md#gesture-state-and-commands) · [Paired feedback](../platforms/android/UI_WHEELS.md#feedback-dispatch) | [UI-04](../platforms/android/UI_ACCEPTANCE.md#ui-04), [UI-06](../platforms/android/UI_ACCEPTANCE.md#ui-06), [UI-07](../platforms/android/UI_ACCEPTANCE.md#ui-07), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14) |
| U-WHL-010–013 | [In-place retraction and persistent label](../platforms/android/UI_WHEELS.md#media-retraction) | [UI-04](../platforms/android/UI_ACCEPTANCE.md#ui-04), [UI-06](../platforms/android/UI_ACCEPTANCE.md#ui-06) |
| U-LWH-001–004 | [Top horizontal wheel, linked motion and Favorites](../platforms/android/UI_WHEELS.md#continuous-library-card-rotation) | [UI-05](../platforms/android/UI_ACCEPTANCE.md#ui-05), [UI-06](../platforms/android/UI_ACCEPTANCE.md#ui-06), [UI-08](../platforms/android/UI_ACCEPTANCE.md#ui-08) |
| U-NAV-001–006 | [Root, handed menu, dedicated actions and conventional mode](../platforms/android/UI_NAVIGATION.md#shell-and-handedness) · [Discovery layout](../platforms/android/UI_SCREENS.md#discovery-and-cross-source-search) | [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03), [UI-06](../platforms/android/UI_ACCEPTANCE.md#ui-06), [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09) |
| U-NAV-007 | [Relevant settings and search](../platforms/android/UI_SCREENS.md#settings-accessibility-shortcuts-and-widgets) · [Access and motion](../platforms/android/UI_ACCEPTANCE.md#input-focus-and-announcements) | [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-27](../platforms/android/UI_ACCEPTANCE.md#ui-27) |
| U-COV-001–004 | [Density, compression and cache](../platforms/android/UI_COVERS_AND_ONBOARDING.md#cover-pipeline) · [Explicit full cover](../platforms/android/UI_COVERS_AND_ONBOARDING.md#enlargement) | [UI-13](../platforms/android/UI_ACCEPTANCE.md#ui-13), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14) |
| U-ONB-001–003 | [Offline reusable guide and included download lesson](../platforms/android/UI_COVERS_AND_ONBOARDING.md#offline-onboarding) | [UI-26](../platforms/android/UI_ACCEPTANCE.md#ui-26), [UI-28](../platforms/android/UI_ACCEPTANCE.md#ui-28) |

### Stage 07 inherited UI and contract exits

| Inherited ID | Binding for relevant behaviors | UI acceptance |
| --- | --- | --- |
| REF-F-ZAN-001 | [Discovery feature, shelves, local scoped Continue and paged See all](../platforms/android/UI_SCREENS.md#discovery-and-cross-source-search) | [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09) |
| REF-F-ZAN-002 | [Stable grid identity and bounded move effect](../platforms/android/UI_WHEELS.md#continuous-library-card-rotation) | [UI-05](../platforms/android/UI_ACCEPTANCE.md#ui-05), [UI-08](../platforms/android/UI_ACCEPTANCE.md#ui-08), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14) |
| REF-F-ZAN-003 | [Details related/overview and supported tags or search fallback](../platforms/android/UI_SCREENS.md#details-chapter-list-and-source-choice) | [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09), [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10) |
| REF-F-ZAN-004 | [Stable chapter range/next N selection from resume](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-ZAN-005 | [Comics spread, strip/seek, zoom, action and interruptible auto-scroll](../platforms/android/UI_READING_SCREENS.md#comics-viewport) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-ZAN-006 | [Fit/direction/filters, brightness reset and labeled timed chrome](../platforms/android/UI_READING_SCREENS.md#reader-settings) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-ZAN-007 | [Novel typography/paging, pull, keep awake and TTS](../platforms/android/UI_READING_SCREENS.md#novels-viewport) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-18](../platforms/android/UI_ACCEPTANCE.md#ui-18) |
| REF-F-ZAN-008 | [Zangetsu JSON/profile version and partial backup outcomes](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| REF-F-ZAN-009 | [Conventional navigation anchors, labels and accessible action equivalents](../platforms/android/UI_NAVIGATION.md#shell-and-handedness) | [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03) |
| REF-F-ZAN-010 | [Cover-led Details, clear Read/Resume, and separate partial effects](../platforms/android/UI_SCREENS.md#details-chapter-list-and-source-choice) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-13](../platforms/android/UI_ACCEPTANCE.md#ui-13) |
| REF-F-ZAN-011 | [Chapter specificity, bookmark/reverse/group/jump, date exclusion](../platforms/android/UI_SCREENS.md#details-chapter-list-and-source-choice) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-ZAN-012 | [Library metadata/sort and direct Settings search](../platforms/android/UI_SCREENS.md#settings-accessibility-shortcuts-and-widgets) | [UI-08](../platforms/android/UI_ACCEPTANCE.md#ui-08), [UI-27](../platforms/android/UI_ACCEPTANCE.md#ui-27) |
| REF-F-ZAN-013 | [Visible-first decode, cancel lookahead, preserve anchors](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17), [UI-18](../platforms/android/UI_ACCEPTANCE.md#ui-18) |
| REF-F-ZAN-014 | [Rights-aware sharing, source site, EPUB export and comic page output](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17), [UI-18](../platforms/android/UI_ACCEPTANCE.md#ui-18) |
| REF-F-EXQ-001 | [Inter Tight evidence, native typography hierarchy and script fallback](DESIGN_SYSTEM.md#typography) | [UI-01](../platforms/android/UI_ACCEPTANCE.md#ui-01), [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02) |
| REF-F-EXQ-002 | [Exact palette, semantic aliases and solid compact dock](DESIGN_SYSTEM.md#color-tokens) | [UI-01](../platforms/android/UI_ACCEPTANCE.md#ui-01), [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-03](../platforms/android/UI_ACCEPTANCE.md#ui-03) |
| REF-F-EXQ-003 | [Original styled components, adaptive spacing, contrast and motion options](DESIGN_SYSTEM.md#components-and-states) | [UI-01](../platforms/android/UI_ACCEPTANCE.md#ui-01), [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-27](../platforms/android/UI_ACCEPTANCE.md#ui-27) |
| REF-F-KOT-001 | [Mode detection, zoom/gaps/crop/preload and remapped keys/chapter controls](../platforms/android/UI_READING_SCREENS.md#reader-settings) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-KOT-002 | [Current bookmark toggle and chapter/page seek](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-KOT-003 | [CBZ import, reconnect, history, app protection, filtered recommendations and feed](../platforms/android/UI_READING_SCREENS.md#local-files-and-format-recovery) | [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09), [UI-15](../platforms/android/UI_ACCEPTANCE.md#ui-15), [UI-20](../platforms/android/UI_ACCEPTANCE.md#ui-20), [UI-21](../platforms/android/UI_ACCEPTANCE.md#ui-21), [UI-22](../platforms/android/UI_ACCEPTANCE.md#ui-22) |
| REF-F-KOT-004 | [Kotatsu section-aware backup detection and preview](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| REF-F-KOT-005 | [Reader key/tap mappings, lock and equivalent assistive actions](../platforms/android/UI_READING_SCREENS.md#reader-settings) | [UI-02](../platforms/android/UI_ACCEPTANCE.md#ui-02), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-KOT-006 | [Per-title mode, bounded detection/prefetch and exact retry/resume](../platforms/android/UI_READING_SCREENS.md#comics-viewport) | [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-RED-001 | [Persisted batch/whole-title intent, metering, start paused and history](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-RED-002 | [Progress/ETA/stalled, pause/resume/skip/cancel and history](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-RED-003 | [Bounded per-title execution and safe staged transfer, under Stage 05 caps](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-14](../platforms/android/UI_ACCEPTANCE.md#ui-14), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-RED-004 | [Actionable retries, provider holds and skip decisions](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-RED-005 | [Ordered local manifest, independent chapter readiness and replace](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-20](../platforms/android/UI_ACCEPTANCE.md#ui-20) |
| REF-F-RED-006 | [Compatible source relative counts, ties and unavailable state](../platforms/android/UI_SCREENS.md#details-chapter-list-and-source-choice) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10) |
| REF-F-RED-007 | [Redo fork backup and omission of legacy secrets](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| REF-F-RED-008 | [E-ink, widgets/Recent, opted-in auto-download, feed, pin, eligible mirror and catalog filtering](../platforms/android/UI_SCREENS.md#settings-accessibility-shortcuts-and-widgets) | [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09), [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-15](../platforms/android/UI_ACCEPTANCE.md#ui-15), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-21](../platforms/android/UI_ACCEPTANCE.md#ui-21), [UI-27](../platforms/android/UI_ACCEPTANCE.md#ui-27) |
| REF-F-RED-009 | [Recovery from overlaps, failure, retry/storage and previous authorized content](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-RED-010 | [Offline and bounded index repair on both media](../platforms/android/UI_READING_SCREENS.md#local-files-and-format-recovery) | [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-20](../platforms/android/UI_ACCEPTANCE.md#ui-20) |
| REF-F-RED-011 | [Recommendation dismissal/Undo, reversible mask and private-safe widgets](../platforms/android/UI_SCREENS.md#settings-accessibility-shortcuts-and-widgets) | [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09), [UI-15](../platforms/android/UI_ACCEPTANCE.md#ui-15), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17) |
| REF-F-RED-012 | [Selection modes, stable releases, destinations and exact queued outcomes](../platforms/android/UI_READING_SCREENS.md#download-selection-and-queue) | [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-RED-013 | [Signed extension updates and recovery from incompatible package](../platforms/android/UI_SCREENS.md#extensions-and-metadata-settings) | [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12) |
| REF-F-MAY-001 | [Typed registry/version metadata and dialect recognition](../platforms/android/UI_SCREENS.md#extensions-and-metadata-settings) | [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12) |
| REF-F-MAY-002 | [Version/source settings and remove confirmation](../platforms/android/UI_SCREENS.md#extensions-and-metadata-settings) | [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12) |
| REF-F-MAY-003 | [Backup fields, password/format and actual local file eligibility](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| REF-F-MAY-004 | [Foreign producer preview vs live category/source conflicts](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| REF-F-MAY-005 | [Zoom row-steps, tall slices, filtered navigation, download-ahead and reduced motion](../platforms/android/UI_READING_SCREENS.md#comics-viewport) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17), [UI-18](../platforms/android/UI_ACCEPTANCE.md#ui-18), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19) |
| REF-F-MAY-006 | [Explicit verified runtime operation and source failure paths](../platforms/android/UI_SCREENS.md#extensions-and-metadata-settings) | [UI-09](../platforms/android/UI_ACCEPTANCE.md#ui-09), [UI-10](../platforms/android/UI_ACCEPTANCE.md#ui-10), [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12) |
| REF-F-MAY-007 | [Installed/offered signer source, approval, rollback and remap](../platforms/android/UI_SCREENS.md#extensions-and-metadata-settings) | [UI-12](../platforms/android/UI_ACCEPTANCE.md#ui-12) |
| REF-F-MAY-008 | [Inline chapter 21 gap, filters, zoom and next boundary recheck](../platforms/android/UI_READING_SCREENS.md#reader-frame-and-continuity) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-17](../platforms/android/UI_ACCEPTANCE.md#ui-17), [UI-18](../platforms/android/UI_ACCEPTANCE.md#ui-18) |
| REF-F-MAY-009 | [Local committed media read without source; damaged vs Ready](../platforms/android/UI_READING_SCREENS.md#local-files-and-format-recovery) | [UI-16](../platforms/android/UI_ACCEPTANCE.md#ui-16), [UI-19](../platforms/android/UI_ACCEPTANCE.md#ui-19), [UI-20](../platforms/android/UI_ACCEPTANCE.md#ui-20) |
| REF-F-MIG-001 | [Mihon/Tachiyomi source IDs, staged fields and repeat-safe import](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |
| REF-F-MIG-002 | [LNReader V1/V2 missing fields/optional files and staged plugin hints](../platforms/android/UI_ACCOUNT_SCREENS.md#backup-import-classification-and-unmatched) | [UI-25](../platforms/android/UI_ACCEPTANCE.md#ui-25) |

Hardware, producer versions, provider/account rights and UI/asset acceptance are tracked in the [Stage 07 release gates](../planning/audits/STAGE_07_UI_AND_DESIGN.md#open-evidence-and-stage-08-handoff).

## Stage 03 provider requirements

Every OFF-P row carries an individual assessment requirement against U-OFF-001–009. An approved active launch ID requires a verified directory entry under the delivery defaults. The 51 individual assessments cover 50 distinct active launch slots and the retained OFF-P-014 migration. OFF-P-051 fills that vacated launch slot. Migration and entitlement support remain with OFF-P-012 and the official Kakao legacy path. [Cutoff](../planning/research/OFFICIAL_PROVIDERS.md#cutoff-review) · [Official Sources](PRODUCT_SPEC.md#official-sources) · [Compatibility matrix](../planning/research/OFFICIAL_PROVIDER_MATRIX.md#coverage-checkpoint)

| Requirement | Acceptance criteria in the [product specification](PRODUCT_SPEC.md#official-sources) | Canonical trace |
| --- | --- | --- |
| OFF-S-001 | Directory. Find Japanese, Simplified Chinese, Hangul, Indic, Thai, Cyrillic and accented Latin names and applicable Romanized aliases offline and apply media and regional filters. | U-OFF-001–004, U-OFF-009, U-MED-001–003 |
| OFF-S-002 | Account access. For any approved WeRead or Yuewen operation, test consent or contract scope, rotation/revocation, wrong account, and removal of private data from local provider state. Exercise independent Tencent Animation & Comics QQ and WeChat grants and separate meb/readAwrite title access in eligible official accounts. | U-OFF-005–007, U-CAT-024, U-SYN-017 |
| OFF-S-003 | Capability disclosure. Verify surface-specific purchase, top-up, subscription, expiration and offline labels with Batches 3–6. Exercise Cmoa's restored reader and prospective auto-purchase, and separately recheck affected sign-ins. Use time-based Wattpad fixtures and typed Batch 6 retail, plan, carrier, points, rental and public-library grants. Check title, age and region terms against the eligible store/client. | U-OFF-004–008 |
| OFF-S-004 | Extensibility. Add a directory record independently and exercise the scope and isolation gate for an approved feed, host SDK or partner operation. | U-OFF-004–006, U-PLT-010–011 |
| OFF-S-005 | Discovery. Test zero requests with opt-in off. For an approved feed, validate rights-filtered edition matching, withdrawn works and removal of the catalog's contribution. | U-CAT-001–017, U-OFF-005–008 |
| OFF-S-006 | Source selection. Exercise same-name prose, manga adaptation, collected volume, episode, vertical comic and regional edition routes. Label preview, member-only, paid, institutional loan, official offline and eligible user file import from explicit evidence. Compare Storytel ebook and audio ISBNs and eBiblio loan eligibility for licensed LCP and Adobe readers. | U-CAT-008–017, U-DLD-003–011, U-OFF-005–008 |
| OFF-S-007 | Requests and isolation. Exercise bounded feeds, canceled searches, quota and provider-local recovery. If approved, test scoped agent context, no cached Yuewen online chapter bodies, expired comics URLs, private state isolation and Litres full/delta ingest and suppression on a withdrawn title. | U-OFF-005–008, U-CAT-023–024, U-PLT-009–011, U-PER-012, U-PER-014, U-SYN-017 |
| OFF-S-008 | Directory publication and recovery. Preserve a valid prior snapshot and prevent restoration of revoked routes. Verify 50 active records, eight selection groups and cumulative 100/200/300 wave counts. Count a catalog with an operation outage once and exclude migration-only entries from active totals. | U-OFF-001–004, U-OFF-007–009, U-PLT-009–011, U-PER-001, U-PER-007 |
| OFF-S-009 | Lifecycle and operator transitions. Verify operator rename or transfer with catalog continuity, shared operator with separate services, same-brand regional editions, retired international Bilibili Comics and legacy route cases. Exercise OFF-P-014 to OFF-P-012 migration and OFF-P-051's independent route and identity. | U-OFF-002–009, U-CAT-002–005, U-CAT-020, U-SYN-017 |

| Requirement | Provider | Planning assessment |
| --- | --- | --- |
| OFF-P-001 | Amazon Kindle | Assessed · External access |
| OFF-P-002 | Google Play Books | Assessed · Partial |
| OFF-P-003 | Apple Books | Assessed · External access |
| OFF-P-004 | Rakuten Kobo | Assessed · Partial · Japanese catalog |
| OFF-P-005 | Libby / OverDrive | Assessed · External access |
| OFF-P-006 | WEBTOON (international) | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-006) |
| OFF-P-007 | Shonen Jump (VIZ) | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-007) |
| OFF-P-008 | Marvel Comics powered by WEBTOON | Assessed · External access · Marvel Unlimited historical alias · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-008) |
| OFF-P-009 | DC Universe Infinite | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-009) |
| OFF-P-010 | MANGA Plus by SHUEISHA | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-010) |
| OFF-P-011 | Naver Webtoon (Korea) | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-011) |
| OFF-P-012 | KakaoPage | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-012) |
| OFF-P-013 | Naver Series | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-013) |
| OFF-P-014 | Kakao Webtoon | Assessed · External migration to OFF-P-012 · launch slot filled by OFF-P-051 · [migration tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-014) · [slot decision](../planning/research/OFFICIAL_PROVIDERS.md#reopened-launch-slot) |
| OFF-P-015 | RIDI | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_02.md#off-p-015) |
| OFF-P-016 | LINE Manga | Assessed · External access · Comics and Novels · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-016) |
| OFF-P-017 | Piccoma | Assessed · External access · Comics and Novels · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-017) |
| OFF-P-018 | Mecha Comic | Assessed · External access · Comics and web Novels · operator renamed from Amutus · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-018) |
| OFF-P-019 | Magazine Pocket | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-019) |
| OFF-P-020 | Shonen Jump+ | Assessed · External access · current prose scope pending · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-020) |
| OFF-P-021 | Sunday Webry | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-021) |
| OFF-P-022 | Comic Days | Assessed · External access · public RSS with reuse grant pending · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-022) |
| OFF-P-023 | Manga UP! | Assessed · External access · Japan catalog · current prose scope pending · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-023) |
| OFF-P-024 | MangaONE | Assessed · External access · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-024) |
| OFF-P-025 | Zebrack | Assessed · External access · Comics and Novels · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md#off-p-025) |
| OFF-P-026 | ebookjapan | Assessed · External access · manga, Novels and serials · verify Japanese storefront, wallet and guest account scope · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-026) |
| OFF-P-027 | BOOK☆WALKER | Assessed · External access · Japan slot, separate Global operator · RSS and CSV reuse scope pending · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-027) |
| OFF-P-028 | Comic Cmoa | Assessed · External access · active store with dated per-operation recovery · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-028) |
| OFF-P-029 | Kakuyomu | Assessed · External access · free web fiction, Next and signed-in Viewer scope · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-029) |
| OFF-P-030 | Fanqie Novel | Assessed · External access · partner SDK client, privacy and licensed scope pending · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-030) |
| OFF-P-031 | Qimao Free Novel | Assessed · External access · free web fiction, app VIP/account and cache scope · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-031) |
| OFF-P-032 | Shuqi Novel | Assessed · External access · written approval and review required for automation · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-032) |
| OFF-P-033 | iReader (掌阅) | Assessed · External access · domestic consumer catalog, app QR checkout and membership · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-033) |
| OFF-P-034 | WeRead (微信读书) | Assessed · External access · user-authorized Agent API documented, Mantra display and data scope pending · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-034) |
| OFF-P-035 | QQ Reading | Assessed · External access · consumer account distinct from Yuewen B2B literature and comics contracts · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#off-p-035) |
| OFF-P-036 | Qidian | Assessed · External access · Eligible product/app fallback, paid chapter term and membership scopes · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-036) |
| OFF-P-037 | Kuaikan Manhua | Assessed · External access · Episode and VIP/guest scopes, promotion-only open program · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-037) |
| OFF-P-038 | Bilibili Manga (mainland China) | Assessed · External access · Domestic catalog and manga grant verification, separately retired international service · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-038) |
| OFF-P-039 | Tencent Animation & Comics | Assessed · External access · Preserved ID under Yuewen, independent QQ and WeChat grants · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-039) |
| OFF-P-040 | Wattpad | Assessed · External access · App fallback and operation-specific paid-product changes pending first-party recheck · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-040) |
| OFF-P-041 | Pratilipi | Assessed · External access · Literature catalog, distinct Superfan and Premium title scopes and two-story Premium offline limit · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-041) |
| OFF-P-042 | GoodNovel | Assessed · External access · Chapter and bundle scope, age and client eligibility recheck · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-042) |
| OFF-P-043 | meb | Assessed · External access · Separate retail and E-Buffet grants and official-app file protection · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-043) |
| OFF-P-044 | readAwrite | Assessed · External access · Shared identity and coin funding with separate serial grants and WiNK scope · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-044) |
| OFF-P-045 | Litres | Assessed · Partial · Catalog only, pending partner approval · External consumer route, eligible user exports and separate grants for protected media · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-045) |
| OFF-P-046 | Yandex Books | Assessed · External access · Plus/family and Russian paid-title scope, public book catalog and official app path for the sampled comic · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#off-p-046) |
| OFF-P-047 | Storytel | Assessed · External access · market/format plans, separate purchased format, official offline verification window · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#off-p-047) |
| OFF-P-048 | Skeelo | Assessed · External access · Brazilian Portuguese text and comics, retail, partner delivery, Premium and redemption · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#off-p-048) |
| OFF-P-049 | YouScribe | Assessed · External access · multilingual prose and comics, local offers, carrier and partner access, official app fallback and independently scoped web embed · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#off-p-049) |
| OFF-P-050 | eBiblio | Assessed · External access · regional patron eligibility, active loan expiry and approved LCP or Adobe reader path · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#off-p-050) |
| OFF-P-051 | Lezhin Comics (Korea) | Assessed · External access · distinct replacement for OFF-P-014's launch slot. Korean Coin, timed/rental and eligible official offline scopes · [evidence and tests](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#off-p-051) |

## Stage 08 Android delivery assignments

Roadmap task IDs link these rows to the [phase boundaries and direct dependencies](../platforms/android/ROADMAP.md#phase-boundaries-and-dependencies), [checkpoints](../platforms/android/PROGRESS.md) and [phase workflow](../platforms/android/ROADMAP.md#running-a-phase). The canonical, inherited and provider tables above retain each origin, reference, acceptance wording and evidence. These delivery assignments add the owning tasks and specific test cases. When a brief is published, keep these IDs and link its runnable acceptance procedure from the delivery record. Track unresolved permissions, fixtures, hardware and status by the [named gates](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#open-gates-and-owners). A provider's documented candidate operation requires its own admission and test.

### Canonical Android assignments

For P05-A–C use the [verified Phase 05 brief](../platforms/android/phases/PHASE_05.md#acceptance-and-requirement-ids) for broker, signed package, compatibility and open rights/OS/device cases. For P06-A–C use the [verified Phase 06 brief](../platforms/android/phases/PHASE_06.md#acceptance-and-requirement-ids) for category/favorite facts, indexed Library and reading-intent cases. These briefs establish acceptance coverage. Implementation and runtime evidence are pending.

For P07-A–C use the [verified Phase 07 brief](../platforms/android/phases/PHASE_07.md#acceptance-and-requirement-ids). It exercises canonical projection consumption in the normal routes, independently ranked source choice, provenance and bounded cover variants. Live native operations, reader/queue binding and measured physical results require their owning evidence.

For P08-A–C use the [verified Phase 08 brief](../platforms/android/phases/PHASE_08.md#acceptance-and-requirement-ids) for signed public records, independent revocation, per-ID launch evidence and typed handoffs. The 50 counted assessments are planning trace coverage. The actual signed launch snapshot and eligible market/device receipts remain OPEN-002. Native operation receipts remain with Phase 21.

For P09-A–C use the [verified Phase 09 brief](../platforms/android/phases/PHASE_09.md#acceptance-and-requirement-ids) for main command and gesture parity, shared frame/card motion, in-place retraction and sensory/accessibility evidence. Actual application frame, assistive device, feedback onset and combined feature results stay open until their planned qualification.

For P10-A–C use the [verified Phase 10 brief](../platforms/android/phases/PHASE_10.md#acceptance-and-requirement-ids) for scoped Ready publication, local repair and baseline formats. The API-floor v5 result is host evidence. Android cuts, SAF/provider qualification, physical benchmarks and actual reader opens remain with their assigned gates.

For P11-A–C use the [verified Phase 11 brief](../platforms/android/phases/PHASE_11.md#acceptance-and-requirement-ids) for common reader/first-viewport receipts, Comics geometry, eligible page actions, one-unit continuity and cold restore. Specification vectors cover orientation, bounds, mapping and gap decisions. Actual accepted scopes, viewport, shelf/writer, share and physical evidence await implementation.

For P12-A–C use the [verified Phase 12 brief](../platforms/android/phases/PHASE_12.md#acceptance-and-requirement-ids) for reflow/fixed Novels, scoped offline speech and export, exact locators and two-media continuity. Host Unicode and package checks verify the specified inputs and synthetic outputs. Live shaping, PDF/voice/device variants, accessibility, export destinations and runtime restoration remain assigned to the relevant owners.

For P13-A–C use the [verified Phase 13 brief](../platforms/android/phases/PHASE_13.md#acceptance-and-requirement-ids) for pinned native build, Android ABI and library distribution, CBR/CB7 and MOBI/AZW3, LOC-10/11, UI-20 and PERF-06A/10A. Current evidence is source inspection and host probes. Signed Android builds, per-variant devices, independent bounds and redistribution approval remain open with the native, device and distribution owners.

For P14-A–C use the [verified Phase 14 brief](../platforms/android/phases/PHASE_14.md#acceptance-and-requirement-ids) for DLD-01–06, STORE-01/02, UI-19 and PERF-07A/10A. SQLite floor and specification vectors cover indexed selection, subscriber outcomes, range and publication ordering. Actual OS scheduling, file sync/cuts, eligible provider, accessibility, cold viewport, physical goodput and energy results remain with their implementation owners.

For P15-A–C use the [verified Phase 15 brief](../platforms/android/phases/PHASE_15.md#acceptance-and-requirement-ids) for STA-01–03, INC-01–03, UI-15/22 and PERF-09C/10. The v6 scoped host and interval replays passed. Actual physical timing, system transfer/capture, wipe, widget and accessibility evidence remain under OPEN-005/007 and LIM-005.

For P16-A–C use the [verified Phase 16 brief](../platforms/android/phases/PHASE_16.md#acceptance-and-requirement-ids) for UPD-01–03, UI-21 and PERF-09A/10. The v7 floor and synthetic comparison/dispatch outcomes passed. Real scheduler, network, grant, permission/channel, privacy and energy evidence remains with OPEN-005/007/010 and LIM-005.

For P17-A–D use the [verified Phase 17 brief](../platforms/android/phases/PHASE_17.md#acceptance-and-requirement-ids) for DATA-04, MIG-01–05, UI-25 and PERF-10B. Exact pinned source and synthetic archive/decoder/ledger cases were checked. Actual release-produced legacy/fork/encrypted inputs, exact Android reader/provider, destination, weak-device and UI tests remain under OPEN-001/003/005 and LIM-004/005.

For P18-A–D use the [Phase 18 acceptance trace](../platforms/android/phases/PHASE_18.md#acceptance-and-requirement-ids) for the 20 assigned delivery IDs, DATA-03, controlled-port SYN-01–05 and PERF-09B/10. Independent wire and scoped SQLite host checks and synthetic reducer/guard replay establish planning coverage. Real Android vault and reducers, signed device replay/cuts, physical budgets and live provider evidence remain OPEN-005/007/008 and LIM-004/005 with their owning tasks. [Checkpoint](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-18-brief-verification)

For P19-A–C use the [Phase 19 acceptance trace](../platforms/android/phases/PHASE_19.md#acceptance-and-requirement-ids) for the 17 assigned delivery IDs, CLD-01/02, SYN-01–05, UI-23 and PERF-09B/10. Provider documentation, artifact inspection and synthetic binding/placement/cursor/cleanup replay verify the brief. Signed scoped account and API-floor consent, Drive terms applicability or required permission, callback/Keystore and runtime/physical parity, exact conditional delete and inventory evidence remain OPEN-008 and OPEN-005/LIM-005. [Checkpoint](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-19-checkpoint)

For P20-A–C use the [Phase 20 acceptance trace](../platforms/android/phases/PHASE_20.md#acceptance-and-requirement-ids) for the four assigned delivery IDs, FIL-01–03, LOC-11, DLD-05, UI-24, PERF-09D and scoped publication and recovery. The v9 floor, independent wire and synthetic quota/terminal fixtures verify planning. Current file rights and provider permission, signed byte/cleanup behavior, actual two-media offline readers and weak Android cuts/measurements remain OPEN-005/008/010 and LIM-003/005. [Checkpoint](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-20-checkpoint)

| Requirement | Owning and integration tasks | Acceptance trace |
| --- | --- | --- |
| U-IDN-001 | P04-A, P23-C | UI-01, release identity [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-IDN-002 | P04-A, P23-C | UI-01, release identity [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-IDN-003 | P23-C | Signed public APKs, source and notices |
| U-IDN-004 | P23-A, P22-C | UI-28, TRK-01, RDR-01/02 |
| U-REF-001 | P23-A, P07-A, P07-B, P09-A, P11-B, P12-B | ZAN inherited exits, UI-04/09/10/17/18 |
| U-REF-002 | P04-A | UI-01/02 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-REF-003 | P14-A, P14-B, P14-C, P03-B | DLD-01–06, CNT-01 [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-REF-004 | P11-A, P11-B, P10-B, P15-B | RDR-01/03/04, LOC-01, UI-15/17 |
| U-REF-005 | P05-B, P05-C, P17-B, P12-C | SRC-01/04, MIG-01, CNT-02/03 |
| U-REF-006 | P23-A | 47 linked inherited cases, UI-28 |
| U-REF-007 | P23-C, P04-A, P05-B, P13-A | Rights/notice inventory, UI-01, SRC-01, ABI/SBOM [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-REF-008 | P23-A, P17-B, P14-A | Pinned feature and producer provenance vs shipped acceptance receipts |
| U-PLT-001 | P01-B, P23-B, P23-C | PERF-02, signed ABI/upgrade and universal checks |
| U-PLT-002 | P01-B, P23-B, P23-C | PERF-02, signed ABI/upgrade and universal checks |
| U-PLT-003 | P01-B, P23-B, P23-C | PERF-02, signed ABI/upgrade and universal checks |
| U-PLT-004 | P01-C, P23-B | API 23 ARM32, Go, no-GMS and modern compatibility |
| U-PLT-012 | P01-C, P23-B | API 23 ARM32, Go, no-GMS and modern compatibility. [A05](../planning/audits/STAGE_09_A05.md) API 21–22 / 23 / 26+ decision, resolved graph and emulator qualification |
| U-PLT-005 | P01-A, P18-A | Portable dependency and SYN-01 independent reader |
| U-PLT-006 | P01-C, P23-B | PERF-01–10, emulator traces and regression controls |
| U-PLT-007 | P01-C, P23-B | PERF-01–10, emulator traces and regression controls |
| U-PLT-008 | P01-C, P23-B | PERF-01–10, emulator traces and regression controls |
| U-PLT-009 | P01-C, P04-C, P07-C, P11-B | UI-14, PERF-04/05/06A [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-PLT-010 | P02-C, P10-A, P15-B, P23-A | [Offline integrity, secure storage and interruption recovery](../planning/audits/STAGE_09_A04.md), DATA-01/02, STORE-01/02, INC-01–03 |
| U-PLT-011 | P19-A, P19-B, P21-A | CLD-01/02, OFF-S-007, [direct sync and offline core without mandatory backend or self-hosting](../planning/audits/STAGE_09_A04.md) |
| U-PLT-013 | P01-A, P18-A, P17-A | SYN-01, DATA-04, portable restore. [A05](../planning/audits/STAGE_09_A05.md) Independent native restore and SYN-01/05 exchange of the same two-media facts |
| U-PLT-014 | P01-A, P23-B | Dependency graph, PERF-01/02, per-feature admission. [A05](../planning/audits/STAGE_09_A05.md) Present need and matched native cost comparison under PERF-01/02 |
| U-PLT-015 | P01-A, P23-B | Dependency graph, PERF-01/02, per-feature admission. [A05](../planning/audits/STAGE_09_A05.md) Runtime and service inventory, scoped work counts under PERF-07/08/09 |
| U-PER-001 | P01-C, P22-B, P23-B | PERF-01, first usable startup [A06](../planning/audits/STAGE_09_A06.md) |
| U-PER-002 | P01-C, P11-B, P12-A | PERF-02/06A, all-process PSS [A06](../planning/audits/STAGE_09_A06.md) |
| U-PER-003 | P09-C, P11-B, P12-A, P23-B | PERF-02/04/06/07, CPU, counters or legacy proxies [A06](../planning/audits/STAGE_09_A06.md) |
| U-PER-004 | P01-B, P13-A, P19-B, P23-B | PERF-02, APK and installed-size budgets [A06](../planning/audits/STAGE_09_A06.md) |
| U-PER-005 | P04-B, P09-C, P23-B | PERF-04 and UI-14 [A06](../planning/audits/STAGE_09_A06.md) [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-PER-006 | P07-C, P11-B | PERF-05/06A, sampled cover and visible tile [A06](../planning/audits/STAGE_09_A06.md) |
| U-PER-007 | P02-A, P02-B, P03-C, P06-A | PERF-03, STORE-03 [A06](../planning/audits/STAGE_09_A06.md) [03-C readiness open](../platforms/android/PROGRESS.md#phase-03-readiness-comparison) |
| U-PER-008 | P11-B, P12-A, P12-C | PERF-06/06A, both-media transitions [A07](../planning/audits/STAGE_09_A07.md) |
| U-PER-009 | P14-B, P16-B | PERF-07/07A/09A [A07](../planning/audits/STAGE_09_A07.md) |
| U-PER-010 | P14-B, P16-B, P19-C, P23-B | PERF-07/09 matched energy [A07](../planning/audits/STAGE_09_A07.md) |
| U-PER-011 | P07-C, P10-A, P14-C | PERF-05/07A/10A, reserves and scoped evictions [A07](../planning/audits/STAGE_09_A07.md) |
| U-PER-012 | P05-A, P07-A, P08-A, P16-A | PERF-08/09A, SRC-02 [A07](../planning/audits/STAGE_09_A07.md) |
| U-PER-013 | P18-D, P19-C, P20-B | PERF-09B/09D, sync delta plus explicit files [A07](../planning/audits/STAGE_09_A07.md) |
| U-PER-014 | P02-B, P10-A, P14-C, P15-B, P23-B | PERF-10/10A/10B, zero lost committed facts [A07](../planning/audits/STAGE_09_A07.md) |
| U-MED-001 | P03-A, P11-B | ID-MEDIA-01, RDR-01, Comics · [A08](../planning/audits/STAGE_09_A08.md#acceptance) [03-A port verified](../platforms/android/PROGRESS.md#phase-03-candidate-verification) |
| U-MED-002 | P03-A, P12-A | ID-MEDIA-01, RDR-02, Novels · [A08](../planning/audits/STAGE_09_A08.md#acceptance) [03-A port verified](../platforms/android/PROGRESS.md#phase-03-candidate-verification) |
| U-MED-003 | P23-A | UI-28 plus both-media contract suite · [A08](../planning/audits/STAGE_09_A08.md#acceptance) |
| U-CAT-001 | P07-A, P05-A | ID-MEDIA-02, UI-09, enabled-only network [Catalog cases](../planning/audits/STAGE_09_A09.md#acceptance) |
| U-CAT-002 | P03-A, P07-A | ID-MEDIA-01, UI-09 [Catalog cases](../planning/audits/STAGE_09_A09.md#acceptance) [03-A port verified](../platforms/android/PROGRESS.md#phase-03-candidate-verification) |
| U-CAT-003 | P03-A, P07-A | ID-MEDIA-01, UI-09 [Catalog cases](../planning/audits/STAGE_09_A09.md#acceptance) [03-A port verified](../platforms/android/PROGRESS.md#phase-03-candidate-verification) |
| U-CAT-004 | P03-A, P07-A | ID-MEDIA-01, UI-09 [Catalog cases](../planning/audits/STAGE_09_A09.md#acceptance) [03-A port verified](../platforms/android/PROGRESS.md#phase-03-candidate-verification) |
| U-CAT-005 | P03-C, P18-B, P23-A | DATA-01, SYN-02, UI-28 [Catalog cases](../planning/audits/STAGE_09_A09.md#acceptance) [03-C readiness open](../platforms/android/PROGRESS.md#phase-03-readiness-comparison) |
| U-CAT-006 | P07-B, P05-C | ID-MEDIA-02, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) |
| U-CAT-007 | P07-B, P05-C | ID-MEDIA-02, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) |
| U-CAT-008 | P07-B, P03-B | CNT-01, ID-MEDIA-03, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-009 | P07-B, P03-B | CNT-01, ID-MEDIA-03, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-010 | P07-B, P03-B | CNT-01, ID-MEDIA-03, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-011 | P07-B, P03-B | CNT-01, ID-MEDIA-03, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-012 | P07-B, P02-B | CNT-01/03, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) |
| U-CAT-013 | P07-B, P02-B | CNT-01/03, UI-10 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) |
| U-CAT-014 | P11-C, P12-C, P03-B | CNT-02–04, UI-16 [Continuity cases](../planning/audits/STAGE_09_A11.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-015 | P11-C, P12-C, P03-B | CNT-02–04, UI-16 [Continuity cases](../planning/audits/STAGE_09_A11.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-016 | P11-C, P12-C, P03-B | CNT-02–04, UI-16 [Continuity cases](../planning/audits/STAGE_09_A11.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-017 | P11-C, P12-C, P03-B | CNT-02–04, UI-16 [Continuity cases](../planning/audits/STAGE_09_A11.md#acceptance) [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| U-CAT-018 | P05-B, P05-C | SRC-01/04, UI-12 [Extension cases](../planning/audits/STAGE_09_A12.md#acceptance) |
| U-CAT-019 | P05-B, P05-C, P17-C | SRC-01/04, qualified licensed ports, safe backup hints [Extension cases](../planning/audits/STAGE_09_A12.md#acceptance) |
| U-CAT-020 | P03-A, P03-C, P07-B | ID-MEDIA-01, version-checked correction/reproject, UI-09/10 [Catalog cases](../planning/audits/STAGE_09_A09.md#acceptance) [03-A verified, C open](../platforms/android/PROGRESS.md#phase-03-readiness-comparison) |
| U-CAT-021 | P07-B | UI-10, UI_SCREENS Details, REF-F-ZAN-010/011 [Details cases](../planning/audits/STAGE_09_A10.md#acceptance) |
| U-CAT-022 | P07-B, P11-C, P12-C | CNT-01–04, UI-10/16 [Continuity cases](../planning/audits/STAGE_09_A11.md#acceptance) |
| U-CAT-023 | P05-A, P05-B, P02-C | SRC-01/02, UI-12, trust and isolation fixtures [Extension cases](../planning/audits/STAGE_09_A12.md#acceptance) |
| U-CAT-024 | P05-A, P05-B, P02-C | SRC-01/02, UI-12, trust and isolation fixtures [Protection cases](../planning/audits/STAGE_09_A13.md#acceptance) |
| U-OFF-001 | P08-A, P08-C, P21-B | OFF-S-001–003, UI-11 [Discovery cases](../planning/audits/STAGE_09_A14.md#acceptance) |
| U-OFF-002 | P08-B, P23-C | OFF-S-008/009, individual launch/evidence and selection groups [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-003 | P08-B, P23-C | OFF-S-008/009, individual launch/evidence and selection groups [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-009 | P08-B, P23-C | OFF-S-008/009, individual launch/evidence and selection groups [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-004 | P24-A, P24-B, P24-C, P24-D, P08-A | OFF-S-001/004/008/009, 100/200/300 actual snapshots [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-005 | P21-A, P21-B, P21-C, P08-C | OFF-S-002–007, LOC-12 [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-006 | P21-A, P21-C, P08-C | SRC-03, UI-11 with verified official alternatives [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-007 | P21-B, P21-C, P08-C, P23-A | SRC-03, per-operation denied/withdrawn cases [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-OFF-008 | P08-C, P21-A, P23-C | Operation receipts and independently counted classifications [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| U-RDR-001 | P11-A, P11-B, P12-B, P23-A | RDR-01–05, applicable inherited cases [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-RDR-002 | P11-A, P11-B, P12-B | RDR-01–05, UI-16–18 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-RDR-003 | P10-A, P10-B, P10-C, P13-B, P13-C | LOC-01–11, UI-20 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-RDR-004 | P11-B, P12-A, P13-A | PERF-06/06A, RDR-04 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-RDR-005 | P07-B, P11-A, P12-B | UI-10/16–18, all chapter rows/ToCs omit publication dates [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-RDR-006 | P12-A, P12-B | RDR-02/03, UI-18 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-001 | P14-A, P14-B, P14-C | DLD-01–06, pinned Redo behavior and tests [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-002 | P14-A, P14-B, P14-C | DLD-01–06, pinned Redo behavior and tests [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-003 | P14-A, P14-C | DLD-01, UI-19 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-004 | P14-A, P14-C | DLD-01, UI-19 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-005 | P14-A, P14-C | DLD-01, UI-19 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-006 | P14-B, P14-C | DLD-02–05, PERF-07A/10A [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-007 | P14-B, P14-C | DLD-02–05, PERF-07A/10A [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-008 | P14-A, P14-B, P10-A | DLD-01/06, STORE-01, PERF-07A [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-009 | P14-C | UI-19, DLD-02/05 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-010 | P14-C, P11-A, P12-C | DLD-05, LOC-11, two-media cold offline Ready [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-011 | P14-C, P11-A, P12-C | DLD-05, LOC-11, two-media cold offline Ready [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-DLD-012 | P14-B, P14-C | DLD-03–06, STORE-01/02 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-001 | P06-A, P23-A | TRK-01–03 and local-only tracker journey [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-002 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-003 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-004 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-005 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-006 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-007 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-008 | P06-C, P11-A, P12-C | TRK-02, UI-16 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-009 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-LIB-010 | P06-A, P06-B, P09-B | TRK-01, UI-05/08 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-UPD-001 | P16-B | UPD-01, PERF-09A [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-UPD-002 | P16-B | UPD-01 on floor and modern/job-only process [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-UPD-003 | P16-A, P16-C | UPD-02/03 and UI-21 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-UPD-004 | P16-A, P16-C | UPD-02/03 and UI-21 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-UPD-005 | P16-A, P16-B, P16-C | UPD-01–03, PERF-09A/10 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-STA-001 | P15-A, P15-C | STA-01–03, UI-22 and PERF-09C [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-STA-002 | P15-A, P15-C | STA-01–03, UI-22 and PERF-09C [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-STA-003 | P15-A, P18-B, P19-C | STA-02, SYN-02, PERF-09C [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-INC-001 | P15-B, P02-C | INC-01/02 and UI-15 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-INC-002 | P15-B, P02-C | INC-01/02 and UI-15 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-INC-003 | P02-B, P02-C, P15-B, P15-C, P18-A | INC-01–03, UI-15, SYN-01 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-INC-004 | P02-B, P02-C, P15-B, P15-C, P18-A | INC-01–03, UI-15, SYN-01 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-001 | P19-A, P19-B, P19-C | CLD-01/02, UI-23 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-002 | P19-A, P19-B, P19-C | CLD-01/02, UI-23 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-003 | P18-A, P18-B, P19-C | SYN-01/02, UI-23 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-004 | P18-A, P18-B, P19-C | SYN-01/02, UI-23 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-005 | P18-A, P18-B, P19-C | SYN-01/02, UI-23 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-006 | P18-A, P18-B, P19-C | SYN-01/02, UI-23 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-007 | P05-C, P18-A, P18-B | SRC-04 and SYN-01/02 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-008 | P03-C, P07-B, P18-B | DATA-01, SYN-02 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) [03-C readiness open](../platforms/android/PROGRESS.md#phase-03-readiness-comparison) |
| U-SYN-009 | P18-A, P18-B | SYN-01/02, exact portable allowlist [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-010 | P20-A, P20-B, P20-C | FIL-01–03, UI-24 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-011 | P19-A | CLD-01, hidden namespace [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-012 | P19-A, P19-B, P19-C | CLD-01/02, disclose visible dedicated folder and manage/delete [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-013 | P19-A, P19-B, P19-C | CLD-01/02, disclose visible dedicated folder and manage/delete [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-014 | P18-D, P19-C | SYN-03, startup reconcile [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-015 | P18-D, P19-A, P19-B | SYN-03, PERF-09B [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-016 | P18-B, P18-C | SYN-02/04 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-017 | P02-C, P15-B, P18-A, P20-A | SYN-01, INC-02, FIL-01, export filter [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-018 | P18-C, P18-D | SYN-04, PERF-09B, no physical DB uploads [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-019 | P18-C, P18-D, P20-B, P20-C | SYN-03/04, FIL-02/03, failure cuts [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-SYN-020 | P02-C, P19-A, P19-B, P19-C | SYN-05, CLD-01/02 [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-001 | P17-A, P17-B, P17-C | MIG-01/02/05, source and producer fixtures [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-002 | P17-A, P17-B, P17-C | MIG-01/02/05, source and producer fixtures [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-003 | P17-A, P17-B, P17-C | MIG-01/02, verified metadata/progress fields and safe unknowns [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-004 | P17-D | MIG-03/04, UI-25 and relink [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-005 | P17-D | MIG-03/04, UI-25 and relink [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-006 | P17-D | MIG-03/04, UI-25 and relink [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-007 | P17-D | MIG-03/04, UI-25 and relink [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-008 | P17-D | MIG-03/04, UI-25 and relink [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-009 | P17-D | MIG-03/04, UI-25 and relink [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-MIG-010 | P17-A, P17-D | MIG-04/05, PERF-10B [A16 cases](../planning/audits/STAGE_09_A16.md#acceptance) |
| U-VIS-001 | P04-A, P23-C | UI-01/02 and release assets [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-VIS-002 | P04-A, P23-C | UI-01/02 and release assets [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-WHL-001 | P22-B, P04-B | UI-03/26 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-WHL-002 | P09-A | UI-04/06, both physical sides |
| U-WHL-003 | P09-A | UI-04/06, both physical sides |
| U-WHL-004 | P09-A | UI-04/06, both physical sides |
| U-WHL-005 | P09-A | UI-04/06, both physical sides |
| U-WHL-006 | P09-A | UI-04/06, both physical sides |
| U-WHL-007 | P09-C | UI-07 |
| U-WHL-008 | P09-A, P09-C | UI-04/06/14, PERF-04 |
| U-WHL-009 | P09-A, P09-C | UI-04/06/14, PERF-04 |
| U-WHL-010 | P09-A, P09-C | UI-04, zero translation, persistent label, full hide |
| U-WHL-011 | P09-A, P09-C | UI-04, zero translation, persistent label, full hide |
| U-WHL-012 | P09-A, P09-C | UI-04, zero translation, persistent label, full hide |
| U-WHL-013 | P09-A, P09-C | UI-04, zero translation, persistent label, full hide |
| U-LWH-001 | P09-B, P09-C | UI-05–07, PERF-04 |
| U-LWH-002 | P09-B, P09-C | UI-05–07, PERF-04 |
| U-LWH-004 | P09-B, P09-C | UI-05–07, PERF-04 |
| U-LWH-003 | P06-B, P09-B | UI-05/08 |
| U-NAV-001 | P04-B, P09-A | UI-03/04 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-NAV-002 | P04-B, P09-A | UI-03/04 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-NAV-003 | P07-A | UI-09, ID-MEDIA-02 |
| U-NAV-004 | P04-B, P15-B, P16-C, P23-A | UI-03/15/21/28, all required drawer routes [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-NAV-005 | P04-B, P15-B, P16-C, P23-A | UI-03/15/21/28, all required drawer routes [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-NAV-006 | P04-C, P09-C | UI-03/06/27, same-command conventional paths [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-NAV-007 | P04-C, P22-C | UI-14/27/28, relevant settings and pressure policy [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| U-COV-001 | P07-C | UI-13, PERF-05 |
| U-COV-002 | P07-C | UI-13, PERF-05 |
| U-COV-003 | P07-C | UI-13, PERF-05 |
| U-COV-004 | P07-C | UI-13, PERF-05 |
| U-ONB-001 | P22-A, P22-B, P22-C | UI-26/28, PERF-01, offline demo and replay |
| U-ONB-002 | P22-A, P22-B, P22-C | UI-26/28, PERF-01, offline demo and replay |
| U-ONB-003 | P22-A, P22-B, P22-C | UI-26/28, PERF-01, offline demo and replay |

### Inherited Android assignments

| Feature | Owning and integration tasks | Acceptance trace |
| --- | --- | --- |
| REF-F-ZAN-001 | P07-A | UI-09 |
| REF-F-ZAN-002 | P09-B, P07-A | UI-05/09/14 |
| REF-F-ZAN-003 | P07-B | UI-10, related works and bounded tags |
| REF-F-ZAN-004 | P14-A | DLD-01, UI-19 |
| REF-F-ZAN-005 | P11-B | RDR-01, UI-17 |
| REF-F-ZAN-006 | P11-A, P11-B | RDR-01/03, UI-17 |
| REF-F-ZAN-007 | P12-A, P12-B | RDR-02/03, UI-18 |
| REF-F-ZAN-008 | P17-B | MIG-01, UI-25 |
| REF-F-ZAN-009 | P04-B, P09-C | UI-03/14/06, UI-27 settings regression, DEC-041 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| REF-F-ZAN-010 | P07-B | UI-10, Details partial state |
| REF-F-ZAN-011 | P07-B, P11-A, P12-B, P14-A | UI-10/16/19, bookmark, grouping, no chapter publication dates |
| REF-F-ZAN-012 | P06-B, P04-C | UI-08/27 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| REF-F-ZAN-013 | P11-B, P12-A | RDR-04, PERF-06A |
| REF-F-ZAN-014 | P11-B, P12-B, P10-C | RDR-05, authorized exports/source website |
| REF-F-EXQ-001 | P04-A, P04-C | UI-01/02/14, OFL and multilingual fallbacks [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| REF-F-EXQ-002 | P04-A, P04-C | UI-01/02/14, OFL and multilingual fallbacks [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| REF-F-EXQ-003 | P04-A, P04-C | UI-01/02/14, OFL and multilingual fallbacks [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| REF-F-KOT-001 | P11-B | UI-17, RDR-01/03, mode detection |
| REF-F-KOT-002 | P11-A, P12-C | RDR-03/04, UI-16, toggles and seek |
| REF-F-KOT-003 | P10-B, P10-C, P15-A, P15-B, P07-A, P16-C | LOC-01/09, UI-09/15/20/21/22 |
| REF-F-KOT-004 | P17-B | MIG-01, UI-25 |
| REF-F-KOT-005 | P11-A | RDR-03, UI-16/17, remapped inputs |
| REF-F-KOT-006 | P11-B | RDR-01/04, UI-17, preload and resume |
| REF-F-RED-001 | P14-A, P14-B | DLD-01/02/06, UI-19 |
| REF-F-RED-002 | P14-C | DLD-02/05, UI-19 |
| REF-F-RED-003 | P14-B | DLD-02/06, PERF-07A |
| REF-F-RED-004 | P14-B, P14-C | DLD-03/06, UI-19 |
| REF-F-RED-005 | P14-C | DLD-04, STORE-01, UI-19 |
| REF-F-RED-006 | P03-B, P07-B | CNT-01, UI-10 [03 port verified](../platforms/android/PROGRESS.md#phase-03-verification-record) |
| REF-F-RED-007 | P17-B, P17-D | MIG-01/03/05, UI-25 |
| REF-F-RED-008 | P04-C, P05-C, P07-A, P11-C, P15-C, P16-C | UI-09/12/15/17/21, CNT-02 and UPD-03 [04 evidence, verification open](../platforms/android/PROGRESS.md#phase-04--brand-accessible-shell-and-conventional-routes) |
| REF-F-RED-009 | P14-B, P14-C | DLD-03/04/06, UI-19 |
| REF-F-RED-010 | P10-A, P14-C, P11-C, P12-C | DLD-05, LOC-09/11, CNT-04 |
| REF-F-RED-011 | P07-A, P11-B, P15-C | UI-09/15/17, dismissal and masking Undo |
| REF-F-RED-012 | P14-A, P14-C | DLD-01/06, UI-19 |
| REF-F-RED-013 | P05-B, P05-C | SRC-01/04, UI-12 |
| REF-F-MAY-001 | P05-B, P05-C | SRC-01/04, UI-12 |
| REF-F-MAY-002 | P05-B, P05-C | SRC-01/04, UI-12 |
| REF-F-MAY-003 | P17-B | MIG-01/05, UI-25 |
| REF-F-MAY-004 | P17-D | MIG-03/04, UI-25 |
| REF-F-MAY-005 | P11-B, P12-C, P14-A | RDR-01/03, UI-17/19 |
| REF-F-MAY-006 | P05-A, P05-B | SRC-01/02, UI-12 |
| REF-F-MAY-007 | P05-B, P05-C | SRC-01/04, UI-12 |
| REF-F-MAY-008 | P11-C, P12-C | CNT-02/03, UI-16 |
| REF-F-MAY-009 | P10-C, P14-C, P11-C, P12-C | DLD-05, LOC-11, UI-19/20 |
| REF-F-MIG-001 | P17-C, P17-D | MIG-02–05, UI-25 |
| REF-F-MIG-002 | P17-C, P17-D | MIG-02–05, UI-25 |

### Provider behaviors and rollout

| Behavior | Owning and integration tasks | Acceptance trace |
| --- | --- | --- |
| OFF-S-001 | P08-A, P08-B, P24-A, P24-B, P24-C, P24-D | OFF-S-001 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-002 | P21-B, P08-C | OFF-S-002 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-003 | P08-C, P21-B, P21-C | OFF-S-003 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-004 | P08-A, P24-A, P21-A | OFF-S-004 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-005 | P05-A, P07-A, P21-A | OFF-S-005 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-006 | P08-C, P07-B, P21-B, P21-C | OFF-S-006 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-007 | P05-A, P21-A, P21-C | OFF-S-007 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-008 | P08-A, P08-B, P23-C, P24-B, P24-C, P24-D | OFF-S-008 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-S-009 | P08-B, P08-C, P21-B, P24-A | OFF-S-009 case above, UI-11 and applicable SRC-03/PERF-08 results [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |

U-OFF-004 requires actual cumulative signed release artifacts at 100, 200 and 300 active entries. P24-A through P24-D own screening, per-record acceptance, publication and recurring maintenance. Each wave uses its actual countries, languages and access mix. P08-A owns the shared signed-data mechanism and synthetic 500-entry scale fixture. [Directory wave criteria](../planning/research/OFFICIAL_CATALOG_ROLLOUT.md#directory-release-gates-and-integration-queue)

### Individual provider Android assignments

Each ID uses its original per-provider scope and acceptance link above. Capture active/migration status, exact eligible official destination, date, scope and route result on both relevant legacy and current Android paths as defined in P08-C. Document signed-out, installed/missing client, stale or ineligible behavior as applicable. Publication review stores a distinct receipt for every active ID. Per-operation rights, device and account evidence control every further claim. The retained 51 historical rows account for 50 active launch slots.

| Provider ID | Directory and release tasks | Individual directory acceptance | Further operation gate |
| --- | --- | --- | --- |
| OFF-P-001 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Affiliate retail only if approved; consumer account path separately granted. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-002 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Public Books fields/credit; separately scoped account and unprotected assets. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-003 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Android display grant for any promotional catalog reuse. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-004 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Japanese Kobo registration, credit, quota and key deployment. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-005 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Approved suites, institution fixtures and supported confidential-client arrangement. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-006 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Official feed reuse, fields and display approval. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-007 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-008 | P08-B, P08-C, P23-C | Active · verify the official successor and retain Marvel Unlimited lineage. | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-009 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Approved DC metadata or links beyond the verified official baseline. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-010 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-011 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-012 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Any licensed catalog, sign-in/wallet and rental actions separated from legacy flow. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-013 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-014 | P08-B, P08-C | Migration only to OFF-P-012. Verify eligible help/transition and preserve attribution. Zero active launch credit. | Official migration path; no native operation currently assigned. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-015 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-016 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-017 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-018 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-019 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-020 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-021 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-022 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Comic Days RSS reuse, attribution and fields. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-023 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-024 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-025 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-026 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-027 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A pending applicable grant. Domestic BOOK☆WALKER feed/ingest rights and bounded publication. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-028 | P08-B, P08-C, P23-C | Active · verify operations separately through dated outage/recovery. | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-029 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-030 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Partner SDK scope, privacy, distribution and reader grants. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-031 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-032 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-033 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-034 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B pending applicable grant. Agent API client permission, authorized fields and user consent. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-035 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. QQ consumer and Yuewen partner scopes separately contracted. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-036 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Qidian/Yuewen commercial scopes, holder and device eligibility. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-037 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-038 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-039 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Yuewen comics contract, QQ vs WeChat and expiry separate. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-040 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-041 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-042 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-043 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-044 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-045 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B, P21-C pending applicable grant. Partner full/delta catalog scope; separate delegated/protected capability. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-046 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-047 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-048 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-049 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-A, P21-B pending applicable grant. Web embed, partner host and market scope. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-050 | P08-B, P08-C, P23-C | Active · scope and verified route receipt for this entry | P21-C pending applicable grant. Eligible library account, authorized LCP/Adobe reader and loan lifecycle. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |
| OFF-P-051 | P08-B, P08-C, P23-C | Active · Korean catalog/eligibility and official Coin/client route. Separate from OFF-P-014 and international Lezhin. | Use the assessed official path. Any new native grant routes through Phase 21. [A15 cases](../planning/audits/STAGE_09_A15.md#acceptance) |

For P21-A–C use the [Phase 21 acceptance trace](../platforms/android/phases/PHASE_21.md#acceptance-and-requirement-ids) for 31 distinct assigned IDs and SRC-03, LOC-12, INC-01–03, UI-10/11/19/20 and the applicable performance cases. The candidate traces in the provider table include each operation's pending disposition. Phase 08 roster and policy and Phase 15 privacy handoffs passed the planning recheck. Actual specific permits, eligible account/market/edition/format/device, licensed reads/offline, withdrawal and physical regressions stay open under OPEN-002/004/005/007/010 and LIM-003/005. Record independent current fallback and approval evidence when assigning release credit. [Checkpoint](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-21-checkpoint)

For P22-A–C use the [Phase 22 acceptance trace](../platforms/android/phases/PHASE_22.md#acceptance-and-requirement-ids) for seven assigned U-IDs, UI-26, the tutorial portion of UI-28 and PERF-01/04/10. The plan binds the existing wheels/accessible commands, both actual reader viewports and the verified queue result to bundled assets in a temporary scope. All seven steps and separate resume, Ready and handedness design oracles passed. Original production asset receipts, actual packaged size, Android cuts, ordinary-effect canaries, assistive performance and physical journey results remain with OPEN-005/007/009 and LIM-002/005. [Checkpoint](../planning/audits/STAGE_08_ANDROID_ROADMAP.md#phase-22-checkpoint)

