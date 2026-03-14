package com.example.springapp.controller;

import com.example.springapp.model.LikedSong;
import com.example.springapp.service.LikedSongService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/liked-songs")
public class LikedSongController {

    private final LikedSongService likedSongService;

    public LikedSongController(LikedSongService likedSongService) {
        this.likedSongService = likedSongService;
    }

    @GetMapping
    public List<LikedSong> getAllLikedSongs() {
        return likedSongService.getAllLikedSongs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LikedSong> getLikedSongById(@PathVariable Long id) {
        return likedSongService.getLikedSongById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public LikedSong addLikedSong(@RequestBody LikedSong likedSong) {
        return likedSongService.addLikedSong(likedSong);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LikedSong> updateLikedSong(@PathVariable Long id, @RequestBody LikedSong likedSongDetails) {
        try {
            return ResponseEntity.ok(likedSongService.updateLikedSong(id, likedSongDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLikedSong(@PathVariable Long id) {
        likedSongService.deleteLikedSong(id);
        return ResponseEntity.noContent().build();
    }
}
