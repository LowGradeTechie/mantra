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
