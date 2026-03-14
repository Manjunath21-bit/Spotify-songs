package com.example.springapp.service;

import com.example.springapp.model.SearchHistory;
import com.example.springapp.repository.SearchHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SearchHistoryService {

    private final SearchHistoryRepository searchHistoryRepository;

    public SearchHistoryService(SearchHistoryRepository searchHistoryRepository) {
        this.searchHistoryRepository = searchHistoryRepository;
    }

    public List<SearchHistory> getAllSearchHistories() {
        return searchHistoryRepository.findAll();
    }

    public Optional<SearchHistory> getSearchHistoryById(Long id) {
        return searchHistoryRepository.findById(id);
    }

    public SearchHistory createSearchHistory(SearchHistory searchHistory) {
        return searchHistoryRepository.save(searchHistory);
    }

    public SearchHistory updateSearchHistory(Long id, SearchHistory searchHistoryDetails) {
        return searchHistoryRepository.findById(id).map(searchHistory -> {
            searchHistory.setUserId(searchHistoryDetails.getUserId());
            searchHistory.setQuery(searchHistoryDetails.getQuery());
            searchHistory.setTimestamp(searchHistoryDetails.getTimestamp());
            return searchHistoryRepository.save(searchHistory);
        }).orElseThrow(() -> new RuntimeException("SearchHistory not found with id " + id));
    }

    public void deleteSearchHistory(Long id) {
        searchHistoryRepository.deleteById(id);
    }
}
