CREATE TABLE IF NOT EXISTS prospective (
  operation BLOB NOT NULL, base_revision INTEGER NOT NULL, digest BLOB NOT NULL,
  epoch INTEGER NOT NULL, frontier INTEGER NOT NULL, subject BLOB NOT NULL,
  root BLOB NOT NULL, PRIMARY KEY(operation,frontier)
);
