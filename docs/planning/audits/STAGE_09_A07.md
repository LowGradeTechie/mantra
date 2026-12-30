# A07 · Performance 008–014

2026-12-20 · [Continuation](../prompts/09-A07-2026-12-20.md) SHA-256 ed6eccbba5f0b1abc4c8f3f89860140d39fc0caf339b02cd4f3dbdd1e858f5fc. Supersedes the December 19 A07 configuration request only. GPT-6.3 Astra Light requested, runtime configuration unconfirmed.

Original prompt hash matched. A01–06 replay reproduced 287 sources, 771 assignments and 75 tasks in 24 briefs. A02 prerequisite hold remains. A03–05 returned 56, 11 and 4 planning rows. Checked A06's seven Android procedures from dispatch through database snapshot checks and 23 task links. No prior verdict reopened.

Canonical optimization list and December 8 amendment yield reader navigation, background downloads, battery, storage/cache, network traffic, cloud sync and low-memory recovery. Use [source text and dependencies](STAGE_09_TRACE.csv), [shared limits](../../shared/PERFORMANCE.md) and [Android procedures](../../platforms/android/PERFORMANCE.md) together. Initial gaps include ambiguous timing and traffic attribution and a fault-cut minimum stated as a maximum.

| ID | Coverage | Tasks | Required evidence |
| --- | --- | --- | --- |
| U-PER-008 | Fully specified and planned | P11-B P12-A P12-C | P11-B verify visible tiles and zoom, P12-A bounded bidi reflow, P12-C prepared and missing boundaries plus exact cold position on both media. |
| U-PER-009 | Fully specified and planned | P14-B P16-B | P14-B compare verified download against control, P16-B check coalescing, fairness and wake cost under contention. |
| U-PER-010 | Fully specified and planned | P14-B P16-B P19-C P23-B | P14-B isolate transfer cost, P16-B capture due update, P19-C add paired sync, P23-B repeat combined suite on release artifacts. |
| U-PER-011 | Fully specified and planned | P07-C P10-A P14-C | P07-C force cover eviction, P10-A interrupt replacement under reserve pressure, P14-C reconcile displayed usage and cleanup. |
| U-PER-012 | Fully specified and planned | P05-A P07-A P08-A P16-A | P05-A trace broker admission, P07-A repeat multilingual searches, P08-A isolate directory, P16-A count update traffic. Cross-check the sync delta under U-PER-013. |
| U-PER-013 | Fully specified and planned | P18-D P19-C P20-B | P18-D verify resume and no-change, P19-C reconcile two writers and storage growth, P20-B interrupt selected files at slice boundaries. |
| U-PER-014 | Fully specified and planned | P02-B P10-A P14-C P15-B P23-B | P02-B cut upgrades, P10-A cut journal publication, P14-C recover queued work, P15-B verify private teardown, P23-B replay all cuts and trim cases. |

## Revalidation

Corrected Android PERF-10B from up to 20 to 20 independent cuts per critical commit boundary. Defined timing endpoints, workload controls, storage attribution, traffic classes and recovery oracles without relaxing shared gates. Restored Stage 09 in matrix rows 008, 009, 011, 013 and 014. Cross-check 012 against 013 for sync traffic and 009 against 010 for actual job dispatch.

Generation then comparison passed. Only the seven case fields changed in the trace. All seven amendment clauses, procedure entries and 24 task bindings across 14 briefs passed. Device QA owns weak ARM32, no-GMS and control runs under OPEN-005/LIM-005. Require raw paired energy captures, display traces, traffic counts, storage snapshots and cut logs. Cloud integration owners must supply authorized disposable accounts and provider results. No runtime or provider qualification. Stage 09 remains open.

[Implementation Model Recommendation](../MODEL_RECOMMENDATIONS.md#stage-09-a07--implementation-model-recommendation)

A08 / U-MED-001. Run `python docs/planning/audits/check_stage09.py`, verify A07’s seven procedures and 24 assignments, then extract U-MED-001 from the canonical requirements and amendment. Android remains on hold.
