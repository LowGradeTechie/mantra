# A05 · Android floor, interoperability and cost

2026-12-19 · [Continuation](../prompts/09-A05-2026-12-19.md) SHA-256 899084c8ff84abbb25b7e7024ec96082c40cb871bf820daa98a1e1096e0e03fb

A01–04 recheck before edits reproduced the original and A03–04 prompt digests, 287 IDs, 771 pairs, 24 phases and 75 tasks. Product and branding literals, public source gate, Phase 04 prerequisite and Android hold agree. DEC-041 bindings and 56 A03 rows passed. A04 passed 11 rows and 30 pairs including secure storage and interruption recovery at lines 17 and 90. This verifies planning records only.

Join [trace](STAGE_09_TRACE.csv) by ID for verbatim behavior, origins, prerequisites and task gates. The following supplemental checks are required in the assigned briefs.

| ID | Coverage | Tasks | Specification and acceptance |
| --- | --- | --- | --- |
| U-PLT-012 | Fully specified and planned | P01-C P23-B | [Stack evidence](../research/ANDROID_STACK_EVIDENCE.md#api-floor-and-device-limits) and [Android architecture](../../platforms/android/ARCHITECTURE.md). Attach the floor comparison below to baseline and signed qualification. |
| U-PLT-013 | Fully specified and planned | P01-A P18-A P17-A | [Shared architecture](../../shared/ARCHITECTURE.md), [native backup](../../shared/contracts/BACKUP_IMPORT.md) and [sync](../../shared/contracts/SYNC_PROTOCOL.md). Verify the same portable facts across independent implementations. |
| U-PLT-014 | Fully specified and planned | P01-A P23-B | [Android modules](../../platforms/android/ARCHITECTURE.md) and [performance budgets](../../shared/PERFORMANCE.md). Compare the cost of each proposed portability layer against the native path. |
| U-PLT-015 | Fully specified and planned | P01-A P23-B | Same architecture and budgets. Reconcile delivered dependencies and services with observed work, including repeated operations. |

## Floor decision

The original offline launch and signed test rows alone could pass without explaining the minimum. P01-C build owner must compare 21–22, 23 and 26+ against the resolved manifests, guarded API calls, security path and measured weak-lane results. RecyclerView 1.4.0 and OkHttp 5.3.2 permit 21 individually. Compile SDK constraints are separate. SAF and scheduling alone do not exclude 21–22. Those versions lack the selected symmetric Keystore path. Reject on that prerequisite before benchmarking and label performance unknown. API 23 retains that path, the SQLite 3.8.10.2 subset and Marshmallow ARM32. Raising to 26 loses that lane for runtime conveniences.

P01-C verify merged minSdk 23, locked graph and lint, offline shell for both media and PERF-01/02 on qualified lanes. P23-B device QA repeat on signed builds with actual local read, upgrade, vault loss and unavailable trust/provider cases. Require safe denial with ordinary offline data intact and applicable physical budgets met. Compare matching workloads on modern controls. Missing hardware (OPEN-005/LIM-005) leaves qualification open. Reopen the decision on a mandatory incompatible dependency, unsafe secret path or reproducible budget miss after bounded mitigation. Record alternatives before changing the floor.

## Interoperability

Graph lint and two separate round trips could miss a shared Android assumption or a different locator interpretation. P01-A enforce a portable surface without Android classes, resource IDs, database row keys or device paths as interchange identities. Keep adapters at the platform boundary. P17-A export a synthetic ordinary Comics and Novels pair with original work, edition and chapter IDs, exact 64-bit stamps above 2^53, comic page and novel text anchors. Decode off Android without the production codec. Restore independently produced native data into the supported Android upgrade fixture. Compare typed facts and unresolved rendition evidence before and after re-export. Require zero silent remaps or secret/private fields.

P18-A reuse those eligible facts in SYN-01/05, preserving the separate archive and wire formats. Exchange independent host and Android vectors in both directions, checking canonical bytes where required, original provenance, locator meaning and replay convergence. Unsupported required versions must leave existing data intact and progress unacknowledged. For compatible higher minors, retain unknown optional operations byte-for-byte with provenance. Fail on loss, rounding, implicit local authority or a required Android runtime. Migration and sync owners retain versioned inputs, expected outputs and first divergent field. Independent host evidence is possible without a live provider or a second shipping client.

## Dependency and work review

A valid graph and aggregate budget pass can still hide an unused runtime or duplicate work. P01-A build owner inventory direct and transitive runtime components, merged initializers, services, jobs and portability boundaries. Record current requirement, caller, owner, trigger and stop condition where applicable, resolved version, simpler existing option and reason for inclusion. Compare actual graph and merged manifest to that inventory. Remove unexplained components. Use native Views and portable data contracts as the baseline. A future platform alone justifies neither a second UI runtime nor a wrapper without a current consumer.

For 014, feature owners attach matched release measurements for proposed layers against the simpler path on the same weak device, fixture and compilation state. P23-B reconcile signed APK and installed bytes, cold and warm timings and aggregate PSS deltas under PERF-01/02 with those receipts. Reject a layer with no present benefit, avoidable regression or a mandatory cap failure. Missing comparisons stay open.

For 015, P23-B compare final inventory to P01-A and account for every addition. Replay both media under PERF-07/08/09. Repeat a fresh identical query, enqueue the same eligible download twice and burst equivalent scheduled triggers. Count requests, transfers, writes, wakes and running services by scoped work key. Require no redundant fetch within valid freshness, one logical transfer and publication, one wake per coalesced class and no lingering idle service. Separate required validation, bounded retry and recovery by reason. Change account or grant generation and verify no cross-scope reuse. Device QA retains sanitized counts and traces. Return unexplained work to the owning feature before release.

## Revalidation

2026-12-19 · All four clauses match the archived Stage 01 amendment. Generation and ordinary comparison passed. Only the case column for these four IDs changed. Nine assignments span five tasks in Phases 01, 17, 18 and 23. Global counts and A03–04 remained stable. Build, host exchange, signed upgrade and device evidence remain outstanding.

[Implementation Model Recommendation](../MODEL_RECOMMENDATIONS.md#stage-09-a05--implementation-model-recommendation)

A06 / U-PER-001. Run `python docs/planning/audits/check_stage09.py`, verify A05 including the four supplemental gates and begin the first performance requirement from its canonical wording. Android remains on hold.
