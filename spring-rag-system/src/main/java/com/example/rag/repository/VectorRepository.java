package com.example.rag.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class VectorRepository {

    private final JdbcTemplate jdbcTemplate;

    public VectorRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void saveEmbedding(
            Long chunkId,
            byte[] embedding,
            String model) {

        String sql = """
            UPDATE document_chunks
            SET embedding = ?,
                embedding_model = ?,
                embedding_dimension = ?
            WHERE id = ?
            """;

        int updated = jdbcTemplate.update(
                sql,
                embedding,
                model,
                embedding.length,
                chunkId
        );

        if (updated != 1) {
            throw new IllegalStateException(
                    "Chunk not found: " + chunkId
            );
        }
    }

    public List<VectorRow> findAllEmbeddings(
            String model,
            int dimensions) {

        String sql = """
            SELECT id,
                   document_id,
                   content,
                   embedding
            FROM document_chunks
            WHERE embedding IS NOT NULL
              AND embedding_model = ?
              AND embedding_dimension = ?
            """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new VectorRow(
                        rs.getLong("id"),
                        rs.getString("document_id"),
                        rs.getString("content"),
                        rs.getBytes("embedding")
                ),
                model,
                dimensions
        );
    }

    public List<VectorRow> findChunksWithoutEmbedding() {

        String sql = """
        SELECT id, document_id, content, embedding
        FROM document_chunks
        WHERE embedding IS NULL
        """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new VectorRow(
                        rs.getLong("id"),
                        rs.getString("document_id"),
                        rs.getString("content"),
                        rs.getBytes("embedding")
                )
        );
    }

    public record VectorRow(
            Long chunkId,
            String documentId,
            String content,
            byte[] embedding
    ) {}

    public record ChunkData(
            Long id,
            String content
    ) {}
}
