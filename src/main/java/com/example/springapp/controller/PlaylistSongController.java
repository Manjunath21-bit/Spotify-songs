package com.example.springapp.controller;

import com.example.springapp.model.PlaylistSong;
import com.example.springapp.model.PlaylistSongId;
import com.example.springapp.repository.PlaylistSongRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlist-songs")
public class PlaylistSongController {

    private final PlaylistSongRepository repository;

    public PlaylistSongController(PlaylistSongRepository repository) {
        this.repository = repository;
    }

    // ✅ Get all playlist-song mappings
    @GetMapping
    public List<PlaylistSong> getAll() {
        return repository.findAll();
    }

    // ✅ Create a new playlist-song mapping
    @PostMapping
    public PlaylistSong create(@RequestBody PlaylistSong song) {
        return repository.save(song);
    }

    // ✅ Update an existing playlist-song mapping
    @PutMapping
    public ResponseEntity<PlaylistSong> update(@RequestBody PlaylistSong song) {
        if (!repository.existsById(song.getId())) {
            return ResponseEntity.notFound().build();
        }
        PlaylistSong updated = repository.save(song);
        return ResponseEntity.ok(updated);
    }

    // ✅ Delete a mapping by composite ID
    @DeleteMapping("/{playlistId}/{songId}")
    public ResponseEntity<Void> delete(@PathVariable Long playlistId, @PathVariable Long songId) {
        PlaylistSongId id = new PlaylistSongId(playlistId, songId);
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
