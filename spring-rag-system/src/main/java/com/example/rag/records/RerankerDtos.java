package com.example.rag.records;

import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

public class RerankerDtos {

    // OpenAI API Request DTO
    public record ResponsesRequest(
            String model,
            List<Message> input,
            TextConfig text
    ) {}

    public record Message(
            String role,
            String content
    ) {}

    public record TextConfig(
            JsonNode format
    ) {}

    // Reranker Response DTO
    public record RerankerResult(
            Long chunkId,
            double relevanceScore
    ) {}

    public record RerankerResponse(
            List<RerankerResult> results
    ) {}
}