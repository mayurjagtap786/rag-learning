CREATE TABLE IF NOT EXISTS documents (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  document_id TEXT NOT NULL UNIQUE, --Business-level unique ID
  description TEXT,                 --Document description
  mime_type TEXT,                   --Markdown, XSD, JSON etc.
  content TEXT,                     --Complete original content
  checksum TEXT NOT NULL,           --Detect document changes
  version INTEGER NOT NULL DEFAULT 1, --Document version
  created_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP, -- Creation timestamp
  updated_at TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP -- Last update
)@@

CREATE TABLE IF NOT EXISTS document_chunks (
 id INTEGER PRIMARY KEY AUTOINCREMENT,
 document_id TEXT NOT NULL,
 chunk_index INTEGER NOT NULL,
 content TEXT NOT NULL,
 embedding BLOB,
 embedding_model TEXT,
 embedding_dimension INTEGER,
 token_count INTEGER,
 metadata TEXT,
 created_at TEXT DEFAULT CURRENT_TIMESTAMP,

 UNIQUE(document_id, chunk_index),
 FOREIGN KEY(document_id)
    REFERENCES documents(document_id)
    ON DELETE CASCADE
)@@

-- ==========================================
-- 3. INDEXES
-- ==========================================

CREATE INDEX IF NOT EXISTS idx_chunks_document_id
    ON document_chunks(document_id)@@

CREATE INDEX IF NOT EXISTS idx_chunks_embedding_model
    ON document_chunks(embedding_model)@@

-- ==========================================
-- 4. FULL TEXT SEARCH
-- ==========================================
CREATE VIRTUAL TABLE IF NOT EXISTS documents_fts
USING fts5(
    chunk_id UNINDEXED,
    document_id UNINDEXED,
    content,
    tokenize = 'unicode61'
)@@

-- ==========================================
-- 5. FTS INSERT TRIGGER
-- ==========================================

CREATE TRIGGER IF NOT EXISTS chunks_ai
AFTER INSERT ON document_chunks
BEGIN
INSERT INTO documents_fts(
    rowid,
    chunk_id,
    document_id,
    content
)
VALUES (
           NEW.id,
           NEW.id,
           NEW.document_id,
           NEW.content
       );
END@@


-- ==========================================
-- 6. FTS UPDATE TRIGGER
-- ==========================================

CREATE TRIGGER IF NOT EXISTS chunks_au
AFTER UPDATE ON document_chunks
BEGIN

DELETE FROM documents_fts
WHERE rowid = OLD.id;

INSERT INTO documents_fts(
    rowid,
    chunk_id,
    document_id,
    content
)
VALUES (
           NEW.id,
           NEW.id,
           NEW.document_id,
           NEW.content
       );

END@@


-- ==========================================
-- 7. FTS DELETE TRIGGER
-- ==========================================

CREATE TRIGGER IF NOT EXISTS chunks_ad
AFTER DELETE ON document_chunks
BEGIN

DELETE FROM documents_fts
WHERE rowid = OLD.id;

END@@