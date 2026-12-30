# Stage 01 amendment audit · 8 December 2026

The [amendment](../prompts/01-project-foundation-amendment-2026-12-08.md) is the complete incoming prompt. The [prior prompt](../prompts/01-project-foundation.md) and [original canonical baseline](../USER_REQUIREMENTS.stage-01-original.md) are historical records. The [current baseline](../USER_REQUIREMENTS.md) adds stable annotations to the amendment’s wording. The [requirements matrix](../../shared/REQUIREMENTS_MATRIX.md) tracks the 180 explicit IDs, covering all 147 existing IDs and 33 additions. U-IDN-004 retains the original reader, library manager and tracker wording. U-PLT-010 carries forward secure storage and interruption recovery within the wider requirement.

## Coverage and change record

| Incoming scope | Canonical trace | Reconciliation |
| --- | --- | --- |
| §1 · Identity | U-IDN-001–004 | Explicit public open-source distribution, existing name, tagline and product roles. Process instructions are captured in the agent protocol and model register. |
| §2.1 · References | U-REF-001–008 | Added U-REF-008 for inspecting implementations. Retained all five references, smaller features and the license and distinct-identity constraints. |
| §2.2 · Platforms | U-PLT-001–005, U-PLT-012–014 | Added the lowest defensible floor, future interoperability and limits on cross-platform abstractions. Retained all required APKs and expanded device coverage. |
| §2.3 · Performance | U-PLT-006–011, U-PLT-015, U-PER-001–014 | Added U-PLT-015 for runtime, dependency and work limits. Split the 14 named measurement areas into individual IDs. Retained adaptive behavior, offline-first, low-end primacy and backend independence. |
| §2.4 · Media | U-MED-001–003 | Both categories and all named media types remain in scope, with explicit applicability checks. |
| §2.5 · Discovery and identity | U-CAT-001–005, U-CAT-020 | Added correction of wrong merges. Preserved the Dungeon Reset example, single-source titles, edition distinctions and canonical use through statistics and sync. |
| §2.6 · Metadata and reading sources | U-CAT-006–017, U-CAT-021–022 | Added details layout and explicit two-media coverage. Kept the metadata location, star, deficits, three missing chapters, inline copy, progress continuity and temporary override rule. |
| §2.7 · Extensions | U-CAT-018–019, U-CAT-023–024 | Added limits, trust and failure behavior, and specific protection for unrelated data, official accounts and app integrity. |
| §2.8 · Official Sources | U-OFF-001–009 | Added protection against convenience-driven substitution. Preserved the mandatory Top 50, actual broader verified directory, supported paid and free capabilities, access limits and truthful integration labels. |
| §2.9 · Readers and local content | U-RDR-001–006 | Added a typography acceptance case. Kept reading modes and smaller settings, all eight formats with scope limits, and the chapter-date prohibition. |
| §2.10 · Downloads | U-DLD-001–012 | Added failure and interruption recovery as an explicit case. Preserved code-derived Kotatsu-Redo parity, all queue operations, long-press, storage validation and both media. |
| §2.11 · Library and favorites | U-LIB-001–010 | Expanded prompt persistence and preserved five exclusive categories, every long-press action, independent Favorites and no external tracking. |
| §2.12 · Updates | U-UPD-001–005 | Preserved open and start triggers, approximate three-hour background checks, Android limits, Completed priority and category exclusions. |
| §2.13 · Statistics | U-STA-001–003 | Added cross-device duplicate prevention. Preserved active time, title and media totals, history and aggregates. |
| §2.14 · Incognito | U-INC-001–004 | Added storage, isolation and cleanup behavior. Preserved selectable retention modes and included ordinary caches in leakage checks. |
| §2.15 · Cloud sync | U-SYN-001–020 | Added unnecessary database upload avoidance, atomic recovery, and authentication and credential handling. Preserved both providers, all record types, optional file rules, hidden storage and privacy exclusions. |
| §2.16 · Backup migration | U-MIG-001–010 | Preserved the four named apps, investigation of further formats, all seven steps and failure handling. |
| §2.17 · Identity | U-VIS-001–002 | Retained the verified visual references, original shippable assets, adaptive icons, tokens and component rules. |
| §2.18 · Media wheel | U-WHL-001–013 | Preserved edge placement, bidirectional rotation, physics, interrupts, configurable feedback, reduced motion and the in-place hide with the selected label. |
| §2.19 · Library wheel | U-LWH-001–004 | Added shared physics and interaction acceptance. Kept horizontal top-center placement, rotational card transitions, five categories and independent Favorites. |
| §2.20 · Navigation | U-NAV-001–007 | Preserved Library on media switch, bottom Discovery switch, handed top menu, all menu entries and the option to disable both wheels. |
| §2.21 · Covers | U-COV-001–004 | Preserved density-sized thumbnails, details and enlargement levels, memory and storage constraints, cache states and the original-only source exception. |
| §2.22 · Onboarding | U-ONB-001–003 | Preserved every tutorial subject, preloaded download content, offline use, skip and replay. |

## Open dependencies

These rows preserve the amendment's open assignments. Follow the current planning state for later closures, evidence and continuation. [Planning state](../PLANNING_STATE.md)

| ID | Affected requirements | Owner and evidence needed |
| --- | --- | --- |
| OPEN-001 | U-REF-001–008, U-CAT-021, U-VIS-001, U-MIG-002 | Stage 02 checks the amended scope against its five existing inventories and [handoff](../research/REFERENCE_HANDOFF.md). Audit actual details and small interactions, license and font provenance, source comparison and backup format evidence. Confirm or carry forward the existing Mangayomi provenance limitation to Stage 04. |
| OPEN-002 | U-OFF-001–009, OFF-P-001–050, OFF-S-001–006 | Stage 03 verifies rights and current access classifications, beginning with assessment of 006–015 after rechecking the saved 001–005. Keep the Top 50 and broader verified-directory rollout separate. Escalate permission or roster evidence gaps with operators and retain major providers through an authorized path wherever feasible. |
| OPEN-003 | U-CAT-002–005, U-CAT-008–017, U-CAT-020, U-CAT-022, U-SYN-008, U-MIG-004 | Stages 04, 05 and 06 reconcile work identity with edition and translation boundaries. Specify effect of incorrect-merge corrections on existing reading, downloads and sync. Define what establishes an actual chapter gap and what compatibility entails when enablement or authorization varies. Exercise intentional numbering gaps, distinct editions and the Chapters 21–23 case. |
| OPEN-004 | U-CAT-018–019, U-CAT-023–024, U-OFF-005–008, U-SYN-007, U-SYN-017, U-SYN-020 | Stage 04 verifies licensed catalog parsing and media-specific operations independently in the extension runtime. Establish extension, official-provider, cloud and local data boundaries with Stage 06 before safe restore. Require provenance, scoped access and recovery evidence. |
| OPEN-005 | U-PLT-001–015, U-PER-001–014, U-MED-003 | Stage 04 checks the existing Android selection against the expanded compatibility and floor requirements, and defines representative old/low-memory, non-GMS and varied screen configurations. Establish physical profiles, thresholds, scripts or repeat procedures and expected runtime evidence. Build and ABI checks belong to implementation. |
| OPEN-006 | U-RDR-001–006, U-DLD-001–012, U-COV-001–004 | Stage 05 turns reference behavior into download and reader contracts. Verify format legality and feasibility, queue consistency under restart and partial publication, and covering both media. Coordinate the original-only cover fetch exception and sized decode/cache treatment with Stages 04 and 07. |
| OPEN-007 | U-LIB-008, U-UPD-001–005, U-STA-001–003, U-INC-001–004, U-SYN-014 | Stage 06 defines first-read choice persistence, active-time accounting, foreground re-open checks and background coalescing. Stage 04 supplies lifecycle and resource bounds. Test OS deferral, duplicates, two-device sessions and private-cache and notification boundaries. |
| OPEN-008 | U-SYN-001–020, U-MIG-001–010 | Stage 06 verifies Drive and OneDrive account and storage capabilities, optional-file quotas and rights, two-device merge, deletion and atomic recovery. Versioned backups and ambiguous matches need fixture-backed recovery and restore contracts. |
| OPEN-009 | U-VIS-001–002, U-CAT-021, U-WHL-001–013, U-LWH-001–004, U-NAV-001–007, U-ONB-001–003 | Stage 07 produces licensed design assets and original branding and verifies complete UI state, wheel thresholds and frames, feedback, handedness, accessibility, offline demonstrations and performance. Validate synchronized card rotation and in-place retraction under interrupted and repeated gestures. |
| OPEN-010 | U-OFF-002, U-OFF-004–008, U-CAT-001, U-CAT-008, U-PLT-012 | The existing Stage 04 stack checkpoint preceded completion of Stage 03 provider assessments. Stage 04 can resume portable contracts and performance work under its own prompt. Before architecture handoff or Stage 08 assignment, reconcile capability and permission changes from the completed provider roster and retain any blocked release items. |

## Foundation verification

- [x] Compared the incoming attachment with the archived amendment byte-for-byte. Checked the original prompt's pre-amendment SHA-256 and verified all 147 original requirement statements against it after normalizing Markdown escapes.
- [x] Compared identity and all 22 current product sections against the amendment after stripping stable ID annotations. Matched 180 unique canonical IDs to the same ordered matrix IDs across 20 product areas, checked every planning owner, dependency field and acceptance entry, and confirmed 33 new IDs.
- [x] Matched 28 inherited IDs to the five existing inventories. Checked six official-source behavior records, 50 provider IDs and five recorded assessments. The recorded classifications are two partial and three external.
- [x] Checked local Markdown destinations and anchors across the non-prompt records, the nine roadmap exit criteria, both resumption procedures, 11 provisional implementation task recommendations and the shared and Android entry points.

Stage 01 passes documentation verification. Stage 02 can review the amended scope against its existing evidence when explicitly requested. See OPEN-001 for validation scope and [planning state](../PLANNING_STATE.md) for the preserved downstream checkpoints.

## Stage 02 follow-up

OPEN-001's source and documentation review closed on 2026-12-08. The [Stage 02 evidence index](../research/REFERENCE_HANDOFF.md) records the amended trace, the signed Mangayomi source recovered from its mirror, and LIM-001–005 for the remaining platform, fixture and licensing checks.
