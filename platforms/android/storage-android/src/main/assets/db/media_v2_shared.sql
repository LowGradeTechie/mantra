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
