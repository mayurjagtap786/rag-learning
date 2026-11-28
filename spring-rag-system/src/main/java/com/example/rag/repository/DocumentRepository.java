
package com.example.rag.repository;

import com.example.rag.entity.Document;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class DocumentRepository {

    private final JdbcTemplate jdbcTemplate;

    public DocumentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Document> rowMapper =
            (rs, rowNum) -> new Document(
                    rs.getLong("id"),
                    rs.getString("document_id"),
                    rs.getString("description"),
                    rs.getString("mime_type"),
                    rs.getString("content"),
                    rs.getString("checksum"),
                    rs.getInt("version"),
                    rs.getString("created_at"),
                    rs.getString("updated_at")
            );

    public void save(Document document) {

        String sql = """
            INSERT INTO documents (
                document_id,
                description,
                mime_type,
                content,
                checksum
            )
            VALUES (?, ?, ?, ?, ?)
            ON CONFLICT(document_id)
            DO UPDATE SET 
                description = excluded.description,
                mime_type = excluded.mime_type,
                content = excluded.content
            """;

        jdbcTemplate.update(
                sql,
                document.documentId(),
                document.description(),
                document.mimeType(),
                document.content(),
                document.checksum()
        );
    }

    public Optional<Document> findByDocumentId(
            String documentId) {

        String sql = """
            SELECT *
            FROM documents
            WHERE document_id = ?
            """;

        return jdbcTemplate.query(
                sql,
                rowMapper,
                documentId
        ).stream().findFirst();
    }

    public boolean existsByDocumentId(String documentId) {

        Integer count = jdbcTemplate.queryForObject(
                """
                SELECT COUNT(*)
                FROM documents
                WHERE document_id = ?
                """,
                Integer.class,
                documentId
        );

        return count != null && count > 0;
    }
}
