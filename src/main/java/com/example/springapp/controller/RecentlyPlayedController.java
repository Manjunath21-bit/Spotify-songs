package com.example.springapp.controller;

import com.example.springapp.model.RecentlyPlayed;
import com.example.springapp.service.RecentlyPlayedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recently-played")
public class RecentlyPlayedController {

    private final RecentlyPlayedService recentlyPlayedService;

    public RecentlyPlayedController(RecentlyPlayedService recentlyPlayedService) {
        this.recentlyPlayedService = recentlyPlayedService;
    }

    @GetMapping
    public List<RecentlyPlayed> getAllRecentlyPlayed() {
        return recentlyPlayedService.getAllRecentlyPlayed();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecentlyPlayed> getRecentlyPlayedById(@PathVariable Long id) {
        return recentlyPlayedService.getRecentlyPlayedById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RecentlyPlayed addRecentlyPlayed(@RequestBody RecentlyPlayed recentlyPlayed) {
        return recentlyPlayedService.addRecentlyPlayed(recentlyPlayed);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecentlyPlayed> updateRecentlyPlayed(@PathVariable Long id, @RequestBody RecentlyPlayed recentlyPlayedDetails) {
        try {
            return ResponseEntity.ok(recentlyPlayedService.updateRecentlyPlayed(id, recentlyPlayedDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecentlyPlayed(@PathVariable Long id) {
        recentlyPlayedService.deleteRecentlyPlayed(id);
        return ResponseEntity.noContent().build();
    }
}
