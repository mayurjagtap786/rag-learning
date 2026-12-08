
package com.example.rag.service;

import com.example.rag.records.SearchResult;
import com.example.rag.repository.VectorRepository;
import com.example.rag.repository.VectorRepository.VectorRow;
import com.example.rag.utils.VectorUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class VectorSearchService {

    private final VectorRepository repository;
    private final EmbeddingService embeddingService;

    public VectorSearchService(
            VectorRepository repository,
            EmbeddingService embeddingService) {

        this.repository = repository;
        this.embeddingService = embeddingService;
    }

    public List<SearchResult> search(
            String query,
            int topK) {

        float[] queryVector =
                embeddingService.generateEmbedding(query);

        List<VectorRow> rows =
                repository.findAllEmbeddings(
                        embeddingService.getModel(),
                        embeddingService.getDimensions()
                );

        List<SearchResult> results = new ArrayList<>();

        for (VectorRow row : rows) {

            float[] documentVector =
                    VectorUtils.fromBlob(row.embedding());

            double similarity =
                    VectorUtils.cosineSimilarity(
                            queryVector,
                            documentVector
                    );

            results.add(
                    new SearchResult(
                            row.chunkId(),
                            row.documentId(),
                            row.content(),
                            similarity,
                            0
                    )
            );
        }

        results.sort(
                Comparator.comparingDouble(
                        SearchResult::score
                ).reversed()
        );

        List<SearchResult> ranked = new ArrayList<>();

        for (int i = 0; i < Math.min(topK, results.size()); i++) {

            SearchResult result = results.get(i);

            ranked.add(
                    new SearchResult(
                            result.chunkId(),
                            result.documentId(),
                            result.content(),
                            result.score(),
                            i + 1
                    )
            );
        }

        return ranked;
    }
}
