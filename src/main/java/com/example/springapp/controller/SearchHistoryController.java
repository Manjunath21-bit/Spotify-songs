package com.example.springapp.controller;

import com.example.springapp.model.SearchHistory;
import com.example.springapp.service.SearchHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search-history")
public class SearchHistoryController {

    private final SearchHistoryService searchHistoryService;

    public SearchHistoryController(SearchHistoryService searchHistoryService) {
        this.searchHistoryService = searchHistoryService;
    }

    @GetMapping
    public List<SearchHistory> getAllSearchHistories() {
        return searchHistoryService.getAllSearchHistories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SearchHistory> getSearchHistoryById(@PathVariable Long id) {
        return searchHistoryService.getSearchHistoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public SearchHistory createSearchHistory(@RequestBody SearchHistory searchHistory) {
        return searchHistoryService.createSearchHistory(searchHistory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SearchHistory> updateSearchHistory(@PathVariable Long id, @RequestBody SearchHistory searchHistoryDetails) {
        try {
            return ResponseEntity.ok(searchHistoryService.updateSearchHistory(id, searchHistoryDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSearchHistory(@PathVariable Long id) {
        searchHistoryService.deleteSearchHistory(id);
        return ResponseEntity.noContent().build();
    }
}
