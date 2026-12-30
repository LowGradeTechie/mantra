# Android storage and recovery contract

The normal and persistent-incognito profiles have independent app-private SQLite files, blobs, cache and credential bindings. An ephemeral scope has in-memory stores and no disk writer. A separately versioned public directory index contains only verified catalog data. The [portable data contract](../../shared/contracts/DATA_AND_SYNC.md) defines semantics. Core v1 is the initial storage specification, with no previous released Mantra schema. The ordered DDL uses the API-23 SQLite dialect.

## Schema installation by scope

Phase 02 owns the migration runner and applies `core_v1 → media_v2 → tracking_sync_v3` before consumers open their ports. Builds carrying Phase 06 apply `library_projection_v4` next, then Phase 10 adds `local_document_v5` and Phase 15 adds `activity_v6_shared`. The Phase 16 graph adds `update_v7_ordinary` with a version-only step for persistent private. Phase 17 uses the existing ordinary v3 import ledger and can run with Phase 15's v6 or the combined v7 graph. The Phase 18 graph adds `sync_execution_v8_ordinary` over the combined v7 graph, again with a version-only step for persistent private. Phase 19 uses v8. Phase 20 adds `selected_files_v9_ordinary` with a version-only step for persistent private. Advance `user_version` in the same transaction as the applicable structure and required initialization. Fresh and historical profiles use the same chain. Independently version the replaceable public directory and its trusted revocation state in Phase 08. Android devices, including the API 23 floor, qualify the actual transactions and recovery. Applying the statements on a host checks schema dialect.

| Scope | SQLite objects and allowed work |
| --- | --- |
| Ordinary | Core, media and tracking/sync schema in full. A table's presence supplies storage only. The owning phase binds commands and permits scope-specific jobs after their feature is verified. |
| Persistent incognito | Core and media schemas except core `update_cursor`, `notified_chapter`, `notification_outbox`, `sync_op`, `sync_coverage`, `sync_endpoint`, `sync_file_intent`, `migration_input`, `migration_record` and their indexes. In v3 apply preference/position, reading event, activity and stats additions. Apply no ordinary notification/update, `sync_*`, `cloud_*` or import additions. `work_job` and publication are limited to explicitly eligible private media and scope-local recovery. No private OS job, ordinary outbox or portable export. |
| Ephemeral incognito | Open no SQLite file, private or ordinary, through the ephemeral capability. Use bounded memory for the permitted ports. |

Keep old Ready associations and affected facts during database upgrade. A schema migration records bounded repair/backfill work for unproven content or derived aggregates and keeps the previous committed facts available. After the v3 choice backfill, new preferences/positions use the v3 registers. Later phases share the schema owner and add migrations only for an agreed, reviewed contract change.

P06 v4 is shared by ordinary and persistent incognito. It installs only the Library projection, counts and local reading order described below. Ordinary-only and ephemeral exclusions continue to apply. The historical fixture targets 1–3 remain available for upgrade and recovery tests.

## Core v1 schema

SQLite integer IDs ending in `_i` are local and never serialized. The `uuid` fields use the portable 16 bytes in RFC order. Use checked values and validated input length in typed ports, with signed sequence counters and revision boundaries advanced by the writer. Unless stated otherwise, `payload` columns contain validated versioned records, not platform objects. Media enum uses 1 Comics and 2 Novels. Category enum uses 1 Plan to Read, 2 Reading, 3 On Hold, 4 Completed and 5 Dropped.

```sql
PRAGMA foreign_keys = ON;

CREATE TABLE db_meta (
  key TEXT PRIMARY KEY NOT NULL, value BLOB NOT NULL
);
CREATE TABLE work (
  work_i INTEGER PRIMARY KEY, uuid BLOB NOT NULL UNIQUE CHECK(length(uuid)=16),
  media INTEGER NOT NULL CHECK(media IN (1,2)), created_ms INTEGER NOT NULL
);
CREATE TABLE edition (
  edition_i INTEGER PRIMARY KEY, uuid BLOB NOT NULL UNIQUE CHECK(length(uuid)=16),
  work_i INTEGER NOT NULL REFERENCES work, language TEXT NOT NULL,
  form TEXT NOT NULL, signature BLOB NOT NULL
);
CREATE INDEX edition_work ON edition(work_i, edition_i);
CREATE TABLE work_root (
  work_i INTEGER PRIMARY KEY REFERENCES work, root_i INTEGER NOT NULL REFERENCES work,
  generation INTEGER NOT NULL
);
CREATE INDEX work_root_members ON work_root(root_i, work_i);
CREATE TABLE edition_root (
  edition_i INTEGER PRIMARY KEY REFERENCES edition, root_i INTEGER NOT NULL REFERENCES edition,
  generation INTEGER NOT NULL
);
CREATE INDEX edition_root_members ON edition_root(root_i, edition_i);

CREATE TABLE source (
  source_i INTEGER PRIMARY KEY, source_key TEXT NOT NULL UNIQUE,
  kind TEXT NOT NULL CHECK(kind IN ('extension','official','local')),
  enabled INTEGER NOT NULL CHECK(enabled IN (0,1)), generation INTEGER NOT NULL,
  manifest_version TEXT NOT NULL, status TEXT NOT NULL
);
CREATE TABLE extension_package (
  extension_key TEXT NOT NULL, release_sequence INTEGER NOT NULL, signer_digest BLOB NOT NULL,
  recipe_digest BLOB NOT NULL, approval BLOB NOT NULL, state TEXT NOT NULL,
  PRIMARY KEY(extension_key, release_sequence)
);
CREATE TABLE extension_source (
  source_i INTEGER PRIMARY KEY REFERENCES source, extension_key TEXT NOT NULL,
  release_sequence INTEGER NOT NULL, restore_hint BLOB,
  FOREIGN KEY(extension_key, release_sequence) REFERENCES extension_package
);
CREATE TABLE extension_config (
  source_i INTEGER NOT NULL REFERENCES extension_source, key TEXT NOT NULL,
  public_value BLOB, secret_ref BLOB, PRIMARY KEY(source_i, key),
  CHECK((public_value IS NULL) != (secret_ref IS NULL))
);
CREATE TABLE listing (
  listing_i INTEGER PRIMARY KEY, source_i INTEGER NOT NULL REFERENCES source,
  catalog_scope TEXT NOT NULL, remote_key BLOB NOT NULL,
  original_edition_i INTEGER NOT NULL REFERENCES edition,
  active_edition_i INTEGER NOT NULL REFERENCES edition,
  observed_revision TEXT NOT NULL, visibility TEXT NOT NULL,
  UNIQUE(source_i, catalog_scope, remote_key)
);
CREATE INDEX listing_edition ON listing(active_edition_i, source_i, listing_i);
CREATE TABLE identity_evidence (
  evidence_i INTEGER PRIMARY KEY, listing_i INTEGER NOT NULL REFERENCES listing,
  kind TEXT NOT NULL, issuer_scope TEXT NOT NULL, normalized_value BLOB NOT NULL,
  revision TEXT NOT NULL, observed_ms INTEGER NOT NULL, expiry_ms INTEGER,
  status TEXT NOT NULL, policy TEXT NOT NULL,
  UNIQUE(listing_i, kind, issuer_scope, normalized_value, revision), UNIQUE(listing_i, evidence_i)
);
CREATE INDEX evidence_lookup ON identity_evidence(kind, issuer_scope, normalized_value, listing_i);
CREATE TABLE identity_correction (
  uuid BLOB PRIMARY KEY NOT NULL CHECK(length(uuid)=16),
  subject_kind TEXT NOT NULL, lower_key BLOB NOT NULL, higher_key BLOB NOT NULL,
  action TEXT NOT NULL, observed_facts BLOB NOT NULL, payload BLOB NOT NULL,
  lamport INTEGER NOT NULL, writer BLOB NOT NULL, CHECK(lower_key <= higher_key)
);
CREATE INDEX correction_pair ON identity_correction(subject_kind, lower_key, higher_key, lamport);
CREATE TABLE metadata_field (
  listing_i INTEGER NOT NULL REFERENCES listing, field TEXT NOT NULL,
  locale TEXT NOT NULL, payload BLOB NOT NULL, evidence_i INTEGER NOT NULL,
  PRIMARY KEY(listing_i, field, locale),
  FOREIGN KEY(listing_i, evidence_i) REFERENCES identity_evidence(listing_i, evidence_i)
);
CREATE TABLE title_posting (
  media INTEGER NOT NULL, term BLOB NOT NULL, listing_i INTEGER NOT NULL REFERENCES listing,
  alias_index INTEGER NOT NULL, rank INTEGER NOT NULL,
  PRIMARY KEY(media, term, listing_i, alias_index)
);
CREATE INDEX posting_listing ON title_posting(listing_i, term);

CREATE TABLE chapter (
  chapter_i INTEGER PRIMARY KEY, uuid BLOB NOT NULL UNIQUE CHECK(length(uuid)=16),
  edition_i INTEGER NOT NULL REFERENCES edition, volume_key TEXT NOT NULL,
  lane TEXT NOT NULL, ordinal_millionths INTEGER, part_key TEXT NOT NULL,
  normalized_title BLOB NOT NULL, sequence_revision TEXT NOT NULL
);
CREATE INDEX chapter_edition ON chapter(edition_i, chapter_i);
CREATE TABLE chapter_root (
  chapter_i INTEGER PRIMARY KEY REFERENCES chapter, root_i INTEGER NOT NULL REFERENCES chapter,
  generation INTEGER NOT NULL
);
CREATE INDEX chapter_root_members ON chapter_root(root_i, chapter_i);
CREATE TABLE listing_chapter (
  listing_chapter_i INTEGER PRIMARY KEY, listing_i INTEGER NOT NULL REFERENCES listing,
  stable_key BLOB NOT NULL, original_chapter_i INTEGER NOT NULL REFERENCES chapter,
  active_chapter_i INTEGER NOT NULL REFERENCES chapter, source_sort INTEGER NOT NULL,
  label TEXT NOT NULL, revision TEXT NOT NULL, availability TEXT NOT NULL,
  UNIQUE(listing_i, stable_key), UNIQUE(listing_i, listing_chapter_i)
);
CREATE INDEX listing_chapter_root ON listing_chapter(active_chapter_i, listing_i, listing_chapter_i);
CREATE INDEX listing_chapter_sort ON listing_chapter(listing_i, source_sort, listing_chapter_i);
CREATE TABLE chapter_card (
  edition_i INTEGER NOT NULL REFERENCES edition, chapter_i INTEGER NOT NULL REFERENCES chapter,
  volume_sort INTEGER NOT NULL, known_sort INTEGER NOT NULL, lane_sort INTEGER NOT NULL,
  ordinal_sort INTEGER NOT NULL, part_sort INTEGER NOT NULL, label TEXT NOT NULL,
  PRIMARY KEY(edition_i, chapter_i)
);
CREATE INDEX chapter_seek ON chapter_card(edition_i, volume_sort, known_sort,
  ordinal_sort, lane_sort, part_sort, chapter_i);

CREATE TABLE library_fact (
  work_i INTEGER PRIMARY KEY REFERENCES work,
  category INTEGER CHECK(category IS NULL OR category BETWEEN 1 AND 5),
  category_stamp BLOB NOT NULL, is_favorite INTEGER NOT NULL CHECK(is_favorite IN (0,1)),
  favorite_stamp BLOB NOT NULL, prompt_state TEXT NOT NULL, prompt_stamp BLOB NOT NULL
);
CREATE TABLE library_card (
  work_i INTEGER PRIMARY KEY REFERENCES work, media INTEGER NOT NULL,
  category INTEGER CHECK(category IS NULL OR category BETWEEN 1 AND 5),
  is_favorite INTEGER NOT NULL CHECK(is_favorite IN (0,1)), sort_key BLOB NOT NULL
);
CREATE INDEX library_seek ON library_card(media, category, sort_key, work_i);
CREATE INDEX favorite_seek ON library_card(media, is_favorite, sort_key, work_i);
CREATE TABLE read_preference (
  work_i INTEGER PRIMARY KEY REFERENCES work, edition_i INTEGER NOT NULL REFERENCES edition,
  listing_i INTEGER NOT NULL REFERENCES listing, stamp BLOB NOT NULL
);
CREATE TABLE preference (
  key TEXT PRIMARY KEY NOT NULL, value BLOB NOT NULL, stamp BLOB NOT NULL
);
CREATE TABLE reader_progress (
  edition_i INTEGER PRIMARY KEY REFERENCES edition, chapter_i INTEGER NOT NULL REFERENCES chapter,
  origin_i INTEGER REFERENCES listing_chapter, locator BLOB NOT NULL,
  stamp BLOB NOT NULL, committed_ms INTEGER NOT NULL
);
CREATE TABLE chapter_read (
  chapter_i INTEGER PRIMARY KEY REFERENCES chapter, read_state INTEGER NOT NULL,
  stamp BLOB NOT NULL, CHECK(read_state IN (0,1))
);
CREATE TABLE bookmark (
  uuid BLOB PRIMARY KEY NOT NULL CHECK(length(uuid)=16),
  edition_i INTEGER NOT NULL REFERENCES edition, chapter_i INTEGER NOT NULL REFERENCES chapter,
  locator BLOB NOT NULL, stamp BLOB NOT NULL, deleted INTEGER NOT NULL CHECK(deleted IN (0,1))
);
CREATE INDEX bookmark_edition ON bookmark(edition_i, deleted);
CREATE TABLE reading_event (
  uuid BLOB PRIMARY KEY NOT NULL CHECK(length(uuid)=16),
  edition_i INTEGER NOT NULL REFERENCES edition, writer BLOB NOT NULL,
  sequence INTEGER NOT NULL, active_ms INTEGER NOT NULL CHECK(active_ms > 0),
  utc_start INTEGER, utc_end INTEGER, quality TEXT NOT NULL, UNIQUE(writer, sequence),
  CHECK((utc_start IS NULL AND utc_end IS NULL) OR
        (utc_start IS NOT NULL AND utc_end IS NOT NULL AND utc_end >= utc_start))
);
CREATE INDEX reading_event_clock ON reading_event(utc_start, utc_end, edition_i);
CREATE INDEX reading_event_subject ON reading_event(edition_i, utc_start);
CREATE TABLE stats_day (
  day INTEGER NOT NULL, work_i INTEGER NOT NULL REFERENCES work,
  active_ms INTEGER NOT NULL CHECK(active_ms >= 0), PRIMARY KEY(day, work_i)
);
CREATE INDEX stats_work ON stats_day(work_i, day);

CREATE TABLE provider_grant (
  grant_i INTEGER PRIMARY KEY, source_i INTEGER NOT NULL REFERENCES source,
  product TEXT NOT NULL, account_key BLOB NOT NULL, grant_generation INTEGER NOT NULL,
  expires_ms INTEGER, status TEXT NOT NULL, allowed_ops BLOB NOT NULL,
  UNIQUE(source_i, product, account_key)
);
CREATE TABLE entitlement (
  grant_i INTEGER NOT NULL REFERENCES provider_grant ON DELETE CASCADE,
  edition_i INTEGER NOT NULL REFERENCES edition, item_scope BLOB NOT NULL,
  mode TEXT NOT NULL, expiry_ms INTEGER, grant_generation INTEGER NOT NULL,
  PRIMARY KEY(grant_i, edition_i, item_scope, mode)
);
CREATE TABLE cache_record (
  namespace TEXT NOT NULL, resource_key BLOB NOT NULL, variant BLOB NOT NULL,
  byte_count INTEGER NOT NULL CHECK(byte_count >= 0), validator BLOB, file_hash BLOB,
  expires_ms INTEGER, access_ms INTEGER NOT NULL, generation INTEGER NOT NULL,
  PRIMARY KEY(namespace, resource_key, variant)
);
CREATE INDEX cache_evict ON cache_record(namespace, access_ms);
CREATE TABLE content_unit (
  unit_i INTEGER PRIMARY KEY, uuid BLOB NOT NULL UNIQUE CHECK(length(uuid)=16),
  chapter_i INTEGER NOT NULL REFERENCES chapter, origin_i INTEGER REFERENCES listing_chapter,
  owner_key TEXT NOT NULL, variant BLOB NOT NULL, grant_i INTEGER REFERENCES provider_grant,
  grant_generation INTEGER, state TEXT NOT NULL, content_revision TEXT NOT NULL,
  UNIQUE(chapter_i, owner_key, variant),
  CHECK((grant_i IS NULL AND grant_generation IS NULL) OR
        (grant_i IS NOT NULL AND grant_generation IS NOT NULL))
);
CREATE TABLE blob (
  namespace TEXT NOT NULL, digest BLOB NOT NULL CHECK(length(digest)=32),
  bytes INTEGER NOT NULL CHECK(bytes >= 0), PRIMARY KEY(namespace, digest)
);
CREATE TABLE content_part (
  unit_i INTEGER NOT NULL REFERENCES content_unit, part_order INTEGER NOT NULL,
  namespace TEXT NOT NULL, digest BLOB NOT NULL, PRIMARY KEY(unit_i, part_order),
  FOREIGN KEY(namespace, digest) REFERENCES blob(namespace, digest)
);
CREATE INDEX content_part_blob ON content_part(namespace, digest);
CREATE TABLE local_document (
  document_i INTEGER PRIMARY KEY, listing_i INTEGER NOT NULL UNIQUE REFERENCES listing,
  uuid BLOB NOT NULL UNIQUE CHECK(length(uuid)=16), format TEXT NOT NULL,
  digest BLOB CHECK(digest IS NULL OR length(digest)=32), byte_count INTEGER,
  access_ref BLOB NOT NULL, state TEXT NOT NULL
);
CREATE TABLE sync_file_intent (
  dataset BLOB NOT NULL, namespace TEXT NOT NULL, digest BLOB NOT NULL,
  consent_stamp BLOB NOT NULL, checkpoint BLOB, state TEXT NOT NULL,
  PRIMARY KEY(dataset, namespace, digest),
  FOREIGN KEY(namespace, digest) REFERENCES blob(namespace, digest)
);
CREATE TABLE work_job (
  job_i INTEGER PRIMARY KEY, type TEXT NOT NULL, dedup_key BLOB NOT NULL,
  unit_i INTEGER REFERENCES content_unit, state TEXT NOT NULL, priority INTEGER NOT NULL,
  retry_ms INTEGER NOT NULL, lease_run BLOB, lease_token BLOB, lease_until INTEGER,
  desired BLOB NOT NULL, checkpoint BLOB, UNIQUE(type, dedup_key)
);
CREATE INDEX due_job ON work_job(type, state, retry_ms, priority, job_i);
CREATE TABLE publication (
  unit_i INTEGER PRIMARY KEY REFERENCES content_unit, lease_token BLOB NOT NULL,
  staging_key TEXT NOT NULL UNIQUE, plan BLOB NOT NULL, verified_bytes INTEGER NOT NULL,
  state TEXT NOT NULL
);
CREATE TABLE update_cursor (
  listing_i INTEGER PRIMARY KEY REFERENCES listing, revision TEXT NOT NULL,
  validator BLOB, last_check_ms INTEGER, cursor BLOB
);
CREATE TABLE notified_chapter (
  chapter_i INTEGER PRIMARY KEY REFERENCES chapter, work_i INTEGER NOT NULL REFERENCES work,
  reserved_ms INTEGER NOT NULL, event_key BLOB NOT NULL
);
CREATE TABLE notification_outbox (
  work_i INTEGER PRIMARY KEY REFERENCES work, os_id INTEGER NOT NULL UNIQUE,
  event_key BLOB NOT NULL, visible_count INTEGER NOT NULL, state TEXT NOT NULL
);

CREATE TABLE applied_command (
  op_uuid BLOB PRIMARY KEY NOT NULL CHECK(length(op_uuid)=16),
  request_digest BLOB NOT NULL, status TEXT NOT NULL, committed_ms INTEGER NOT NULL
);
CREATE TABLE sync_op (
  writer BLOB NOT NULL, sequence INTEGER NOT NULL, lamport INTEGER NOT NULL,
  type TEXT NOT NULL, subject_uuid BLOB NOT NULL, payload BLOB NOT NULL,
  state TEXT NOT NULL, PRIMARY KEY(writer, sequence)
);
CREATE INDEX sync_pending ON sync_op(state, writer, sequence);
CREATE TABLE sync_coverage (
  dataset BLOB NOT NULL, writer BLOB NOT NULL, seq_first INTEGER NOT NULL, seq_last INTEGER NOT NULL,
  digest BLOB NOT NULL CHECK(length(digest)=32), state TEXT NOT NULL,
  PRIMARY KEY(dataset, writer, seq_first, seq_last), CHECK(seq_last >= seq_first)
);
CREATE TABLE sync_endpoint (
  namespace TEXT PRIMARY KEY NOT NULL, dataset BLOB NOT NULL,
  remote_cursor BLOB, checkpoint BLOB, generation INTEGER NOT NULL
);
CREATE TABLE migration_input (
  input_i INTEGER PRIMARY KEY, digest BLOB NOT NULL, format TEXT NOT NULL,
  parser_version TEXT NOT NULL, cursor BLOB, state TEXT NOT NULL,
  UNIQUE(digest, format, parser_version)
);
CREATE TABLE migration_record (
  input_i INTEGER NOT NULL REFERENCES migration_input, record_key BLOB NOT NULL,
  status TEXT NOT NULL, payload BLOB NOT NULL, matched_edition_i INTEGER REFERENCES edition,
  PRIMARY KEY(input_i, record_key)
);
CREATE INDEX migration_pending ON migration_record(input_i, status, record_key);
PRAGMA user_version = 1;
```

### Source registry and broker state

P05 uses the installed v1–v3 tables in the current scoped store. Core `source` owns the stable source identity, enabled flag, generation and current status. The trusted binding resolves the exact `provider_grant` product/account and current generation. Its versioned `allowed_ops` holds the typed catalog/template/operation, market, edition, rights evidence and retention/expiry fields. `entitlement` supplies the exact compatible edition and access kind. A package's approved recipe scope is separately checked against the trusted grant. Unavailable provider fixtures never seed a live grant.

- Use `extension_source` for the active package association. `extension_package.recipe_digest` is the SHA-256 of the exact canonical `recipeHashes` object. The versioned `approval` record pins the manifest digest, approved signer and policy sequence, origin/operations and scope identifiers, retention/rights evidence IDs, checked config generation and the approved actor's receipt. No credential values enter these rows. Manifest, signature and recipe bytes are immutable under the scoped nonbackup `extensions/v1/<manifest-sha256>/` root, with host-chosen names and a content digest verification step. A verified staged commit syncs bytes before the one-writer pointer change. Cleanup runs on the scoped publication lane after checking the active/prior references.
- Keep verified registry sequence, digest, exact trusted policy and monotone deny state in local `db_meta` keys `sources.policy.v1/<registryId>`. Per-extension keys `sources.accepted.v1/<extensionId>` carry the highest accepted release, manifest digest and retained predecessor record. These are local trust ledgers and survive disable/removal within the profile. A restored hint uses `sources.hint.v1/<extensionId>` when no installed association exists. Its contents are restricted portable intent, and it cannot update trust or issue a grant. Key suffixes use the checked identifiers in the wire contract. Atomically update relevant metadata and source generations with the typed command receipt. Stored grants, approvals and policy watermarks are independent of package rollback.
- Store allowed scoped config in `extension_config`. Secrets stay in the Phase 02 vault under exact profile/product/account/operation authority and appear here only as scoped references, never in the evaluator or a wire record. Use independent scoped metadata cache records and file namespace keys by source, query, expiry and grant generation. Read expired or withdrawn entries only for purge/recovery, with no response bytes promoted into an independent Ready file.
- A private profile cannot access ordinary settings, accounts, packages or bytes through this binding. An ephemeral session uses bounded in-memory source state for independently permitted input and cannot install, import or persist a package, hint, fetch cache or policy. An unavailable extension or missing verified bytes returns the typed repair/held state while local library and reader facts remain available. [Package and recovery rules](../../shared/contracts/SOURCES.md#extension-package-and-publisher-policy-v1)
- P21 reuses the scoped v1 tables through v9. Bind each versioned `allowed_ops` entry to exact catalog/storefront, operation, market, applicable edition/asset or explicitly enumerated scope, purpose, origins/path, evidence epoch and retention/expiry. Use a typed non-user account key for an authorized public scope. Read current `grant_generation`, matching `entitlement` and local source generation before opening and before reuse or commit. Keep versioned native withdrawal floors in ordinary, nonportable `db_meta.sources.official.policy.v1/<catalogId>` values keyed by reviewed `(market, product, operation)` lineage. Update the floor and relevant generations in one scoped writer commit. Preserve the inclusive withdrawn epoch across disconnect, cache loss and old catalog rebuild. Higher epochs require exact reviewed superseding proof. Apply Phase 08 route ledger policy for any separately mapped action. Both private modes start with public signed directory metadata only and require distinct qualified capability and data ownership before exposing a native provider operation. [P21 admission](phases/PHASE_21.md#p21-a--approve-and-publish-catalog-or-feed-operations)

### Directory index

One validated snapshot per file. Persist the independently authenticated revocation watermark and deny set apart from the replaceable index. Keep provider opt-in, directory favorites and settings in the normal or persistent-incognito profile. Keep grant tokens/ciphertext and sensitive settings outside the DB in the scoped vault. Public and account-only transient metadata have distinct namespaces with legal retention and index constraints. Remove private rows and derived caches when the applicable grant ends.

```sql
PRAGMA foreign_keys = ON;
CREATE TABLE directory_version (
  version INTEGER PRIMARY KEY, digest BLOB NOT NULL UNIQUE CHECK(length(digest)=32),
  evidence_date TEXT NOT NULL, schema INTEGER NOT NULL, signing_key BLOB NOT NULL
);
CREATE TABLE directory_provider (
  provider_id TEXT PRIMARY KEY NOT NULL, operator_id TEXT NOT NULL,
  lifecycle TEXT NOT NULL, label TEXT NOT NULL,
  successor_id TEXT REFERENCES directory_provider DEFERRABLE INITIALLY DEFERRED,
  checked_date TEXT NOT NULL,
  CHECK(successor_id IS NULL OR successor_id <> provider_id)
);
CREATE TABLE directory_scope (
  scope_id TEXT PRIMARY KEY NOT NULL, provider_id TEXT NOT NULL REFERENCES directory_provider,
  locale TEXT NOT NULL, title_language TEXT NOT NULL, media INTEGER NOT NULL,
  market TEXT NOT NULL, access TEXT NOT NULL
);
CREATE INDEX directory_scope_filter ON directory_scope(provider_id, market, media, title_language);
CREATE TABLE directory_route (
  route_id TEXT PRIMARY KEY NOT NULL, scope_id TEXT NOT NULL REFERENCES directory_scope,
  kind TEXT NOT NULL, host TEXT NOT NULL, path_template TEXT NOT NULL,
  status TEXT NOT NULL, checked_date TEXT NOT NULL, expires_date TEXT,
  evidence_id TEXT NOT NULL, authorization_epoch INTEGER NOT NULL
);
CREATE INDEX directory_route_scope ON directory_route(scope_id, kind, status);
CREATE TABLE directory_posting (
  term_bytes BLOB NOT NULL, provider_id TEXT NOT NULL REFERENCES directory_provider,
  weight INTEGER NOT NULL, alias_id INTEGER NOT NULL,
  PRIMARY KEY(term_bytes, provider_id, alias_id)
);
```

## Query, schema and integrity rules

- Run foreign keys on the database handle via SQLiteOpenHelper onConfigure, enable WAL and configure the writer for durable commits. Validate the active mode. If firmware rejects WAL, serialized short rollback-journal operations must pass the same integrity and app-readiness gates. Use a single primary writer and at most two weak-device read lanes. Never keep a cursor across I/O or frames. Bind typed parameters and compile common write statements. Use explicit insert/update after guarded existence checks with a single writer. Use plain SQLite SQL, with no UPSERT/RETURNING, generated columns, window functions or FTS5 requirement. Control checkpoints off interactive hot paths and cap background batches at 200 rows or 25 ms writer occupancy then adjust by measurement. Keep migration maintenance out of the hot screen path. [SQLite WAL](https://sqlite.org/wal.html) · [SQLite Android versions](https://developer.android.com/reference/android/database/sqlite/package-summary)
- Seek Library by media/category or Favorites and the indexed pair of sort key and row ID. Read first pages with a fixed equality prefix and limit 40. To prevent an OR-driven full scan on old SQLite, read a bounded same-key tail by ID then consume the remaining allowance from greater keys. Chapter paging uses prefix seeks over the indexed tuple. A cursor contains key, local row ID, scope and projection generation. Resolve post-revision continuation around the last visible portable anchor. Search uses a B-tree range on byte terms up to the exclusive byte successor, then joins current permitted listing/edition and work roots. Keep list counts incremental; avoid large OFFSET and unbounded candidate joins.
- Write adapters enforce invariants that span multiple tables. Work and edition component membership is acyclic and same medium. Current chapter roots require compatible edition evidence. A reading preference points to a listing in the resolved work and chosen compatible edition. Progress and its optional origin must share their current resolved chapter. Only scope-authorized, retained metadata contributes postings. A generation check guards moderated provider/extension observations and cache writes.
- Schema changes use ordered migration IDs and portable version fixtures. Apply additive changes under a transaction. For a disruptive parent/child rebuild with old SQLite rename behavior, build a shadow file through an explicit typed copy from a stable snapshot and validate counts, hashes for portable identity/locators, `foreign_key_check` and `quick_check` before a same-volume replace with a recovery marker. Keep writer closed at the swap and retain last known good until first successful open. Never disable foreign keys mid-transaction or overwrite an unsupported newer file. On interrupted upgrade reopen the committed old or validated new state. Unknown/corrupt DB goes to recovery with original bytes kept. Rebuild only disposable indexes and caches automatically. Check every supported previous version and low space.
- For startup keep no file/DB directory scans. Store maintenance cursors and dirty work markers. Limit WAL growth by short read snapshots, bounded writes and passive maintenance checkpoints. User operations use durable commits. Limit cache or projections first under pressure. Stage 05 and 06 add schema fields by version only for accepted downstream behavior.

## File and job journal

1. Under the writer acquire a fresh lease, create or update unit and publication records, and reserve known/maximum bytes. Stream into a scoped private temporary file on the target volume. Hash incrementally, check validator/range and content limits, sync the file before advancing a checkpoint, and release scarce resources when paused. A changed validator resets rejected bytes. Each lease has its own write path until the previous writer is known closed. Reuse a validated prefix only after that closure. An obsolete worker cannot append to a new writer's file.
2. Under the writer store verified hashes, ordered parts, intended final scoped names and publication state, then leave the DB. Use one serialized file-publication lane per affected scope, shared with its revocation/cleanup tasks. Check current lease, scope and grant when entering the lane. Atomically publish verified temp parts by guarded same-volume rename, reusing only existing equal bytes. Sync file and private target directory as supported and verify the destination. Recheck lease and grant under the writer before committing referenced blobs, ordered part rows and Ready in one transaction. If revocation wins while finalization is in progress, the DB denies Ready and cleanup on the same lane removes affected bytes. A stale worker cannot republish after cleanup. Files stay invisible to readers until readiness and authorization checks succeed.
3. On restart reconcile only unfinished publication/lease rows first. If bytes match and are authorized, continue from the verified stage and publish once. If a completed file is missing, altered or inaccessible, revert the content unit to recovery-needed, retain progress, then request redownload or user relink. Delete confirmed unreferenced stage artifacts in a bounded maintenance pass. Use generation/grant-checked file descriptors. For SAF provider files use revocable grants with deferred hash/archive validation and staged export. SAF itself supplies no universal atomic replacement guarantee.

Acceptance STORE-01 exercises two concurrent admission attempts, an obsolete lease and canceled grant before publish. STORE-02 checks fault cuts at every boundary, duplicate hash publication, file loss, full storage and DB corruption. STORE-03 covers favorite/category/revision queries and cross-edition integrity on fresh and migrated floor databases. Missing or role-inappropriate SQL features fail the build test on the floor. Benchmark U-PER-007, U-PER-011 and U-PER-014 on named devices. [Benchmarks](PERFORMANCE.md)

## Stage 05 media schema additions

Apply these additive media tables and indexes as one `media_v2` migration on the existing core store. Keep the established `work_job`, `publication`, `content_unit`, `blob` and `content_part` records. The DB is scope-local. A per-unit job holds the current lease and attempt plan, while request rows supply durable subscriptions. The current manifest represents the verified readable generation. Its replacement is staged in `publication` while the current manifest stays visible. [File and job implementation binding](MEDIA_STORAGE.md)

```sql
CREATE TABLE download_request (
  uuid BLOB PRIMARY KEY NOT NULL CHECK(length(uuid)=16),
  work_i INTEGER NOT NULL REFERENCES work,
  edition_i INTEGER NOT NULL REFERENCES edition,
  inventory_revision TEXT NOT NULL,
  selection BLOB NOT NULL, options BLOB NOT NULL, materialize_cursor BLOB,
  desired TEXT NOT NULL CHECK(desired IN ('Run','Pause','Cancel')),
  skip_policy INTEGER NOT NULL CHECK(skip_policy IN (0,1)),
  created_ms INTEGER NOT NULL, archived_ms INTEGER
);
CREATE INDEX download_request_recent ON download_request(created_ms, uuid);
CREATE TABLE download_request_item (
  request_uuid BLOB NOT NULL REFERENCES download_request ON DELETE CASCADE,
  item_order INTEGER NOT NULL CHECK(item_order>=0),
  selection_key BLOB NOT NULL,
  chapter_i INTEGER REFERENCES chapter,
  job_i INTEGER REFERENCES work_job,
  outcome TEXT CHECK(outcome IN ('Existing','Ready','Skipped','Failed','Canceled')),
  reason TEXT,
  PRIMARY KEY(request_uuid,item_order), UNIQUE(request_uuid,selection_key),
  CHECK(job_i IS NULL OR chapter_i IS NOT NULL)
);
CREATE INDEX download_item_job ON download_request_item(job_i,request_uuid,item_order);
CREATE TABLE content_manifest (
  unit_i INTEGER PRIMARY KEY REFERENCES content_unit ON DELETE CASCADE,
  generation INTEGER NOT NULL CHECK(generation>0),
  format TEXT NOT NULL,
  namespace TEXT NOT NULL, digest BLOB NOT NULL CHECK(length(digest)=32),
  required_parts INTEGER NOT NULL CHECK(required_parts>0),
  byte_count INTEGER NOT NULL CHECK(byte_count>=0),
  manifest_major INTEGER NOT NULL CHECK(manifest_major>0),
  FOREIGN KEY(namespace,digest) REFERENCES blob(namespace,digest)
);
CREATE INDEX content_ready_seek ON content_unit(chapter_i,state,origin_i,owner_key,variant);
CREATE TABLE file_reservation (
  job_i INTEGER NOT NULL REFERENCES work_job ON DELETE CASCADE,
  volume_key TEXT NOT NULL, lease_token BLOB NOT NULL,
  reserved_bytes INTEGER NOT NULL CHECK(reserved_bytes>=0),
  PRIMARY KEY(job_i,volume_key)
);
CREATE INDEX file_reservation_volume ON file_reservation(volume_key,job_i);
```

- Writer guards enforce the request edition/original work relation, snapshot membership, job type, content unit and chapter/origin equivalence, current lease, rights namespace and exact manifest-to-part set. Each `work_job.dedup_key` is the SHA-256 of the canonical scoped unit key. A duplicate subscription changes request membership only. A Ready CAS advances `content_manifest.generation`, the ordered `content_part` set and original revision together. `work_job.checkpoint` remains a typed, versioned pointer to the staged file/sidecar and verified part set. Use keyset queries and ≤40 initially visible rows. Process overdue/stale state in bounded slices ordered by the chosen scheduler lane. [Queue state machine](../../shared/contracts/DOWNLOADS.md#state-machine)
- Namespace ownership comes from capabilities and protected grants. `content_part` and `content_manifest` refer to verified file blobs; local ownership is distinct from provider account and download request identity. Point-of-open pinning, generation validation and publication/revocation order are defined in the [file binding](MEDIA_STORAGE.md#filesystem-checkpoints-and-publication).
- During a v1 migration preserve Ready associations and committed reader/library facts. Backfill a manifest in a bounded verification job where the old planned/actual bytes and order establish all requirements. Use `Needs verification`/repair when that proof is missing. Never claim new Ready until the verified new link commits. Cancel, stale `runId`, reboot, absent file, checked rollback, no-space, and opt-in file restore receive separate schema and cut fixtures.

Phase 14 binds the existing request, item, job, reservation and publication tables with versioned payloads. The exact original release and target representation remain in the item selection key after its active job link is detached on a terminal receipt. The options summary reflects durable outcomes. Current availability still resolves against the scoped manifest and rights. Ordinary `content_wake` and `content_retry_lane` rows hold scheduler metadata and source cooldowns without owning a content unit or payload lease. [Request and job receipt handling](phases/PHASE_14.md#ordered-tasks)

## Stage 06 tracking and sync schema

Apply `tracking_sync_v3` after `media_v2` using the same database writer and scope-specific DB. Existing core/library/reader tables retain IDs and facts. Install cloud, import, ordinary update and token/cursor storage only in the ordinary scope. Persistent incognito uses the track/reading pieces with no ordinary work/outbox. Ephemeral uses bounded memory adapters with no SQLite file. Layout below specifies correctness-bearing keys. Bounded linked payloads and revisions follow [sync v1](../../shared/contracts/SYNC_PROTOCOL.md), [tracking](../../shared/contracts/TRACKING_AND_UPDATES.md) and the [Android binding](TRACKING_AND_SYNC.md).

```sql
CREATE TABLE preferred_source_v3 (
  work_i INTEGER NOT NULL REFERENCES work,
  edition_key INTEGER NOT NULL CHECK(edition_key>=0),
  intent_edition_i INTEGER REFERENCES edition,
  listing_i INTEGER REFERENCES listing, stamp BLOB NOT NULL,
  PRIMARY KEY(work_i,edition_key)
);
CREATE TABLE reader_position_choice_v3 (
  edition_i INTEGER PRIMARY KEY REFERENCES edition,
  stamp BLOB NOT NULL, reset INTEGER NOT NULL CHECK(reset IN (0,1))
);
ALTER TABLE reading_event ADD COLUMN activity_chapter_i INTEGER REFERENCES chapter;
ALTER TABLE reading_event ADD COLUMN session_uuid BLOB;
ALTER TABLE reading_event ADD COLUMN span_ordinal INTEGER;
ALTER TABLE reading_event ADD COLUMN activity_class TEXT;
ALTER TABLE reading_event ADD COLUMN placement_stamp BLOB;
CREATE UNIQUE INDEX activity_session_ordinal_v3
  ON reading_event(session_uuid,span_ordinal);
CREATE TABLE active_read_v3 (
  slot INTEGER PRIMARY KEY CHECK(slot=1),
  run_uuid BLOB NOT NULL CHECK(length(run_uuid)=16),
  session_uuid BLOB NOT NULL CHECK(length(session_uuid)=16),
  chapter_i INTEGER NOT NULL REFERENCES chapter,
  generation INTEGER NOT NULL, ordinal INTEGER NOT NULL CHECK(ordinal>=0),
  started_ms INTEGER NOT NULL CHECK(started_ms>=0),
  durable_ms INTEGER NOT NULL CHECK(durable_ms>=started_ms),
  class TEXT NOT NULL CHECK(class IN ('direct','dwell'))
);
CREATE TABLE activity_mask_v3 (
  uuid BLOB PRIMARY KEY NOT NULL CHECK(length(uuid)=16),
  kind TEXT NOT NULL CHECK(kind IN ('history','statistics')),
  stamp BLOB NOT NULL, observation BLOB NOT NULL
);
CREATE TABLE stats_dirty_v3 (
  day INTEGER PRIMARY KEY, generation INTEGER NOT NULL
);
CREATE TABLE update_target_v3 (
  target_i INTEGER PRIMARY KEY, work_i INTEGER NOT NULL REFERENCES work,
  edition_i INTEGER NOT NULL REFERENCES edition,
  listing_i INTEGER NOT NULL REFERENCES listing, scope_key BLOB NOT NULL,
  generation INTEGER NOT NULL, baseline BLOB,
  retry_at_ms INTEGER NOT NULL DEFAULT 0,
  UNIQUE(work_i,edition_i,listing_i,scope_key,generation)
);
CREATE INDEX update_seek_v3 ON update_target_v3(retry_at_ms,target_i);
CREATE TABLE update_seen_v3 (
  target_i INTEGER NOT NULL REFERENCES update_target_v3 ON DELETE CASCADE,
  source_key BLOB NOT NULL, chapter_i INTEGER REFERENCES chapter,
  seen_kind INTEGER NOT NULL CHECK(seen_kind BETWEEN 0 AND 2),
  PRIMARY KEY(target_i,source_key)
);
ALTER TABLE notification_outbox ADD COLUMN eligibility_generation INTEGER;
ALTER TABLE notification_outbox ADD COLUMN episode_revision INTEGER;
CREATE TABLE sync_group_v3 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  writer BLOB NOT NULL CHECK(length(writer)=16),
  sequence INTEGER NOT NULL CHECK(sequence>0),
  command BLOB NOT NULL CHECK(length(command)=16),
  lamport INTEGER NOT NULL CHECK(lamport>0),
  chain_hash BLOB NOT NULL CHECK(length(chain_hash)=32),
  canonical_group BLOB NOT NULL CHECK(length(canonical_group)<=65536),
  state TEXT NOT NULL CHECK(state IN ('pending','sealed','confirmed','accepted','staged')),
  PRIMARY KEY(dataset,writer,sequence), UNIQUE(dataset,writer,command)
);
CREATE INDEX sync_outbox_v3 ON sync_group_v3(dataset,state,writer,sequence);
CREATE TABLE sync_frontier_v3 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  writer BLOB NOT NULL CHECK(length(writer)=16),
  covered_sequence INTEGER NOT NULL CHECK(covered_sequence>=0),
  chain_hash BLOB NOT NULL CHECK(length(chain_hash)=32),
  max_lamport INTEGER NOT NULL CHECK(max_lamport>=0),
  PRIMARY KEY(dataset,writer)
);
CREATE TABLE sync_remote_v3 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  remote_id TEXT NOT NULL, logical_key TEXT NOT NULL, revision TEXT,
  sealed_digest BLOB CHECK(sealed_digest IS NULL OR length(sealed_digest)=32),
  state TEXT NOT NULL CHECK(state IN ('indexed','verified','repair','removed','redundant')),
  PRIMARY KEY(dataset,remote_id)
);
CREATE INDEX sync_by_key_v3 ON sync_remote_v3(dataset,logical_key,state);
CREATE TABLE sync_seal_v3 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  writer BLOB NOT NULL CHECK(length(writer)=16),
  kind TEXT NOT NULL, counter INTEGER NOT NULL CHECK(counter BETWEEN 1 AND 4294967295),
  seal_id BLOB NOT NULL CHECK(length(seal_id)=16),
  digest BLOB CHECK(digest IS NULL OR length(digest)=32),
  ticket BLOB, PRIMARY KEY(dataset,writer,kind,counter)
);
CREATE TABLE cloud_attachment_v3 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  attachment BLOB NOT NULL CHECK(length(attachment)=16),
  manifest_digest BLOB CHECK(manifest_digest IS NULL OR length(manifest_digest)=32),
  index_key TEXT, consent_stamp BLOB NOT NULL, edit_stamp BLOB NOT NULL,
  PRIMARY KEY(dataset,attachment),
  CHECK((manifest_digest IS NULL)=(index_key IS NULL))
);
CREATE TABLE cloud_part_v3 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  generation BLOB NOT NULL CHECK(length(generation)=16),
  digest BLOB CHECK(digest IS NULL OR length(digest)=32),
  bytes INTEGER NOT NULL CHECK(bytes>=0), release_stamp BLOB,
  PRIMARY KEY(dataset,generation)
);
CREATE TABLE cloud_slice_v3 (
  dataset BLOB NOT NULL, generation BLOB NOT NULL,
  ordinal INTEGER NOT NULL CHECK(ordinal BETWEEN 0 AND 255),
  sealed_digest BLOB NOT NULL CHECK(length(sealed_digest)=32),
  verified_bytes INTEGER NOT NULL CHECK(verified_bytes BETWEEN 0 AND 4194304),
  ticket BLOB,
  PRIMARY KEY(dataset,generation,ordinal),
  FOREIGN KEY(dataset,generation) REFERENCES cloud_part_v3 ON DELETE CASCADE
);
CREATE TABLE cloud_attachment_part_v3 (
  dataset BLOB NOT NULL, attachment BLOB NOT NULL, part_key BLOB NOT NULL,
  generation BLOB NOT NULL,
  PRIMARY KEY(dataset,attachment,part_key),
  FOREIGN KEY(dataset,attachment) REFERENCES cloud_attachment_v3 ON DELETE CASCADE,
  FOREIGN KEY(dataset,generation) REFERENCES cloud_part_v3
);
CREATE INDEX cloud_refs_v3 ON cloud_attachment_part_v3(dataset,generation,attachment);
CREATE TABLE import_receipt_v3 (
  input_i INTEGER NOT NULL, record_key BLOB NOT NULL, origin_key BLOB NOT NULL,
  command BLOB NOT NULL REFERENCES applied_command(op_uuid),
  apply_generation INTEGER NOT NULL, inverse_receipt BLOB NOT NULL,
  PRIMARY KEY(input_i,record_key),
  FOREIGN KEY(input_i,record_key) REFERENCES migration_record(input_i,record_key)
);
CREATE INDEX import_origin_v3 ON import_receipt_v3(origin_key,apply_generation);
```

- Backfill `preferred_source_v3` work-wide key 0 from `read_preference` preserving the previously selected edition/listing and stamp. A positive `edition_key` identifies an existing compatible edition, validated via the writer with the chosen listing/work. Null listing is a stamped preference reset. From `reader_progress` backfill `reader_position_choice_v3` with reset 0 and the same stamp. A later reset records a stamped null choice while preserving the old locator as a recovery candidate. After the migration the v3 choice registers are authoritative. Core category, favorite, bookmark and read tables remain authoritative. Keep old one-work preferences as migration input only.
- Treat old `reading_event` observations as stable historic durations, with UTC placement preserved only when the new bounds and validation agree. Unknown chapter, origin class and session remain explicitly unknown. New spans require full subject, session uniqueness, positive bounded duration, verified placement or null and matching origin scope. Specified core rows do not restore an active lease on app restart. Dirty affected UTC days and rebuild their views by validated generation.
- Keep `notified_chapter` and `notification_outbox` as the local once-only receipt ledger under normal eligibility. Mirror old cursor hints into a new silent baseline plan where revision/grant comparability is incomplete. Stamp the episode and privacy gates before dispatch. Keep scoped source cursor/version and notice state as typed records. Reproject pending original IDs after identity changes.
- Keep `sync_endpoint` for the active account binding, provider cursor and checkpoint pointers, `sync_coverage` for retained immutable batches, and `sync_remote_v3` for observed provider address/version. Actual coverage is the committed `sync_frontier_v3` plus hash chain, distinct from remote cursor advancement. Use `sync_group_v3` for new transport groups. Any local legacy `sync_op` prototype data enters an authorized portable reseed based on original facts, never an inherited transport writer, nonce or ambiguous cloud receipt. Type checkpoint, pending seed/bundle, ACK and closure records over bounded keyed staging and one visible-state generation. Read authenticated key epochs before writes rather than storing keys here.
- File intent uses current generation, exact consent and opaque ticket. Internally route through the existing work/publication tables; `cloud_attachment_v3` and part/slice tables represent optional cloud readiness only. Verify latest `release_stamp` and manifest/grant in both timing directions. Per-generation terminal release cannot be cleared by stale attach. Avoid changing local Ready content in this projection. `import_receipt_v3` keys committed classification to exact staging, origin, prior values and operation receipt. Send only explicitly accepted normalized facts into the outbox. Staging and migration lookup use profile-scoped pinned map and bounded batches.

Follow STORE-01–03 for expected cut, integrity and lower-SQLite acceptance. Test both media using the additive migration plus then-current live facts. Validate keys, old-to-new projections, schema shape with foreign keys and authenticated user/lease generation checks in the writer. [Stage 06 audit](../../planning/audits/STAGE_06_TRACKING_SYNC_MIGRATION.md)

## Phase 06 Library projection v4

The core Library, progress and chapter-read facts remain authoritative. P06 adds ordered keys to the existing canonical card projection and two small shared tables for current shelf counts and local reading order. Use `library_projection_v4.sql` in the existing runner for both persisted profile types. The preferred-source, original work/edition/chapter, bookmark, grant and file relations are unchanged. SQLite stores media 1/2, category buckets 1–5 and Favorites bucket 6. A nonmember has no count entry for that bucket.

```sql
ALTER TABLE library_card ADD COLUMN indexed_v4 INTEGER NOT NULL DEFAULT 0
  CHECK(indexed_v4 IN (0,1));
ALTER TABLE library_card ADD COLUMN flags_v4 INTEGER NOT NULL DEFAULT 0
  CHECK(flags_v4 BETWEEN 0 AND 3);
ALTER TABLE library_card ADD COLUMN title_key_v4 BLOB NOT NULL DEFAULT X'';
ALTER TABLE library_card ADD COLUMN recent_key_v4 INTEGER NOT NULL DEFAULT 0
  CHECK(recent_key_v4 >= 0);
ALTER TABLE library_card ADD COLUMN category_added_v4 BLOB NOT NULL DEFAULT X'';
ALTER TABLE library_card ADD COLUMN favorite_added_v4 BLOB NOT NULL DEFAULT X'';

CREATE TABLE library_recent_v4 (
  edition_i INTEGER PRIMARY KEY REFERENCES edition,
  local_sequence INTEGER NOT NULL CHECK(local_sequence > 0)
);
CREATE TABLE library_count_v4 (
  media INTEGER NOT NULL CHECK(media IN (1,2)),
  bucket INTEGER NOT NULL CHECK(bucket BETWEEN 1 AND 6),
  flags INTEGER NOT NULL CHECK(flags BETWEEN 0 AND 3),
  total INTEGER NOT NULL CHECK(total >= 0),
  PRIMARY KEY(media, bucket, flags)
);

CREATE INDEX library_title_v4 ON library_card(media, category, flags_v4, title_key_v4, work_i)
  WHERE indexed_v4=1;
CREATE INDEX library_recent_seek_v4 ON library_card(media, category, flags_v4, recent_key_v4, work_i)
  WHERE indexed_v4=1;
CREATE INDEX library_added_v4 ON library_card(media, category, flags_v4, category_added_v4, work_i)
  WHERE indexed_v4=1;
CREATE INDEX favorite_title_v4 ON library_card(media, is_favorite, flags_v4, title_key_v4, work_i)
  WHERE indexed_v4=1;
CREATE INDEX favorite_recent_v4 ON library_card(media, is_favorite, flags_v4, recent_key_v4, work_i)
  WHERE indexed_v4=1;
CREATE INDEX favorite_added_v4 ON library_card(media, is_favorite, flags_v4, favorite_added_v4, work_i)
  WHERE indexed_v4=1;
```

- Create the new structure and `db_meta` key `library.projection.v4` in the v4 schema transaction. Its typed state is Pending with frontier or Ready, and a projection revision. A fresh empty eligible profile starts Ready. On an existing profile retain the old indexed facts/visible rows while rebuilding v4 on the existing writer at ≤200 rows or 25 ms occupancy per slice. Save the last processed local key with count and row changes. Each live fact/graph/rights commit writes the affected v4 rows and count deltas in the same transaction even during backfill. An `indexed_v4=0` previous row contributed no v4 counts. Resume or skip atomically verified rows. Publish new sort/filter and count results only after all qualifying rows are materialized and the metadata barrier commits. Carry independently safe old rows during rebuild with a local status. A later derived-repair operation uses the same consistent rebuild barrier.
- For v4, `title_key_v4` is the scoped visible display title under Phase 03 strict normalization, unsigned UTF-8 BLOB order. Keep v3 `sort_key` and existing seeks for dependency replay/recovery. `recent_key_v4` is the highest current local edition read sequence attributable to that resolved work, or 0 when absent. Allocate an increasing positive sequence in `db_meta` at `library.recent.sequence.v4` on the first qualified viewport of the active reader session, with a receipt, once per session and original edition. One updatable entry per original edition survives identity changes. Historic rows without verified local entry evidence remain unknown and do not synthesize new activity. `*_added_v4` uses the winning membership stamp encoded as eight unsigned big-endian counter bytes, then 16 writer UUID bytes and 16 operation UUID bytes. Use empty BLOB for unknown. Reading order and list controls are local only. Keep original portable stamps and original work/edition attribution.
- `flags_v4` is 1 for verified known unread, plus 2 for eligible local readiness. Only an original compatible, currently openable verified Ready rendition qualifies for bit 2. Expired access, missing storage and unverified or repair-needed bytes do not qualify. Set bit 1 for an eligible, known canonical chapter without a current winning read marker. Unknown or partial total absence stays unknown. Recompute affected flags from the owning evidence atomically on identity, chapter marker, authorization, manifest availability or relink changes. On late capability invalidation gate visible Ready immediately and invalidate the result generation until the flags/counters are refreshed. These counters are local summaries and never a substitute for point-of-open checks.
- For a shelf page use exact `indexed_v4=1`, medium, bucket admission and one exact flag per subquery. Allowed flags are 0–3 with neither filter, 1/3 for unread, 2/3 for offline and 3 for both. Choose one of the six fixed membership/sort index paths. Use the same-key ID tail followed by the next-key seek per flag, with comparison and order reversed together for descending. Keep only the leading 40 merged keys across the live shards. With ascending or descending date sorts return known keys first, then the bounded unknown partition in stable ID order for that direction. The rank/partition and stable original portable anchor go in the cursor with exact scope, graph, projection and query generation. Increment counts by the difference between old and new bucket/flag assignments in the same transaction. Read fixed count buckets and sum accepted flags to avoid scanning pages. The same two shelf title indexes serve the display-title prefix range within each admitted flag; the Phase 03 postings serve eligible aliases. Every normal, filtered and favorite query uses bounds independent of device screen recycling. [Phase 06 task and acceptance](phases/PHASE_06.md#p06-b--library-projections-sorting-filters-and-contextual-controls)
- Keep the partial predicate as the literal `indexed_v4=1`. Set it only on a materialized card with a category or favorite. For a same-key tail use `key=? AND work_i>? ORDER BY work_i` (reverse both for descending), omitting the redundant key range. If advancing to a distinct ascending key use `key>?`. For descending known keys use `key<? AND key>empty` with the corresponding zero/empty BLOB bound. The fixed unknown partition only seeks by ID. Check the old engine's actual `EXPLAIN QUERY PLAN` for each direction and stage, with no temporary sort. Reuse the Android typed cursor binding from the Phase 03 queries. If necessary complete it through the framework `SQLiteDatabase.CursorFactory` with `SQLiteQuery.bindBlob` and `bindLong` before opening the `SQLiteCursor`, retaining exact SQLite value types. Apply the same typed binding to the alias prefix/projection methods. [SQLite partial indexes](https://www.sqlite.org/partialindex.html) · [Android cursor factory](https://developer.android.com/reference/android/database/sqlite/SQLiteDatabase.CursorFactory) · [Android typed binding](https://developer.android.com/reference/android/database/sqlite/SQLiteProgram#bindBlob(int,%20byte[]))

## Phase 10 local document index v5

The local document table retains its original listing and document IDs. Apply this additive step in ordinary and persistent-private stores through the scoped runner. The ephemeral store uses bounded in-memory keys. Preserve all prior facts and content generation pointers. `title_key_v5` holds the Phase 03 normalized title key and `bucket_v5` holds the display projection `1 Available`, `2 Needs repair` or `3 Importing`. Keep the detailed access state and pending replacement independently. An eligible existing copy remains Available until revoked or removed. An eligible link is labeled source-dependent and cannot contribute a managed offline Library flag.

```sql
ALTER TABLE local_document ADD COLUMN title_key_v5 BLOB;
ALTER TABLE local_document ADD COLUMN bucket_v5 INTEGER NOT NULL DEFAULT 0
  CHECK(bucket_v5 BETWEEN 0 AND 3);
CREATE INDEX local_document_digest_v5 ON local_document(format,digest,document_i)
  WHERE digest IS NOT NULL;
CREATE INDEX local_document_title_v5 ON local_document(title_key_v5,document_i)
  WHERE title_key_v5 IS NOT NULL;
CREATE INDEX local_document_bucket_v5 ON local_document(bucket_v5,title_key_v5,document_i)
  WHERE title_key_v5 IS NOT NULL;
```

Use explicit partial predicates when seeking on the floor. An initial exact prefix seek uses the BLOB lower and successor bounds when available. For a continuation validate that the cursor key belongs to the current prefix, bucket and generation. Seek the equal title key and strict document-ID tail without repeating the prefix range in that query. Then seek the strict next key range in order, retaining only the far prefix bound for the selected direction. Bind limits up to 40. Reverse key and ID together. Announce partial results while pending rows await indexing. For duplicates use format and verified digest, then current access, identity and requested copy/link policy before selecting an existing document. Equal digest can reuse in-scope immutable objects. Media, editions, scopes and permissions retain their independent identities.

Bootstrap historical title keys and buckets from existing listing/title and current media evidence using one scoped `work_job` type for v5 repair. Keyset on `document_i`, up to 40 rows or 25 ms per slice, and atomically advance the frontier with its derived changes. New writes fill the keys atomically with their listing or state. Recheck per-document state under the writer before committing backfill. Serve indexed partial results with a recovery message while backfill runs. Point reads by known scoped IDs remain available using current access. A legacy Ready record is qualified by its existing verifiable media evidence or scheduled for affected-unit repair. Missing v5 projection entries cannot erase it.

`local_document.access_ref` contains a versioned, bounded platform binding to the scope-local managed or SAF input and its grant generation. The checked manifest owns immutable ordered selectors and digests. For a linked unit keep only its descriptor manifest as a managed blob referenced by `content_manifest`, mark `content_unit` as `Linked`, and resolve the parts from the verified selector and current SAF input. Store `required_parts` and `byte_count` for the logical linked set. Managed Ready continues to require the exact managed `content_part` set. `findReady` returns only managed Ready. The scoped local-availability port returns an explicit linked candidate. Link-to-copy replaces the state, part set and manifest in one fenced commit. Advance or invalidate the Phase 06 availability projection through its existing writer in the same logical commit, keeping category and favorite facts untouched. [Access and publication](MEDIA_STORAGE.md#descriptor-zip-and-linked-inputs)

## Phase 08 directory publication

Use an independent `noBackupFilesDir/directory-v1/` root for the single public directory namespace. Phase 02's initial directory DDL remains the base for a new disposable scratch index. After applying its schema to a fresh file, install the v2 extension below and populate from validated signed bytes. Install no v2 directory objects in a profile DB. Expected public index schema is eight tables. Use canonical original labels in the provider row, normalized unsigned label key in the companion and name/alias/token class in `directory_posting.weight`. The canonical literal URI in the companion is the action authority input after verification. Host and path in the base route row are its typed derived lookup fields, with empty values for unavailable routes with no URI. New handles are read-only after validation and publication.

```sql
CREATE TABLE directory_catalog_v2 (
  provider_id TEXT PRIMARY KEY NOT NULL REFERENCES directory_provider,
  catalog_id TEXT UNIQUE NOT NULL, label_key BLOB NOT NULL,
  selection_group INTEGER NOT NULL CHECK(selection_group BETWEEN 0 AND 8),
  home_origin TEXT NOT NULL
);
CREATE INDEX directory_label_seek_v2 ON directory_catalog_v2(label_key,provider_id);
CREATE TABLE directory_format_v2 (
  scope_id TEXT PRIMARY KEY NOT NULL REFERENCES directory_scope, format TEXT NOT NULL
);
CREATE INDEX directory_scope_dimensions_v2
  ON directory_scope(media,market,title_language,access,provider_id);
CREATE TABLE directory_action_v2 (
  route_id TEXT PRIMARY KEY NOT NULL REFERENCES directory_route,
  action_id TEXT NOT NULL, uri TEXT, edition_key TEXT,
  checked_ms INTEGER NOT NULL CHECK(checked_ms > 0),
  effective_ms INTEGER NOT NULL CHECK(effective_ms > 0),
  review_by_ms INTEGER NOT NULL CHECK(review_by_ms > checked_ms AND review_by_ms > effective_ms),
  expires_ms INTEGER CHECK(expires_ms IS NULL OR expires_ms > effective_ms),
  conditions BLOB NOT NULL
);
```

The trust ledger lives alongside the immutable snapshots, in a different SQLite file `trust.sqlite`. Initialize it only from authentic baseline policy. A separately durable public installation marker is written after the first ledger commit. If a previously provisioned ledger is missing or invalid, read verified last-checked descriptions if available and withhold action authority pending trusted recovery. A fresh data install knows the shipped policy. Keep the max verified sequence and digest independent for each artifact role. Snapshot recovery changes the active tuple without taking the high-water down.

```sql
CREATE TABLE directory_watermarks (
  role TEXT PRIMARY KEY NOT NULL CHECK(role IN ('snapshot','revocations')),
  sequence INTEGER NOT NULL CHECK(sequence > 0),
  digest BLOB NOT NULL CHECK(length(digest)=32)
);
CREATE TABLE directory_deny (
  catalog_id TEXT NOT NULL, market TEXT NOT NULL, action_id TEXT NOT NULL,
  through_epoch INTEGER NOT NULL CHECK(through_epoch > 0),
  PRIMARY KEY(catalog_id,market,action_id)
);
CREATE TABLE directory_restore (
  catalog_id TEXT NOT NULL, market TEXT NOT NULL, action_id TEXT NOT NULL,
  restore_epoch INTEGER NOT NULL CHECK(restore_epoch > 0),
  evidence_id TEXT NOT NULL, valid_from_ms INTEGER NOT NULL CHECK(valid_from_ms > 0),
  valid_until_ms INTEGER NOT NULL CHECK(valid_until_ms > valid_from_ms),
  PRIMARY KEY(catalog_id,market,action_id)
);
CREATE TABLE directory_activation (
  slot TEXT PRIMARY KEY NOT NULL CHECK(slot IN ('active','previous')),
  snapshot_sequence INTEGER NOT NULL CHECK(snapshot_sequence > 0),
  snapshot_digest BLOB NOT NULL CHECK(length(snapshot_digest)=32),
  index_digest BLOB NOT NULL CHECK(length(index_digest)=32),
  schema_generation INTEGER NOT NULL CHECK(schema_generation > 0)
);
CREATE TABLE directory_observation (
  state_id INTEGER PRIMARY KEY CHECK(state_id=1),
  time_floor_ms INTEGER NOT NULL CHECK(time_floor_ms > 0),
  generation INTEGER NOT NULL CHECK(generation > 0)
);
```

Commit authenticated denial floors, current applicable restored tuples, revocation watermark and new generation in one durable transaction. Change snapshot pointers in a later writer transaction with current revocation watermark at or above the candidate floor. Lease check and visible actions compare the latest committed generation; affected past handles are invalidated before exposing new projections. Write any advanced time floor durably before treating that time as authority. Use app-owned names `snapshots/<snapshot-sha256>/snapshot.jcs`, `snapshot.sig` and `index.sqlite`. Build the index under a host-chosen staging name, apply quick and foreign-key checks, close the DB (no live WAL sidecar), sync and verify all bytes, then publish by same-volume rename and commit the hashes/pointer. Reuse one active and one prior verified file, plus at most one staged snapshot, under the staging/free-space reserve. Reclaim only an unreferenced generation after the last read lease closes, without touching the ledger or scoped user state.

Open current signed local metadata lazily. The first directory entry stages and validates the bundled data. Healthy repeat entry opens the derived index and checks its file integrity and trusted generation. Report first bundled-index creation separately from repeat-open latency. On corrupt active index, reuse a verified still-eligible predecessor or rebuild the disposable index from trusted original bytes. An old snapshot's display rows always pass current denial and expiry checks at action use. Public file sharing between profiles never includes browsing history, region/filter/favorite preferences, session IDs or authority over a provider account. Searches and row visits create no durable public browsing record. The trusted ledger writes only public policy, publication and clock consistency state. [Phase 08 proof and recovery](phases/PHASE_08.md#verification-commands)

## Phase 15 activity projection v6

Install through the P02 writer in ordinary and persistent-private from v5. Ephemeral has no disk or version. Reuse v3's active slot, duration/original dot, masks and dirty-day keys. New active leases commit their random event UUID and exact epoch with the slot before writing the first endpoint. An optional source is tracked by the original scoped listing relation or stays absent. Deprecated prototype leases with missing v6 event/epoch evidence are discarded without inventing a span. Keep historical `reading_event` bytes, archived UTC and masks. Use v3 `stats_day` only as a migration hint. Schedule a bounded calendar/event-key inventory rebuild with `db_meta` cursor before offering a qualified aggregate. Migration adds indexes and metadata without rewriting historical duration or opening private data in the ordinary DB.

```sql
ALTER TABLE active_read_v3 ADD COLUMN event_uuid BLOB CHECK(event_uuid IS NULL OR length(event_uuid)=16);
ALTER TABLE active_read_v3 ADD COLUMN clock_epoch INTEGER CHECK(clock_epoch IS NULL OR clock_epoch>=0);
ALTER TABLE active_read_v3 ADD COLUMN source_listing_i INTEGER REFERENCES listing;
ALTER TABLE reading_event ADD COLUMN activity_source_listing_i INTEGER REFERENCES listing;
CREATE INDEX activity_day_seek_v6 ON reading_event(utc_start,uuid)
  WHERE placement_stamp IS NOT NULL;
CREATE INDEX activity_history_seek_v6 ON reading_event(utc_start,uuid);
CREATE TABLE activity_day_head_v6 (
  day INTEGER PRIMARY KEY, generation INTEGER NOT NULL CHECK(generation>0), graph_revision INTEGER NOT NULL
);
CREATE TABLE activity_day_bucket_v6 (
  day INTEGER NOT NULL, generation INTEGER NOT NULL CHECK(generation>0),
  basis INTEGER NOT NULL CHECK(basis IN (0,1,2)), origin BLOB NOT NULL,
  media INTEGER NOT NULL CHECK(media IN (0,1,2)), work_key INTEGER NOT NULL CHECK(work_key>=0),
  active_ms INTEGER NOT NULL CHECK(active_ms>=0),
  CHECK((basis=0 AND length(origin)=0) OR (basis IN (1,2) AND length(origin)=16)),
  PRIMARY KEY(day,generation,basis,origin,media,work_key)
);
CREATE INDEX activity_top_day_v6 ON activity_day_bucket_v6(day,generation,basis,origin,media,active_ms DESC,work_key);
CREATE TABLE activity_total_v6 (
  generation INTEGER NOT NULL CHECK(generation>0),
  basis INTEGER NOT NULL CHECK(basis IN (0,1,2)), origin BLOB NOT NULL,
  media INTEGER NOT NULL CHECK(media IN (0,1,2)), active_ms INTEGER NOT NULL CHECK(active_ms>=0),
  CHECK((basis=0 AND length(origin)=0) OR (basis IN (1,2) AND length(origin)=16)),
  PRIMARY KEY(generation,basis,origin,media)
);
```

- Use basis 0 for verified UTC union, 1 for full elapsed totals at the origin and 2 for separate unplaced time at the origin. Origin is a privacy-qualified writer grouping, with an empty binary key for basis 0. Old rows with no validated placement stay historically attributable. Their raw dates remain available with uncertainty. Reserve media 0/work key 0 for total rows and work key 0 with media 1/2 for subtotals. Work keys reference the current original-to-root relation at the pinned graph revision. Keep UTC boundary days fixed. Maintain origin elapsed and unplaced totals in an explicit undated partition outside UTC date filters. A date-limited view uses its verified UTC coverage and labels separately presented full origin totals. Precompute global and current day summaries so the initial screen needs a bounded read and a page.
- Reuse `utc_start`/`utc_end` and `placement_stamp` for the current verified core only on qualified v6 spans. Validate positive duration ≤120 s, original chapter/edition/work consistency, event and dot uniqueness and conservative core width at writer admission. A retraction changes the qualified span's core to null with an advanced placement stamp. Legacy UTC stays intact. Exact and observed-range masks carry a purpose, origin dot coverage and a canonical range-predicate snapshot, with explicit selected IDs as needed. Consume segmented masks only when their manifest and coverage are committed under one command receipt. Check the mask against its captured observation before assigning a new placement to a projection. UI actions never rewrite source positions.
- Rebuild a dirty day from paged eligible `reading_event` candidates with the literal partial-index predicate shown above and `utc_start >= dayStart-120000 AND utc_start < dayEnd`. Use `(utc_start,uuid)` keysets and clip to the day. Compute against the current masks, dirty generation and identity revision. Process at most 200 ordinary rows or 25 ms per writer unit. Stream ordered starts with heaps for active ends and class/UUID priority, removing expired entries. If the active set, pending buckets or outputs exceed 2,048 working entries, switch the dirty day to same-scope nonbackup staging. Write ordered day-edge and active-set scratch rows in bounded pages, index edge order `(at_ms,end_before_start,event_uuid)` and active priority `(class_rank,event_uuid)`, and key scratch by candidate generation. Bind scratch SQLite to the same application-owned writer. Defer a diskless projection that exceeds its memory cap. Sweep outside the main transaction. Stage each complete bucket set, then CAS `activity_day_head_v6` and bump ordinary or private `db_meta.activity_days_revision_v6` in one writer commit if the expected dirty and graph generations still match. Stage all-time totals from published day/undated summaries by `(basis,origin,media)` in bounded pages and CAS `db_meta.activity_total_head_v6` with the current days revision. Carry forward every untouched published day. On clear, apply the mask at read or withhold the affected partition until the new projection is published. On other changes label the prior qualified totals pending until the corresponding revision is available. Remove orphan generations lazily. Avoid a full event scan from app startup or widget work.

Bind the daily seek explicitly with `FROM reading_event INDEXED BY activity_day_seek_v6`. Match `placement_stamp IS NOT NULL` literally and filter for a qualified session and UTC range. The API-23 planner can otherwise choose the full History index and cannot prove the three-term partial predicate for the forced index. For a continuation issue the equality tail in UUID order and the later `utc_start` range in composite order, concatenated up to page size.

Compare fresh and seeded v1–v5 upgrades in both DB scopes, rollback and reopen, then rerun the reader receipt, independent mask and original Ready/fact controls. [Phase 15 verification](phases/PHASE_15.md#verification-commands)

## Phase 16 update coverage v7

Use the ordinary v3 target, seen, scheduler and notification ledgers. Install v7 only when Phase 16 is in the build. Existing persistent-private databases go through a version-only step in that graph. Ephemeral has no v7 path. Keep `update_cursor`, `update_seen_v3`, `notified_chapter` and old outbox facts as historical or dedup evidence. Treat old coverage as comparison authority only if its exact representation, grant and proof can be recovered. Otherwise stage a new silent baseline. Unknown legacy notices are consumed/suppressed without an OS alert.

```sql
CREATE TABLE update_scan_v7 (
  scan_i INTEGER PRIMARY KEY, target_i INTEGER NOT NULL REFERENCES update_target_v3,
  request_uuid BLOB NOT NULL UNIQUE CHECK(length(request_uuid)=16),
  eligibility_generation INTEGER NOT NULL, graph_revision INTEGER NOT NULL,
  prior_scan_i INTEGER REFERENCES update_scan_v7, proof BLOB NOT NULL,
  state TEXT NOT NULL CHECK(state IN ('staging','committed','abandoned'))
);
CREATE INDEX update_scan_target_v7 ON update_scan_v7(target_i,state,scan_i);
CREATE TABLE update_scan_member_v7 (
  scan_i INTEGER NOT NULL REFERENCES update_scan_v7 ON DELETE CASCADE,
  source_key BLOB NOT NULL CHECK(length(source_key) BETWEEN 1 AND 512),
  chapter_i INTEGER REFERENCES chapter, evidence_kind INTEGER NOT NULL CHECK(evidence_kind BETWEEN 0 AND 2),
  PRIMARY KEY(scan_i,source_key)
);
CREATE INDEX update_scan_chapter_v7 ON update_scan_member_v7(chapter_i,scan_i);
CREATE TABLE update_discovery_v7 (
  scan_i INTEGER NOT NULL REFERENCES update_scan_v7,
  chapter_i INTEGER NOT NULL REFERENCES chapter,
  work_i INTEGER NOT NULL REFERENCES work,
  event_key BLOB NOT NULL UNIQUE CHECK(length(event_key)=32),
  review_state INTEGER NOT NULL DEFAULT 0 CHECK(review_state IN (0,1)),
  PRIMARY KEY(scan_i,chapter_i)
);
CREATE INDEX update_discovery_work_v7 ON update_discovery_v7(work_i,review_state,scan_i,chapter_i);
CREATE INDEX update_discovery_chapter_v7 ON update_discovery_v7(chapter_i,scan_i);
```

- Bind `update_target_v3.scope_key` to exact authority/listing/account/environment, operation, representation and grant generation. The target's `generation` is the eligibility epoch. `baseline` is bounded typed v1 metadata with proof type, comparable head scan, revision/validator, durable frontier and last comparable observation. `update_scan_v7.proof` holds the staged proof with outcome, owner run and page/deadline cursor. Member kinds 0/1/2 mean unknown, explicitly unavailable and positively available. Repeated source keys must agree or invalidate the stage. An authoritative delta requires the same eligibility and committed predecessor. Limit the current baseline to eight delta stages over a complete base before starting bounded compaction. Switch the compacted proof at the same current-generation fence and preserve original discovery/receipt identity.
- Keep positive original key evidence monotone over the comparable lineage in `update_seen_v3` and consult committed scans whose seen reduction has yet to finish. Pick at most one positive event per currently equivalent chapter. Use the original work/chapter, eligibility and previous comparable frontier in a length-framed versioned 32-byte event key. Recheck exact tuple identity for equal digests. Stage in ≤40 row units. Activate one work comparison at a time. The authorized transaction rechecks current graph, membership, grant, lease and older baseline pointer, activates the scan and updates its baseline and command/output receipt. The feed and dispatch join only committed episodes to the current eligible scope and roots. If the graph changes, reproject in bounded slices and keep previous qualified evidence. Reclaim abandoned staging and superseded members after retention and positive reduction checks, keeping old original discovery evidence for dedup.
- Use a scoped `work_job` class for a target, attempt, page/deadline and fairness checkpoint plus one `update_wake` control record for both ordinary job roles and revisions. Keep the stable local notification tag/ID and episode revision in `notification_outbox`, and original per-chapter reservation in `notified_chapter`. Use bounded typed `Pending`, `Attempted`, `Posted`, `Suppressed`, `UncertainConsumed` and `Dismissed` states. Stage lengthy episode membership in ≤40 row pages before `Attempted`. After that durable barrier, count reconciliation can continue after a cut without a second audible attempt. Gate user-seen independently from OS outcome. Use the stored eligibility generation for stale cancel and do not copy posting or scheduler rows into export or private scope.

Prove seeded and fresh upgrade, old receipt retention, current/private exclusions, competing scan activation and one-attempt behavior with the actual floor dialect before the Android scheduler/device checks. [Phase 16 verification](phases/PHASE_16.md#verification-commands)

## Phase 17 migration staging and activation

Use ordinary v3 `migration_input`, `migration_record`, `import_receipt_v3` and the Phase 02 `applied_command` on v6 and on combined v7 builds. Keep `migration_input` indexed by exact digest/format/parser version. Store a bounded typed `cursor` with current input/profile/section, immutable checkpoint and run generation. Use the nonbackup P10 staging directory for authorized raw bytes only when needed. Store `migration_record.record_key` as typed discriminator plus stable binary subject key. The record key and scope identify rows across retry. Use a stable normalized origin key separately to reconcile changed backups for a verified producer profile.

| Staging record | Key and visibility |
| --- | --- |
| Decoded evidence | Tag 1, profile UUID and a length-framed hash of typed original producer identity and kind. `payload` holds the complete exact tuple, value and provenance/issue. Reject differing tuples for one digest. `status` identifies its parse/validation state. Neither scoped Library nor match index reads a decoded-only status. |
| Review row | Tag 2, profile UUID, media, the existing no-NUL normalized title sort key terminated by zero, then original title UUID. `matched_edition_i` carries the chosen original edition only after evidence. `migration_pending(input_i,status,record_key)` pages a fixed review stage with exact byte keys. `payload` keeps graph/review revision and stable child dependencies. |
| Prepared/confirmed group and parts | Tag 3 with independent review/command UUID for the header, tag 4 with that UUID, child kind and original edition/field key for the parts. Order child keys by the normal port's traversal key with stable original ID ties. Each verified row carries exact content/hash, prior field version and proposed fact or compensation. Record expected part/count and ordered hash in the sealed header. Place inverse receipt metadata on the parent and bounded inverse rows under the same keyspace. Keep the header as a target in `import_receipt_v3` with command UUID, apply generation and exact inverse reference. |
| Retained unresolved/history evidence | Tag 5 with stable verified normalized origin, independent observed mask/receipt and safe typed fields. A retained foreign history row may be displayed in the scoped P15 History query as a legacy observation. Clear History hides the observed original IDs under the owning receipt. A repeated normalized observation cannot reappear or contribute measured activity. Use only accepted `migration.unresolved` safe fields for user-retained portability. |

- For an ordinary-size review, bound all affected canonical writes, prior/inverse rows and receipt within the normal writer transaction budget. Reserve room for its facts and projections. Validate current graph, original edition, scoped authorization, identity and field stamps. Assign the confirmed command's exact original facts, apply receipt, projection/reader/library updates and optional authorized portable intent in the same commit. Source or classifier retries only recover the acknowledgment and re-read current state.
- For a large title, prepare children under a fresh group in batches ≤40, with sealed expected count/hash, normalized identity and exact observed field revisions. Bump a scoped `db_meta` work mutation sequence at ordinary child writes touching its current resolved work. Keep graph/category/position stamps separate. Before final activation reserve one `db_meta` pointer per affected original edition during preparation, with group header key and digest. Per-edition readers follow it only if the header has a committed receipt and matching generation. An older committed group can reduce in the background. A new group that needs an occupied pointer waits for reduction or receives fresh explicit review. Publication rechecks the current graph, sealed reservation/count proof, work sequence, relevant stamps and exact scope. Then the writer commits the root/category/favorite and selected locator actions and one header receipt, making the entire prepared group visible. Bound single-row payloads and commit occupancy without splitting a confirmed title's visible children. Independently reviewed units are allowed for data beyond the published archive/bundle limit, with explicit partial status.
- Serve committed but unreduced children through the existing scoped edition/history/bookmark ports, reading only the exact active header marker and its sorted typed child range from `migration_record`. Use the same stamped reducers for live writes and imported candidates and preserve greater live versions. Dependent chapter/edition evidence becomes visible through that same marker. Scope changes, unmatched-only evidence and uncommitted groups cannot be read as an active view. In bounded batches reduce children into their established tables, persist a frontier and original durable receipts and merge reads across the reduced/unreduced frontier by the normal ordered key. Clear pointers only after full reduction and a matching final projection/graph generation. A kill after activation needs only the stored pointer/receipt to serve the new eligible projection. Keep staged original IDs and still-needed inverse/recovery facts while a qualified reader, undo, archive or future authorized outbox references them. Garbage-collect abandoned/stale files via the existing journal.
- Undo emits commands against the exact post-apply stamps, with independent matching correction or per-field review on conflict. Compensation of a large group uses the same preparation, stamp and visibility protocol. Ignore removed input archive location once the sealed typed stage is durable. Compare byte-identical restaging, different bytes with proven same origin, newer local changes, graph split, a concurrent mutable input and interruption at every threshold. [Phase 17 verification](phases/PHASE_17.md#verification-commands)

## Phase 18 ordinary sync execution v8

Use the P02 writer and existing v3 `sync_group_v3`, `sync_frontier_v3`, `sync_remote_v3`, `sync_seal_v3`, `sync_coverage` and `sync_endpoint` ledgers. This additive step supplies an outgoing writer watermark and a durable ordered staging index for cursor entries, immutable intents and generation/maintenance barriers. Run the ordinary DDL after v7. Private v8 advances version only, and ephemeral has no migration or sync capability. Installing the schema starts disconnected, with no eligible outbox, vault activation, transport or startup work. Preserve v1–v7 values, including update/dispatch, original reader/Library facts and import receipts. Old prototype `sync_op` contents are archived hints. Enrollment can reconstruct current permitted facts with their original provenance through the normal ports.

```sql
CREATE TABLE sync_writer_v8 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  writer BLOB NOT NULL CHECK(length(writer)=16),
  enrollment BLOB NOT NULL CHECK(length(enrollment)=16),
  binding_generation INTEGER NOT NULL CHECK(binding_generation>0),
  allocated_end INTEGER NOT NULL CHECK(allocated_end BETWEEN 0 AND 9223372036854775806),
  allocated_hash BLOB NOT NULL CHECK(length(allocated_hash)=32),
  confirmed_end INTEGER NOT NULL CHECK(confirmed_end BETWEEN 0 AND allocated_end),
  state TEXT NOT NULL CHECK(state IN ('joining','active','fenced','retired')),
  PRIMARY KEY(dataset,writer), UNIQUE(dataset,enrollment)
);
CREATE TABLE sync_stage_v8 (
  dataset BLOB NOT NULL CHECK(length(dataset)=16),
  kind TEXT NOT NULL CHECK(kind IN ('intent','inbox','inventory','seed','bundle','checkpoint','ack','retire','close','prune','opaque','repair')),
  stage BLOB NOT NULL CHECK(length(stage)=16),
  binding_generation INTEGER NOT NULL CHECK(binding_generation>0),
  order_key INTEGER NOT NULL CHECK(order_key>=0),
  state TEXT NOT NULL CHECK(state IN ('preparing','verified','committed','blocked','retired')),
  expected_count INTEGER CHECK(expected_count IS NULL OR expected_count>=0),
  digest BLOB CHECK(digest IS NULL OR length(digest)=32),
  progress BLOB CHECK(progress IS NULL OR length(progress)<=16384),
  PRIMARY KEY(dataset,kind,stage)
);
CREATE INDEX sync_stage_order_v8 ON sync_stage_v8(dataset,kind,state,order_key,stage);
CREATE TABLE sync_stage_item_v8 (
  dataset BLOB NOT NULL, kind TEXT NOT NULL, stage BLOB NOT NULL,
  item_key BLOB NOT NULL CHECK(length(item_key) BETWEEN 1 AND 65536),
  payload BLOB NOT NULL CHECK(length(payload)<=65536),
  PRIMARY KEY(dataset,kind,stage,item_key),
  FOREIGN KEY(dataset,kind,stage) REFERENCES sync_stage_v8 ON DELETE CASCADE
);
```

| Record | Binding and resume authority |
| --- | --- |
| Active dataset | Use one ordinary `db_meta.sync_active_dataset_v8` pointer to the selected `sync_endpoint` with exact protected account/root/key references, binding generation and per-run lease. Keep local semantic Lamport and fact-dot allocation under this writer even while unpaired. Fence and rotate the transport writer on restore, rollback, clone or abandoned writer proof. A generation change closes callbacks and supersedes tickets. A repeat cannot adopt a different account/root. |
| Committed local intent | Key `intent` by the exact command UUID and order by the writer's committed local change order, independent of wall time. Commit permitted immutable facts or references to sealed prepared children with the owning `applied_command` and local visibility. Qualified small intent materialization appends a contiguous `sync_group_v3` row and consumes the exact intent in the same transaction as `allocated_end,allocated_hash`. Large intent materialization resumes at a durable child ordinal and ends in the exact `bundle.commit`. `confirmed_end` advances only over remotely confirmed contiguous ranges. Backlog/quota leaves local edits and their transport intents available. |
| Seal and spool | Reserve the next counter in `sync_seal_v3` under current writer/kind before cryptography, with a fresh seal ID. Keep the counter high-water row even if old spools are reclaimed. The app-owned file journal persists exact bounded bytes with the sealed digest and a stable placement ticket before making a range runnable. A failed barrier burns the reserved counter. A committed spool with ambiguous cloud outcome is retried verbatim under its ticket or recovered by exact verified readback. A missing ambiguous spool requires repair. Reusing the same cryptographic reservation to reconstruct bytes is forbidden. |
| Incoming group | `sync_group_v3` is the scoped apply receipt by dataset/writer/sequence and canonical digest/chain hash. Use the existing domain receipt/stamp checks for logical dedup. A transport UUID never directly indexes a different user's local applied command. Commit typed facts, dirty projections and `sync_frontier_v3` together. A staged seed/bundle part can advance transport coverage only if its bytes, key and validation context are durable and invisible to the normal ports. An exact final validated activation receipt and visible-generation marker publish the complete state after reconciliation with local work. |
| Inbox and inventory | `sync_remote_v3` holds the latest indexed provider address/version and safe disposition. An inventory stage records one entry per exact ID/version or removal until the page is accounted. Use an internal length-framed hash of the ID/version as the key and compare full tuples on equality. Commit the relevant cursor with the complete accounted page; in-progress pages, complete inventory proof and logical applied frontiers have separate markers. Stage object bytes in the scope journal and use typed `inbox`, `repair` or validated skip dispositions. Bound opaque optional operations by the wire caps and carry the canonical bytes/attribution alongside checkpoint state. |
| Seed, bundle and snapshot | `stage` is the enrollment, command or checkpoint UUID as applicable. Item keys are the canonical portable sort key or fixed big-endian ordinal plus typed item role. Use an ordered keyset by the full PK; store bounded values and keep journal references/digests for shard files. Validate expected count, hash, exact dependencies, compatible frontier and live local revisions before the visible-generation CAS. Share P17's committed-generation overlay/read-and-reduce binding through existing domain ports. Normal edits always hit the established original fact tables and take precedence by stamp. Reconcile against the previous head until bounded background reduction finishes. Keep the previous complete generation pinned through activation and reference acknowledgement. |
| Destructive maintenance | Commit exact keep-set refs, inventory generation, root/key/lease proofs, membership, older vector and scoped delete candidates ahead of any call. `ack` and `retire` retain their authenticated lineage. `prune` stages exact provider ID, expected version and authenticated digest with a per-item attempt/verified-absence result and confirming cursor. A close marker, fork, inventory uncertainty, changed guard or lost keep member stops the plan. Unknown or stale receipts never authorize a deletion. Keep applicable masks and tombstones in durable checkpoint state. |

Use exact binary bounds and checked 64-bit counters. Page the ordered stage and group indexes with the API-floor equality-tail/range pattern and small pages, closing snapshots before I/O. Bound preparation to at most 40 rows per step and the existing 25 ms/200-row writer ceiling. Each group either fits the final bounded transaction or uses a committed generation. Synthetic host DDL checks cover dialect and rollback. The Android floor, resource limits and filesystem cut behavior qualify separately. [Phase 18 verification](phases/PHASE_18.md#verification-commands)

Increment an ordinary portable revision at every applicable fact commit, including accepted remote visibility. Pin it with the checkpoint's frontier for bounded capture. Use `sync_stage_item_v8` prefixes for original-key overrides and ordered owner projection pages. Escape zero as `00 ff` and end each variable-length key component with `00 00` so byte order survives composite framing. Under the visible-generation marker, read the active candidate through the existing owner ports using their stable sort keys, suppressing overridden old rows by indexed exact origin/field key. Keep ordinary intervening edits in the normal stores, compare their original stamps on point reads and republish affected projection keys under the same writer when needed. Stage affected keys/counters and the reduced-through cursor in the same bounded write. A mutation or changed graph/revision invalidates a competing preparatory generation until reconciled. Release a superseded generation only after the exact staged-through frontier is fully reduced and available through the same ports. This preserves one read authority per current revision without holding DB read transactions across file or provider I/O.

## Phase 20 ordinary selected-file execution v9

Add an indexed lookup for verified part descriptors. Apply these statements under the P02 scoped migration transaction. Preserve existing `cloud_part_v3` rows, `release_stamp`, attachment/detach, local Ready and journal/transport facts. Old rows start with null discoverability. Only current authenticated descriptor proof and exact scoped byte evidence can populate the lookup. The migration starts with file consent off, no new job, files or network. Persistent-private v9 advances version only and ephemeral has no schema.

```sql
ALTER TABLE cloud_part_v3 ADD COLUMN lookup_key BLOB
  CHECK(lookup_key IS NULL OR length(lookup_key)=32);
ALTER TABLE cloud_part_v3 ADD COLUMN descriptor_ref BLOB
  CHECK(descriptor_ref IS NULL OR length(descriptor_ref) BETWEEN 1 AND 512);
CREATE INDEX cloud_part_lookup_v9 ON cloud_part_v3(dataset,lookup_key,generation);
```

Use `dataset,lookup_key` equality and `generation` byte-order keyset with prepare pages ≤40. Candidate rows require the exact digest/length, authorized rights class and descriptor ref verified through ordinary ports. The current decoded descriptor and live provider ID/version/content receipt qualify availability. A terminal release masks any candidate regardless of later data. Retain terminal part/attachment rows even after physical reclamation. Use `cloud_refs_v3` for reverse attachment preview and `cloud_slice_v3` for ordinal/immutable sealed hash and exact durable ticket refs. No new aggregate view scans the entire local library or provider on ordinary launch.

Reuse `work_job` typed records for `sync_file`, `sync_file_budget` and `sync_file_cleanup`. A deterministic length-framed `(dataset,job role,request or exact cleanup target UUID)` dedup key owns the existing work lease and ordered cursor. Store checked bounded `desired`/`checkpoint` records and journal refs, with control/page/placement receipts using existing `sync_remote_v3`, `sync_seal_v3` and scoped `sync_stage_v8` entries. Store any matched managed blob link through `sync_file_intent`, and effective published cloud references through `cloud_attachment_part_v3`. Store the active allocator's cap/charged high water in a dataset-qualified `db_meta` value, committing grant/settlement receipt and counter changes in the same ordinary writer step. Retain durable unsettled/settled charge references and replay by request UUID to rebuild/verify the ledger before new grants. A lost or rolled-back authority leaves new allocations held. Provider URL, auth, consent or local OS handle secrets never become portable fields. [Selected-file Android binding](TRACKING_AND_SYNC.md#phase-20-selected-file-binding)

### Phase 21 compatibility clarification (A17)

The v1 through v9 reference describes compatibility. The minimum P21 graph (08 and 15) opens v6 plus the independent directory. Exercise approvals, revocation and late writer rejection there and after v7, v8 and v9 upgrades. No P21 operation may assume sync or selected-file tables.
