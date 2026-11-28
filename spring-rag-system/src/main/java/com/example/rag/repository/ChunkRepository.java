
package com.example.rag.repository;

import com.example.rag.entity.DocumentChunk;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ChunkRepository {

    private final JdbcTemplate jdbcTemplate;

    public ChunkRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(DocumentChunk chunk) {

        String sql = """
            INSERT INTO document_chunks (
                document_id,
                chunk_index,
                content,
                token_count,
                embedding,
                embedding_model,
                embedding_dimension,
                metadata
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        jdbcTemplate.update(
                sql,
                chunk.documentId(),
                chunk.chunkIndex(),
                chunk.content(),
                chunk.tokenCount(),
                chunk.embedding(),
                chunk.embeddingModel(),
                chunk.embeddingDimension(),
                chunk.metadata()
        );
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
