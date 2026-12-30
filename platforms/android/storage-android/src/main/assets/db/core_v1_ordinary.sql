CREATE TABLE sync_file_intent (
  dataset BLOB NOT NULL, namespace TEXT NOT NULL, digest BLOB NOT NULL,
  consent_stamp BLOB NOT NULL, checkpoint BLOB, state TEXT NOT NULL,
  PRIMARY KEY(dataset, namespace, digest),
  FOREIGN KEY(namespace, digest) REFERENCES blob(namespace, digest)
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
