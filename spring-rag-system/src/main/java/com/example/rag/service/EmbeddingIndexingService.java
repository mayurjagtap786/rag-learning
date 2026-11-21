package com.example.rag.service;

import com.example.rag.repository.VectorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingIndexingService {

    private final EmbeddingService embeddingService;
    private final VectorRepository vectorRepository;

    public EmbeddingIndexingService(
            EmbeddingService embeddingService,
            VectorRepository vectorRepository) {

        this.embeddingService = embeddingService;
        this.vectorRepository = vectorRepository;
    }

    public int indexMissingEmbeddings() {

        List<VectorRepository.VectorRow> chunks =
                vectorRepository.findChunksWithoutEmbedding();

        int indexedCount = 0;

        for (VectorRepository.VectorRow chunk : chunks) {

            float[] embedding =
                    embeddingService.generateEmbedding(chunk.content());

            vectorRepository.saveEmbedding(
                    chunk.chunkId(),
                    embedding,
                    "text-embedding-3-small"
            );

            indexedCount++;

            System.out.println(
                    "Embedding generated for chunk ID: " + chunk.chunkId()
            );
        }

        return indexedCount;
    }
}