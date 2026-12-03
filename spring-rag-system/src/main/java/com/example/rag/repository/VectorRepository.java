package com.example.rag.repository;

import com.example.rag.entity.DocumentChunk;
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
            String model,
            int dimensions) {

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
                dimensions,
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

    public List<DocumentChunk> findAllWithEmbeddings() {

        String sql = """
        SELECT
            id,
            document_id,
            chunk_index,
            content,
            token_count,
            embedding,
            embedding_model,
            embedding_dimension,
            metadata,
            created_at
        FROM document_chunks
        WHERE embedding IS NOT NULL
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            return new DocumentChunk(
                    rs.getLong("id"),
                    rs.getString("document_id"),
                    rs.getInt("chunk_index"),
                    rs.getString("content"),
                    rs.getInt("token_count"),
                    rs.getBytes("embedding"),
                    rs.getString("embedding_model"),
                    rs.getInt("embedding_dimension"),
                    rs.getString("metadata"),
                    rs.getString("created_at")
            );
        });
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
