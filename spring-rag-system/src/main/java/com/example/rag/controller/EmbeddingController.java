package com.example.rag.controller;

import com.example.rag.chunking.DocumentChunk;
import com.example.rag.service.EmbeddingIndexingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/embeddings")
public class EmbeddingController {

    private final EmbeddingIndexingService indexingService;

    public EmbeddingController(
            EmbeddingIndexingService indexingService) {
        this.indexingService = indexingService;
    }

    @PostMapping("/index")
    public String indexEmbeddings() {
        int count = indexingService.indexMissingEmbeddings();
        return count + " embeddings generated successfully";
    }

//    @GetMapping("/retrive")
//    public List<DocumentChunk> retrieDocumentChunk(){
//
//
//    }


}