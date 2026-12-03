package com.example.rag.service;

import com.example.rag.embedding.EmbeddingUtils;
import com.example.rag.repository.VectorRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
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

            float[] vector = embeddingService.generateEmbedding(chunk.content());

            System.out.println("Embeddings ::"+ Arrays.toString(vector));

            byte[] embeddingBytes = EmbeddingUtils.toBytes(vector);

            System.out.println("Embedding Bytes ::"+ Arrays.toString(embeddingBytes));

            vectorRepository.saveEmbedding(
                    chunk.chunkId(),
                    embeddingBytes,
                    "text-embedding-3-small",
                    vector.length
            );

            indexedCount++;

            System.out.println(
                    "Embedding generated for chunk ID: " + chunk.chunkId()
            );
        }

        return indexedCount;
    }
}