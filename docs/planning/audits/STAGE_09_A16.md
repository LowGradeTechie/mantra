# A16 planning audit | 21 December 2026

[Continuation](../prompts/09-A16-2026-12-21.md) and [schedule](STAGE_09_BATCHES.md). Scope unchanged. Requested Astra 6.3 Light unconfirmed. A01 through A15 replay passed including 68 A15 verdicts and 247 assignments. See [pinned reference differences](../research/READER_AND_OFFLINE_EVIDENCE.md) and [Stage 06 evidence](STAGE_06_TRACKING_SYNC_MIGRATION.md).

## Acceptance

Join each ID to the [trace](STAGE_09_TRACE.csv) for origin, wording, prerequisites, contract cases and task criteria. Each added case is mandatory across its assigned tasks. Capture component evidence and replay the integrated result for both media where applicable. Task owners retain device, licensed fixture and live provider gates. No implementation or runtime certification.

## Check 1 Reader parity, typography and accessibility

[READERS](../../shared/contracts/READERS.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-RDR-001 | Fully specified and planned | P11-A P11-B P12-B P23-A | Compare Kotatsu saved mode and Zangetsu visible promotion against RDR-01 through 05. Cold open offline with contradictory hints, retain override without distant fetch, promote pending page once and reject late prior chapter. Include TTS and denied export. |
| U-RDR-002 | Fully specified and planned | P11-A P11-B P12-B | Switch RTL spread to vertical and novel pagination to scroll mid-session. Reverse key and tap mappings, interrupt auto-scroll by touch and verify one logical turn, stable anchor and persisted overrides after rotation. |
| U-RDR-006 | Fully specified and planned | P12-A P12-B | Bookmark bidi text beside an inline image, resize type and spacing at 320 dp with TalkBack, then kill offline during preload. Restore scalar and bookmark, announce focus once and discard obsolete layout. Repeat with a comic page anchor. |

## Check 2 Local formats, resource limits and chapter display

[LOCAL_CONTENT](../../shared/contracts/LOCAL_CONTENT.md) / [READERS](../../shared/contracts/READERS.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-RDR-003 | Fully specified and planned | P10-A P10-B P10-C P13-B P13-C | For CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3 pair each LOC-01 through 08 positive with misleading suffix and truncated bytes. Verify signature routing, ordered cold reopen, actionable unsupported variant or protection refusal, unchanged originals and no partial index. |
| U-RDR-004 | Fully specified and planned | P11-B P12-A P13-A | On weak profile seek across oversize spread, single huge chapter and long novel during trim. Record descriptor, tile and layout peaks plus visible latency against PERF-06/06A. Stale work must release memory without blanking last readable view. |
| U-RDR-005 | Fully specified and planned | P07-B P11-A P12-B | Seed dated and undated chapters with identical labels. Inspect title list, search results within chapter lists and both reader contents menus at large scale after recycling. No publication subtitle or reserved empty line. Keep ordering and distinct IDs. |

## Check 3 Reference behavior and selection actions

[DOWNLOADS](../../shared/contracts/DOWNLOADS.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-DLD-001 | Fully specified and planned | P14-A P14-B P14-C | Compare Redo DownloadTask, DownloadWorker and both writers at 9ef7077. Trace title order, bounded transfers, two local retry opportunities, pause and skip. Skipped page must never count as Ready. Preserve prior archive across failed replacement. |
| U-DLD-002 | Fully specified and planned | P14-A P14-B P14-C | Queue two titles then pause one, skip a failing chapter and resume after restart. Compare durable decisions, chapter availability and per-request Quiet feedback with Redo. Required indicators and actionable errors survive Quiet. |
| U-DLD-003 | Fully specified and planned | P14-A P14-C | Long press both name and number on adjacent editions then repeat via accessible action. Same stable chapter selected exactly once with no reader launch or neighboring row activation. |
| U-DLD-004 | Fully specified and planned | P14-A P14-C | Select one then overlapping ranges containing same-number groups. Reorder list before confirmation. Compare exact chapter keys and owners, counting duplicate selections once without collapsing groups. |
| U-DLD-005 | Fully specified and planned | P14-A P14-C | Select entire title on partial listing, fail next page then retry with changed revision. Distinguish incomplete census from full selection and verify confirmed scope against final manifest. |

## Check 4 Queue durability, recovery and concurrency

[DOWNLOADS](../../shared/contracts/DOWNLOADS.md) / [LOCAL_CONTENT](../../shared/contracts/LOCAL_CONTENT.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-DLD-006 | Fully specified and planned | P14-B P14-C | Interrupt after prefix commit. Assert range continuation only with matching strong validator and offset, restart safely on changed tag or full response, honor retry delay and fence late success after last-owner cancel. |
| U-DLD-007 | Fully specified and planned | P14-B P14-C | Kill during lease renewal and reboot with one paused and one active request. Recover only stale work after storage and grant checks. Replay twice with no duplicate writer or implicit unpause. |
| U-DLD-008 | Fully specified and planned | P14-A P14-B P10-A | Submit overlapping 10k selections during foreground reading. Record bounded lanes and reserved reader capacity under PERF-07A. Shared keys transfer once. Eject or exhaust target after reservation and verify recoverable hold without deleting unrelated files. |
| U-DLD-012 | Fully specified and planned | P14-B P14-C | Cut before and after verify, publication and index commit. Swap one hash or revoke permit mid-replacement. Reconcile twice to one complete authorized generation or explicit repair, retaining prior valid bytes without granting stale access. |

## Check 5 Downloads UI and offline use in both media

[DOWNLOADS](../../shared/contracts/DOWNLOADS.md) / [LOCAL_CONTENT](../../shared/contracts/LOCAL_CONTENT.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-DLD-009 | Fully specified and planned | P14-C | Open Downloads after cold restart with paused, failed, partial and Ready rows. Verify grouped counts, bytes, error action and accessible resume or removal. Clearing finished history must leave files intact. |
| U-DLD-010 | Fully specified and planned | P14-C P11-A P12-C | Reboot offline with extension absent. Open Ready, restore position, damage index then remove a required part. Repair only from verified bytes and surface missing content without network fallback. |
| U-DLD-011 | Fully specified and planned | P14-C P11-A P12-C | Repeat selection through offline completion for ordered comic images and novel spine with required illustrations. Remove final image or linked required resource. Neither bundle may advertise Ready until complete. Exercise restricted provider denial. |

## Check 6 Category invariants and tracking

[TRACKING_AND_UPDATES](../../shared/contracts/TRACKING_AND_UPDATES.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-LIB-001 | Fully specified and planned | P06-A P23-A | Trace both media from assignment through progress and completion offline. Inspect dependency list, account prompts and outbound requests during reconnect. No external tracker integration or tracker traffic. |
| U-LIB-002 | Fully specified and planned | P06-A P06-B P09-B | Enter Plan to Read from none and each other category. Restart and verify a single matching tab count, unchanged favorite and no update alert. Declining first read preserves plan. |
| U-LIB-003 | Fully specified and planned | P06-A P06-B P09-B | Move each alternative into Reading. Reopen first viewport without redundant prompt. Verify one eligible update target and no inferred completion at catalog end. |
| U-LIB-004 | Fully specified and planned | P06-A P06-B P09-B | Move Reading to On Hold during pending discovery. Preserve locator and files, suppress stale delivery and restore On Hold after restart. Repeat from other states. |
| U-LIB-005 | Fully specified and planned | P06-A P06-B P09-B | Explicitly mark Completed from each state. Reread an earlier chapter then discover a new release. Retain category absent explicit change and verify priority eligibility. |
| U-LIB-006 | Fully specified and planned | P06-A P06-B P09-B | Drop from each state while favorited. Confirm removal from prior tab and alert eligibility, retained history and independent favorite. Undo against changed revision cannot overwrite newer assignment. |
| U-LIB-007 | Fully specified and planned | P06-A P06-B P09-B | Enumerate all 30 directed changes among five categories and none per medium. Race stale Undo with alias merge and remote reassignment. Rebuild projections and assert at most one category per canonical work. |

## Check 7 Automatic transitions, long press and Favorites

[TRACKING_AND_UPDATES](../../shared/contracts/TRACKING_AND_UPDATES.md) / [READERS](../../shared/contracts/READERS.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-LIB-008 | Fully specified and planned | P06-C P11-A P12-C | Fail before first visible view then retry. Kill before and after prompt attachment. Only an attached receipt consumes prompt. Add respects displayed revision, dismissal and Decline preserve category, and restart or synced receipt prevents repeat. |
| U-LIB-009 | Fully specified and planned | P06-A P06-B P09-B | Across discovery, library, favorites and search including recycled cards, long press and accessibility menu must target identical work for assign, switch, remove and both favorite toggles. Reject stale target after merge. |
| U-LIB-010 | Fully specified and planned | P06-A P06-B P09-B | Favorite uncategorized work, change then remove category and relaunch. Dedicated tab keeps one copy. Unfavorite categorized work and confirm membership remains intact. |

## Check 8 Scheduling, priority and notification deduplication

[TRACKING_AND_UPDATES](../../shared/contracts/TRACKING_AND_UPDATES.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-UPD-001 | Fully specified and planned | P16-B | Cold launch, reopen within 15 minutes and foreground after stale incomplete attempt. Record one eligibility evaluation each time for Reading and Completed. Coalesce fresh network work while retrying incomplete targets. |
| U-UPD-002 | Fully specified and planned | P16-B | Close window, enter Doze, reboot and force-stop then reopen. Compare due records and actual job timestamps against approximate three-hour intent. Allow deferral, one recovery pass and no exact alarm dependency. |
| U-UPD-003 | Fully specified and planned | P16-A P16-C | Seed silent baseline then discover two distinct chapters plus one alias across pages. Verify per-title count two, stable destination and in-app visibility with OS permission denied. |
| U-UPD-004 | Fully specified and planned | P16-A P16-C | Queue Completed and Reading behind each other. Assert Completed priority with a Reading slice within two Completed slices when waiting. Move either to each excluded category or none before posting and suppress stale alert. |
| U-UPD-005 | Fully specified and planned | P16-A P16-B P16-C | Replay unchanged response, page retry, alias reappearance and crash around OS call. Compare stable title handle and discovery ledger, no duplicate count or alert. Measure requests, wakeups and processing against PERF-09A/10. |

## Check 9 Statistics and duplicate prevention

[STATISTICS_AND_INCOGNITO](../../shared/contracts/STATISTICS_AND_INCOGNITO.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-STA-001 | Fully specified and planned | P15-A P15-C | Record timed comic and novel sessions including reread outside Library. Compare committed monotonic spans with accessible Statistics totals per work and medium before and after identity split. Verify filtered totals after rebuild. |
| U-STA-002 | Fully specified and planned | P15-A P15-C | Hold stationary past idle threshold, lock, background and kill between commits. No time beyond eligible durable endpoint. Clear history alone then activity separately. Verify masks, date uncertainty and unseen concurrent reads after rebuild. |
| U-STA-003 | Fully specified and planned | P15-A P18-B P19-C | Replay same event twice across three offline writers with overlapping media, clock jump and delayed placement. Compare verified interval union and per-work allocation across permutations. Uncertain overlap cannot inflate totals after sync. |

## Check 10 Private modes, leakage and cleanup

[STATISTICS_AND_INCOGNITO](../../shared/contracts/STATISTICS_AND_INCOGNITO.md) / [DATA_AND_SYNC](../../shared/contracts/DATA_AND_SYNC.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-INC-001 | Fully specified and planned | P15-B P02-C | Use same title in ordinary and persistent private scopes with different positions and favorites. Cold reopen each independently, check separate stores and secrets, and reject late private write after scope change. |
| U-INC-002 | Fully specified and planned | P15-B P02-C | Force memory pressure on an ephemeral document requiring spool. Fail closed before disk write. Kill during reading and inspect saved state, temporary files, databases and recents after restart for unique canary. |
| U-INC-003 | Fully specified and planned | P02-B P02-C P15-B P15-C P18-A | Trace private canary through background refresh and reconnection. Inspect ordinary history, membership, statistics, notifications, image caches, export, logs and outgoing sync. Reject stale callbacks even for matching canonical ID. |
| U-INC-004 | Fully specified and planned | P02-B P02-C P15-B P15-C P18-A | Interrupt persistent deletion between key removal and file cleanup. Relaunch twice and require idempotent cleanup before reuse. End ephemeral scope with pending work and verify handle release, isolated cookies and disclosed external boundaries. |

## Check 11 Cloud choice and replicated entities

[SYNC_PROTOCOL](../../shared/contracts/SYNC_PROTOCOL.md) / [CLOUD_STORAGE](../../shared/contracts/CLOUD_STORAGE.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-SYN-001 | Fully specified and planned | P19-A P19-B P19-C | Fresh offline installation must read and track without sign-in. Opt into each free account separately, exhaust quota then disconnect. Preserve local data and unsent edits with explicit status and no account crossover. |
| U-SYN-002 | Fully specified and planned | P19-A P19-B P19-C | Run Drive and OneDrive through identical list, delta, transfer and failure fixtures, then substitute a capability-limited test adapter. Unsupported operations stay gated. Inspect endpoint inventory for mandatory relay or self-hosted service. |
| U-SYN-003 | Fully specified and planned | P18-A P18-B P19-C | Change category on writer A while toggling favorite on B. Deliver both orders then clear category offline. All projections converge to none with favorite intact after repeated delivery. |
| U-SYN-004 | Fully specified and planned | P18-A P18-B P19-C | Rewind on one writer, advance on another and clear observed history. Compare resolved locator and surviving unseen history after reverse replay and edition change. Never apply offsets to unrelated bytes. |
| U-SYN-005 | Fully specified and planned | P18-A P18-B P19-C | Transfer spans, placements and masks through checkpoint plus tail twice. Recompute from events and compare overlap allocation to STA-02. Imported totals must never be added as new reading. |
| U-SYN-006 | Fully specified and planned | P18-A P18-B P19-C | Change portable typography and device-only storage settings together. Restore to different device, verify allowlisted preference survives while path and device grants remain local. Reject invalid values without resetting unrelated settings. |
| U-SYN-007 | Fully specified and planned | P05-C P18-A P18-B | Restore desired extension manifest identity, version and safe config with withdrawn package or signer mismatch. Preserve intent in quarantine. Require verified registry bytes and local authorization before enabling, never transfer executable or secrets. |
| U-SYN-008 | Fully specified and planned | P03-C P07-B P18-B | Choose reading source distinct from metadata, merge aliases then disable preferred adapter remotely. Restore original mapping and preference without silent edition switch. Re-enable and verify deterministic resolution. |
| U-SYN-009 | Fully specified and planned | P18-A P18-B | Inventory portable records beyond named groups. Round-trip bookmarks, prompt receipts and unresolved import data through fresh writer. Verify original IDs, deletion markers and no device jobs or raw backup payload. |

## Check 12 Optional files and storage visibility

[CLOUD_STORAGE](../../shared/contracts/CLOUD_STORAGE.md) / [SYNC_PROTOCOL](../../shared/contracts/SYNC_PROTOCOL.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-SYN-010 | Fully specified and planned | P20-A P20-B P20-C | Select owned import and permitted download alongside unselected duplicate and restricted file. Check quota reservation, shared part reuse, changed part transfer, simultaneous release and restore on fresh device. No Ready before verified complete publish. |
| U-SYN-011 | Fully specified and planned | P19-A | On Drive inspect granted scope and parent for every listing, delta and write. Restrict to appDataFolder. Revoke access mid-upload and deny fallback to visible root or broader scope. |
| U-SYN-012 | Fully specified and planned | P19-A P19-B P19-C | Exercise provider management and Mantra deletion separately from disconnect. Confirm hidden data has no ordinary browsing path. With stale inventory or unproved conditional delete, hold physical removal and show pending state. |
| U-SYN-013 | Fully specified and planned | P19-A P19-B P19-C | On personal OneDrive disclose visible App Folder before consent. Rename or replace externally, reconnect with changed folder ID and require rebinding. Reject modified objects and never widen scope to recover. |

## Check 13 Change detection, conflicts, atomicity and secrets

[SYNC_PROTOCOL](../../shared/contracts/SYNC_PROTOCOL.md) / [CLOUD_STORAGE](../../shared/contracts/CLOUD_STORAGE.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-SYN-014 | Fully specified and planned | P18-D P19-C | Start with pending outbox and remote delta offline, reconnect during second startup then expire cursor. Coalesce workers, resume both directions and advance frontier only after durable apply. |
| U-SYN-015 | Fully specified and planned | P18-D P19-A P19-B | Compare unchanged, one preference edit, one remote bookmark and full recovery. Record compressed object bytes, requests and retained versions against PERF-09B. Reuse immutable segments and avoid unrelated body transfer. |
| U-SYN-016 | Fully specified and planned | P18-B P18-C | Replay three offline writers with rewind, tombstone and late edits in every order. Compare projections after checkpoint recovery. Preserve unseen writes, gate unknown major and reject pruning without required acknowledgments. |
| U-SYN-017 | Fully specified and planned | P02-C P15-B P18-A P20-A | Inject credential, cache, ephemeral marker and prohibited licensed file alongside ordinary edits. Inspect pre-seal records, restored objects and transfer queue. All forbidden fields and bytes absent even on retry. |
| U-SYN-018 | Fully specified and planned | P18-C P18-D | Change one category on a large database. Inspect outgoing object types on initial pairing, incremental upload and checkpoint rebuild. Only scoped logical records allowed, never SQLite, WAL or unrelated tables. |
| U-SYN-019 | Fully specified and planned | P18-C P18-D P20-B P20-C | Cut between outbox seal, ambiguous upload, local apply and acknowledgement then corrupt newest shard and one file part. Recover previous checkpoint plus tail once. No torn command, premature prune or false Ready. |
| U-SYN-020 | Fully specified and planned | P02-C P19-A P19-B P19-C | Test account swap, repeated redirect, lost secret and revocation during refresh on both connectors. Reject stale generation, protect local credential store, redact logs and require fresh trust before resumed transfer. |

## Check 14 Producer formats, recovery and matching

[BACKUP_IMPORT](../../shared/contracts/BACKUP_IMPORT.md) / [MEDIA_IDENTITY](../../shared/contracts/MEDIA_IDENTITY.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-MIG-001 | Fully specified and planned | P17-A P17-B P17-C | Use producer-created Mangayomi V2, legacy and encrypted, Zangetsu two-profile mixed media, Kotatsu original and Redo common and fork fixtures. Compare recognized dialect and per-record outcome with independent inventory. Wrong password or unknown version must leave live library unchanged. |
| U-MIG-002 | Fully specified and planned | P17-A P17-B P17-C | Probe renamed Mihon v0.21.3 gzip/protobuf with wide IDs and LNReader 1.1.19 JSON versus 2.1.5 V2 ZIP. Preserve namespaces and reject unproven forks. Legacy absent progress remains unknown. Require producer revision and fixture provenance. |
| U-MIG-003 | Fully specified and planned | P17-A P17-B P17-C | Compare metadata, original source key and chapter locator separately for incomplete and aliased records. Retain usable fields with loss reasons. Never turn page offset into novel fraction or install embedded source code. |
| U-MIG-004 | Fully specified and planned | P17-D | Disable exact source and offer same-name wrong language and edition from enabled source. No disabled fetch or automatic match. Re-enable verified namespace and rerun, checking stable listing evidence before exact match. |

## Check 15 Classification, unmatched records and duplicate recovery

[BACKUP_IMPORT](../../shared/contracts/BACKUP_IMPORT.md) / [TRACKING_AND_UPDATES](../../shared/contracts/TRACKING_AND_UPDATES.md)

| ID | Verdict | Tasks | Additional required evidence |
| --- | --- | --- | --- |
| U-MIG-005 | Fully specified and planned | P17-D | Review two matches with identical display title but distinct original IDs. Confirm first, defer second and restart. Resume on unresolved item without applying previous choice to it. |
| U-MIG-006 | Fully specified and planned | P17-D | At 320 dp and large type with missing cover, verify left placeholder, right wrapping title and category controls below title. Check color tokens, text labels, focus order and non-color selection cues. |
| U-MIG-007 | Fully specified and planned | P17-D | Exercise all five categories on separate matched records including existing membership. Change category elsewhere before commit. Require fresh review on stale revision and preserve independent favorite. |
| U-MIG-008 | Fully specified and planned | P17-D | Interleave failed, unmatched and matched records. Finish matched review then compare separate final unmatched list against unresolved IDs after restart. Keep malformed-record errors distinguishable from absent source. |
| U-MIG-009 | Fully specified and planned | P17-D | Restart without original archive, enable missing source and resolve saved metadata and provisional locator. Verify one deliberate link, retained provenance and no guessed progress or duplicate after sync. |
| U-MIG-010 | Fully specified and planned | P17-A P17-D | Replay identical and modified archives with duplicate rows, bad match and damaged section. Cut staging, apply and compensation at each MIG-04 boundary. Verify idempotent receipts, isolated errors, preserved concurrent edits and correction without rolling back unrelated successes. |

## Verification and remaining evidence

All 15 groups have separate acceptance evidence for 70 requirements and 181 assignments across 44 tasks in 18 briefs. The checker compares schedule order, individual verdicts, matrix bindings, brief links and regenerated trace. It does not execute the cases. Use the pinned Stage 05 and Stage 06 records as the evidence baseline. No fresh upstream inspection or provider qualification claimed.

Reader and storage owners must collect weak-device traces and format fixtures. Tracking and privacy owners must capture lifecycle, clock, isolation and restart evidence. Import owners must supply producer-generated archives and compensation logs. Sync owners need signed clients, two accounts for negative tests, multi-device replay and provider-specific deletion proof. Hold unsupported physical deletion. Stage 09 remains open. Next A17 check 1, U-VIS-001 and U-VIS-002.

## Implementation Model Recommendation

[phase workflow](../../platforms/android/ROADMAP.md#running-a-phase) / [Planning register](../MODEL_RECOMMENDATIONS.md)

Retain the Android task register. Use GPT-6.2 Sol High for established reader controls, classification UI and scheduler bindings. Sol Medium can replay approved fixtures and check labels. Use Sol Max for P11-B and P12-A memory and locator boundaries, P14-A/B durable ownership, P15-A interval accounting, P16-A discovery identity, P17-A/D compensation, P18-A/B/D convergence and P19-C/P20-B recovery. Use GPT-6.3 Astra High for P15-B isolation, encrypted import review and P20-C reclamation. Keep P18-C on Astra Max because incorrect pruning can destroy the only recoverable history. Require independent review of privacy, credential, parser and deletion boundaries. Escalate divergent projections, leaked canaries or ambiguous publication with the smallest failing fixture and cut sequence to independent Astra High or Max before accepting the affected task. Verify model availability before assignment.
