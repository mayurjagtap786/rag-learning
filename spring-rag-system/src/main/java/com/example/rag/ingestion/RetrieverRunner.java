package com.example.rag.ingestion;


import com.example.rag.records.HybridSearchResult;
import com.example.rag.records.ReRankerResponse;
import com.example.rag.records.RerankerDtos;
import com.example.rag.records.SearchResult;
import com.example.rag.service.BM25SearchService;
import com.example.rag.service.HybridSearchService;
import com.example.rag.service.OpenAIRerankerService;
import com.example.rag.service.VectorSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RetrieverRunner implements CommandLineRunner {

    @Autowired
    private VectorSearchService vectorSearchService;

    @Autowired
    private BM25SearchService bm25SearchService;

    @Autowired
    private HybridSearchService hybridSearchService;

    @Autowired
    private OpenAIRerankerService openAIRerankerService;

    @Override
    public void run(String... args) throws Exception {

        System.out.println("RetrieverRunner running");
            String query = "When customer will get full refund?";
            List<SearchResult> results =
                    vectorSearchService.search(query, 3);
        System.out.println("User Query:"+ query);
        System.out.println("----------------- Vector Search Result ------------------------");
            for (SearchResult result : results) {
                System.out.println("Rank: " + result.rank());
                System.out.println("Content: " + result.content());
                System.out.println("Score: " + result.score());
                System.out.println("----------------------");
            }

        System.out.println("----------------- BM25 Search Result ------------------------");
            List<SearchResult> bm25SearchResult = bm25SearchService.search(query,3);

        for (SearchResult result : bm25SearchResult) {
            System.out.println("Rank: " + result.rank());
            System.out.println("Content: " + result.content());
            System.out.println("Score: " + result.score());
            System.out.println("----------------------");
        }

        System.out.println("----------------Hybrid Search -------------------");

        List<HybridSearchResult> hybridSearchResults = hybridSearchService.search(query,3);
        for(HybridSearchResult hybridSearchResult : hybridSearchResults){

            System.out.println("ChunkID :" +hybridSearchResult.chunkId());
            System.out.println("Content : "+hybridSearchResult.content());
            System.out.println("BM25 Score : "+hybridSearchResult.bm25Score());
            System.out.println("Vector Score:"+ hybridSearchResult.vectorScore());
            System.out.println("RRF Score:"+ hybridSearchResult.rrfScore());
            System.out.println("Final Rank:"+ hybridSearchResult.finalRank());

            System.out.println("-------------------------------------------------");

        }

        // ReRanker
        List<SearchResult> reRankerSearchResult = openAIRerankerService.rerank(query,hybridSearchResults,3);
        System.out.println(reRankerSearchResult);

    }



}
