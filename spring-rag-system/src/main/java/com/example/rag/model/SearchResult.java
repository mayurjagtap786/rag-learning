
package com.example.rag.model;

public record SearchResult(

        Long chunkId,

        String documentId,

        String content,

        double score,

        int rank

) {}
