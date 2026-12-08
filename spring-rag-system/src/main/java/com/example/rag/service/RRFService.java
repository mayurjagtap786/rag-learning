
package com.example.rag.service;

import com.example.rag.records.SearchResult;
import com.example.rag.records.HybridSearchResult;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RRFService {

    private static final int RRF_K = 60;

    public List<HybridSearchResult> fuse(
            List<SearchResult> bm25Results,
            List<SearchResult> vectorResults,
            int topK) {

        Map<Long, Candidate> candidates =
                new HashMap<>();

        // BM25 rankings
        for (int i = 0; i < bm25Results.size(); i++) {

            SearchResult result = bm25Results.get(i);

            Candidate candidate = candidates.computeIfAbsent(
                    result.chunkId(),
                    id -> new Candidate(result)
            );

            int rank = i + 1;

            candidate.bm25Score = result.score();

            candidate.rrfScore +=
                    1.0 / (RRF_K + rank);
        }

        // Vector rankings
        for (int i = 0; i < vectorResults.size(); i++) {

            SearchResult result = vectorResults.get(i);

            Candidate candidate = candidates.computeIfAbsent(
                    result.chunkId(),
                    id -> new Candidate(result)
            );

            int rank = i + 1;

            candidate.vectorScore = result.score();

            candidate.rrfScore +=
                    1.0 / (RRF_K + rank);
        }

        List<HybridSearchResult> finalResults =
                new ArrayList<>();

        candidates.values().stream()
                .sorted(
                    Comparator.comparingDouble(
                            (Candidate c) -> c.rrfScore
                    ).reversed()
                    .thenComparing(c -> c.result.chunkId())
                )
                .limit(topK)
                .forEach(candidate ->
                        finalResults.add(
                                new HybridSearchResult(
                                        candidate.result.chunkId(),
                                        candidate.result.documentId(),
                                        candidate.result.content(),
                                        candidate.bm25Score,
                                        candidate.vectorScore,
                                        candidate.rrfScore,
                                        finalResults.size() + 1
                                )
                        )
                );

        return finalResults;
    }

    private static class Candidate {

        private final SearchResult result;

        private double bm25Score;
        private double vectorScore;
        private double rrfScore;

        private Candidate(SearchResult result) {
            this.result = result;
        }
    }
}
