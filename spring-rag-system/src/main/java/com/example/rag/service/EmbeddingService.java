
package com.example.rag.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Map;
import java.util.List;

@Service
public class EmbeddingService {

    private final RestClient restClient;
    private final String model;
    private final int dimensions;

    public EmbeddingService(
            @Value("${rag.embedding.api-key}") String apiKey,
            @Value("${rag.embedding.model}") String model,
            @Value("${rag.embedding.dimensions}") int dimensions) {

        this.model = model;
        this.dimensions = dimensions;
        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader(
                        "Authorization",
                        "Bearer " + apiKey
                )
                .defaultHeader(
                        "Content-Type",
                        MediaType.APPLICATION_JSON_VALUE
                )
                .build();
    }

    public float[] generateEmbedding(String text) {

        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(
                    "Embedding input cannot be empty"
            );
        }

        Map<String, Object> request = Map.of(
                "model", model,
                "input", text,
                "dimensions", dimensions,
                "encoding_format", "float"
        );

        try {
            Map<?, ?> response = restClient.post()
                    .uri("/embeddings")
                    .body(request)
                    .retrieve()
                    .body(Map.class);

            if (response == null) {
                throw new IllegalStateException(
                        "Empty embedding response"
                );
            }

            List<?> data = (List<?>) response.get("data");

            if (data == null || data.isEmpty()) {
                throw new IllegalStateException(
                        "Embedding data missing"
                );
            }

            Map<?, ?> first = (Map<?, ?>) data.get(0);

            List<?> values = (List<?>) first.get("embedding");

            if (values == null || values.size() != dimensions) {
                throw new IllegalStateException(
                        "Unexpected embedding dimensions"
                );
            }

            float[] vector = new float[values.size()];

            for (int i = 0; i < values.size(); i++) {
                vector[i] = ((Number) values.get(i)).floatValue();
            }

            return vector;

        } catch (RestClientException ex) {
            throw new IllegalStateException(
                    "Embedding API request failed",
                    ex
            );
        }
    }

    public String getModel() {
        return model;
    }

    public int getDimensions() {
        return dimensions;
    }
}
