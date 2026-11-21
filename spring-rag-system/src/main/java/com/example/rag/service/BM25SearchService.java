
package com.example.rag.service;

import com.example.rag.model.SearchResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class BM25SearchService {

    private final JdbcTemplate jdbcTemplate;

    public BM25SearchService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<SearchResult> search(
            String userQuery,
            int topK) {

        String ftsQuery = buildFtsQuery(userQuery);

        if (ftsQuery.isBlank()) {
            return List.of();
        }

        String sql = """
            SELECT
                CAST(chunk_id AS INTEGER) AS chunk_id,
                document_id,
                content,
                bm25(documents_fts) AS score
            FROM documents_fts
            WHERE documents_fts MATCH ?
            ORDER BY score ASC
            LIMIT ?
            """;

        List<SearchResult> rows = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new SearchResult(
                        rs.getLong("chunk_id"),
                        rs.getString("document_id"),
                        rs.getString("content"),
                        rs.getDouble("score"),
                        rowNum + 1
                ),
                ftsQuery,
                topK
        );

        return rows;
    }

    private String buildFtsQuery(String query) {

        Set<String> terms = new LinkedHashSet<>();

        for (String token : query.toLowerCase()
                .split("[^\\p{L}\\p{N}_]+")) {

            if (token.length() > 1) {
                terms.add(token);
            }
        }

        return String.join(" OR ", terms);
    }
}
