package com.example.springapp.service;

import com.example.springapp.model.RecentlyPlayed;
import com.example.springapp.repository.RecentlyPlayedRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecentlyPlayedService {

    private final RecentlyPlayedRepository recentlyPlayedRepository;

    public RecentlyPlayedService(RecentlyPlayedRepository recentlyPlayedRepository) {
        this.recentlyPlayedRepository = recentlyPlayedRepository;
    }

    public List<RecentlyPlayed> getAllRecentlyPlayed() {
        return recentlyPlayedRepository.findAll();
    }

    public Optional<RecentlyPlayed> getRecentlyPlayedById(Long id) {
        return recentlyPlayedRepository.findById(id);
    }

    public RecentlyPlayed addRecentlyPlayed(RecentlyPlayed recentlyPlayed) {
        return recentlyPlayedRepository.save(recentlyPlayed);
    }

    public RecentlyPlayed updateRecentlyPlayed(Long id, RecentlyPlayed recentlyPlayedDetails) {
        return recentlyPlayedRepository.findById(id).map(rp -> {
            rp.setUserId(recentlyPlayedDetails.getUserId());
            rp.setSongId(recentlyPlayedDetails.getSongId());
            rp.setPlayedAt(recentlyPlayedDetails.getPlayedAt());
            return recentlyPlayedRepository.save(rp);
        }).orElseThrow(() -> new RuntimeException("RecentlyPlayed not found with id " + id));
    }

    public void deleteRecentlyPlayed(Long id) {
        recentlyPlayedRepository.deleteById(id);
    }
}
