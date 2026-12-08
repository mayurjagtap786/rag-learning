
package com.example.rag.controller;

import com.example.rag.records.HybridSearchResult;
import com.example.rag.service.HybridSearchService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
public class HybridSearchController {

    private final HybridSearchService searchService;

    public HybridSearchController(
            HybridSearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping("/hybrid")
    public List<HybridSearchResult> hybridSearch(
            @Valid @RequestBody SearchRequest request) {

        return searchService.search(
                request.query(),
                request.topK()
        );
    }

    public record SearchRequest(

            @NotBlank
            String query,

            @Min(1)
            @Max(100)
            int topK

    ) {}
}
