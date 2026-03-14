package com.example.springapp.controller;

import com.example.springapp.model.Song;
import com.example.springapp.service.SongService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin(origins = "*")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    // CREATE
    @PostMapping
    public Song createSong(@RequestBody Song song) {
        return songService.createSong(song);
    }

    // READ - all
    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }

    // READ - by ID
    @GetMapping("/{id}")
    public Song getSongById(@PathVariable Long id) {
        return songService.getSongById(id)
                .orElseThrow(() -> new RuntimeException("Song not found with id " + id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public Song updateSong(@PathVariable Long id, @RequestBody Song songDetails) {
        return songService.updateSong(id, songDetails);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteSong(@PathVariable Long id) {
        songService.deleteSong(id);
    }

    // LIKE
    @PostMapping("/{id}/like")
    public void likeSong(@PathVariable("id") Long songId, @RequestParam("userId") Long userId) {
        songService.likeSong(songId, userId);
    }

    // UNLIKE
    @DeleteMapping("/{id}/like")
    public void unlikeSong(@PathVariable("id") Long songId, @RequestParam("userId") Long userId) {
        songService.unlikeSong(songId, userId);
    }
}
