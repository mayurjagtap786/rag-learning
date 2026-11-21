
package com.example.rag.model;

public record HybridSearchResult(

        Long chunkId,

        String documentId,

        String content,

        double bm25Score,

        double vectorScore,

        double rrfScore,

        int finalRank

) {}
