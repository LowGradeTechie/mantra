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
