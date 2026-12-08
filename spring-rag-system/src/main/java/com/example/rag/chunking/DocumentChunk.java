
package com.example.rag.chunking;

public record DocumentChunk(
        Long id,
        String documentId,
        Integer chunkIndex,
        String content,
        Integer tokenCount,
        byte[] embedding,
        String embeddingModel,
        Integer embeddingDimension,
        String metadata,
        String createdAt
) {}
