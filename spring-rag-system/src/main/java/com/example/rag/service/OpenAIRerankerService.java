package com.example.rag.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OpenAIRerankerService {

    private final RestClient restClient;
    private final String model;

    public OpenAIRerankerService(@Value("${rag.reranker.api.key}")String apiKey,
                                 @Value("${rag.reranker.model}") String model){

        this.model = model;
        this.restClient = RestClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .defaultHeader("Authrorization",
                        "Bearer "+ apiKey
                )
                .defaultHeader("Content-Type",
                        MediaType.APPLICATION_JSON_VALUE
                )
                .build();

    }
}
