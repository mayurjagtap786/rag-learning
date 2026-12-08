
package com.example.rag.records;

public record SearchResult(

        Long chunkId,
        String documentId,
        String content,
        double score,
        int rank

) {}
