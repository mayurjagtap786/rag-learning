package com.example.rag.model;

public record Chunk(
        String documentId,
        int chunkIndex,
        String heading,
        String content) {}
