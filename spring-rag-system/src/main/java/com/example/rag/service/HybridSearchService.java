
package com.example.rag.service;

import com.example.rag.records.SearchResult;
import com.example.rag.records.HybridSearchResult;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HybridSearchService {

    private final BM25SearchService bm25SearchService;

    private final VectorSearchService vectorSearchService;

    private final RRFService rrfService;

    public HybridSearchService(
            BM25SearchService bm25SearchService,
            VectorSearchService vectorSearchService,
            RRFService rrfService) {

        this.bm25SearchService = bm25SearchService;
        this.vectorSearchService = vectorSearchService;
        this.rrfService = rrfService;
    }

    public List<HybridSearchResult> search(
            String query,
            int topK) {

        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException(
                    "Search query cannot be empty"
            );
        }

        if (topK < 1 || topK > 100) {
            throw new IllegalArgumentException(
                    "topK must be between 1 and 100"
            );
        }

        int candidateLimit = Math.max(20, topK * 4);

        // Step 1: BM25 retrieval
        List<SearchResult> bm25Results =
                bm25SearchService.search(
                        query,
                        candidateLimit
                );

        // Step 2: Vector retrieval
        List<SearchResult> vectorResults =
                vectorSearchService.search(
                        query,
                        candidateLimit
                );

        // Step 3: Reciprocal Rank Fusion
        return rrfService.fuse(
                bm25Results,
                vectorResults,
                topK
        );
    }
}
