
package com.example.rag.chunking;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ChunkRepository {

    private final JdbcTemplate jdbcTemplate;

    public ChunkRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long save(DocumentChunk chunk) {

        String sql = """
        INSERT INTO document_chunks (
            document_id,
            chunk_index,
            content,
            token_count,
            metadata
        )
        VALUES (?, ?, ?, ?, ?)
        ON CONFLICT(document_id, chunk_index)
        DO UPDATE SET
        content = excluded.content,
        token_count = excluded.token_count,
        metadata = excluded.metadata;
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setObject(1, chunk.documentId());
            ps.setObject(2, chunk.chunkIndex());
            ps.setObject(3, chunk.content());
            ps.setObject(4, chunk.tokenCount());
            ps.setObject(5, chunk.metadata());

            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();

        if (key == null) {
            throw new IllegalStateException("Failed to generate chunk ID");
        }

        return key.longValue();
    }

    public List<DocumentChunk> findByDocumentId(
            String documentId) {

        String sql = """
            SELECT *
            FROM document_chunks
            WHERE document_id = ?
            ORDER BY chunk_index
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->

                new DocumentChunk(
                        rs.getLong("id"),
                        rs.getString("document_id"),
                        rs.getInt("chunk_index"),
                        rs.getString("content"),
                        rs.getObject("token_count", Integer.class),
                        rs.getBytes("embedding"),
                        rs.getString("embedding_model"),
                        rs.getObject(
                                "embedding_dimension",
                                Integer.class
                        ),
                        rs.getString("metadata"),
                        rs.getString("created_at")
                ),

                documentId
        );
    }
    public void deleteChunkByDocumentId(String documentId){
        String sql = """
                DELETE FROM document_chunks
                WHERE document_id= ?
                """;

        jdbcTemplate.update(sql,documentId);
    }

    public void saveChunks(String documentId,List<String> chunks){
        String sql = """
                INSERT INTO document_chunks
                (document_id,chunk_index,content)
                VALUES(?,?,?)
                """;
        List<Object[]> batchArgs = new ArrayList<>();

        for(int i=0; i< chunks.size();i++){
            batchArgs.add(new Object[]{
               documentId,
               i,
               chunks.get(i)
            });
        }
        if(!batchArgs.isEmpty()){
            jdbcTemplate.batchUpdate(sql,batchArgs);
        }
    }
}
