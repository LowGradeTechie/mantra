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
CREATE TABLE applied_command (
  op_uuid BLOB PRIMARY KEY NOT NULL CHECK(length(op_uuid)=16),
  request_digest BLOB NOT NULL, status TEXT NOT NULL, committed_ms INTEGER NOT NULL
);
