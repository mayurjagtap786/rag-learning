package com.example.rag.chunking;

public record Chunk(
        String documentId,
        int chunkIndex,
        String heading,
        String content) {}
