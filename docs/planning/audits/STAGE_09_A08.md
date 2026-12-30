# A08 · Media coverage

2026-12-20 · [Continuation](../prompts/09-A08-2026-12-20.md) · [Canonical source](../USER_REQUIREMENTS.md#u-med-001) lines 98–101 match [amendment](../prompts/01-project-foundation-amendment-2026-12-08.md) lines 108–111. Original Stage 09 prompt digest matches state. Requested Astra Light configuration unconfirmed.

Replay before edits matched 287 source records, 771 assignments and stored trace across 75 tasks. A03–07 returned 56/11/4/7/7 planning decisions, including seven A07 procedures and 24 bindings. Structural replay does not repeat device tests or resolve the Phase 04 prerequisite hold.

## Findings

A generic pair could pass P03-A and the reader cases with seven named examples absent. UI-28 samples journeys but cannot alone establish per-feature applicability. Preserve the two primary media in [Work identity](../../shared/contracts/MEDIA_IDENTITY.md). Use fixture descriptions only, without new categories or format guarantees.

## Acceptance

Use original controlled content. Freeze one distinct work per named example with expected medium, listing IDs, content and expected locator. Include a same-title comic adaptation and novel with distinct roots. Keep existing negative and pressure tests.

| ID | Coverage | Tasks | Required evidence |
| --- | --- | --- | --- |
| U-MED-001 | Fully specified and planned | P03-A P11-B | P03-A maps manga, manhwa, manhua, comics and webtoons to Comics. P11-B opens each under RDR-01, checks ordered pages or continuous strip, then reopens at the saved page and offset. |
| U-MED-002 | Fully specified and planned | P03-A P12-A | P03-A maps novels, web novels, books and ebooks to Novels. P12-A opens each under RDR-02, verifies text order and restores the same semantic anchor after reflow and restart. |
| U-MED-003 | Fully specified and planned | P23-A | P23-A reconciles every applicable feature for both media, including inherited controls and failure paths, against the paired evidence rule below and [UI-28](../../platforms/android/UI_ACCEPTANCE.md#ui-28). |

P03-A depends on 02. For each fixture run ID-MEDIA-01 at the port, replay in reverse order and restart. Check expected root membership and medium, with no cross-medium merge or listing loss. P11-B follows 07/10 and P12-A follows 11. Reuse these identities and verify the correct reader receives each payload.

P23-A follows 13/20/21/22. Expand the delivery trace by task and acceptance case, including individual settings and alternate inputs. Record requirement, case, owner, build and two results (Comics, Novels) with fixture, expected outcome, actual outcome and evidence link. Shared behavior must agree, including offline recovery, denial and accessibility. Compare semantic outcomes across different locators. For instance comic zoom can be inapplicable to reflow with RDR-01/02 evidence, but position restore requires both. Require an explicit contract or capability citation and reason for each inapplicable cell. Test denied routes where applicable. Missing permission, unavailable fixtures and untested cells stay open. Reject missing, duplicate, failed or unexplained cells. Owning tasks repair and rerun both sides before P23-A signs off. Later provider waves repeat applicable cases before publication.

## Revalidation

Regenerated the structural CSV and checked the three amendment texts, example lists, five assignment edges and acceptance links across four briefs. Semantic verdicts above cover planning only. Android owners still owe fixture execution and runtime receipts. See the [Implementation Model Recommendation](../MODEL_RECOMMENDATIONS.md#stage-09-a08--implementation-model-recommendation). Next A09 / U-CAT-001.
