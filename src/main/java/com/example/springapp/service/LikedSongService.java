package com.example.springapp.service;

import com.example.springapp.model.LikedSong;
import com.example.springapp.repository.LikedSongRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LikedSongService {

    private final LikedSongRepository likedSongRepository;

    public LikedSongService(LikedSongRepository likedSongRepository) {
        this.likedSongRepository = likedSongRepository;
    }

    public List<LikedSong> getAllLikedSongs() {
        return likedSongRepository.findAll();
    }

    public Optional<LikedSong> getLikedSongById(Long id) {
        return likedSongRepository.findById(id);
    }

    public LikedSong addLikedSong(LikedSong likedSong) {
        return likedSongRepository.save(likedSong);
    }

    public LikedSong updateLikedSong(Long id, LikedSong likedSongDetails) {
        return likedSongRepository.findById(id).map(likedSong -> {
            likedSong.setUserId(likedSongDetails.getUserId());
            likedSong.setSongId(likedSongDetails.getSongId());
            likedSong.setLikedAt(likedSongDetails.getLikedAt());
            return likedSongRepository.save(likedSong);
        }).orElseThrow(() -> new RuntimeException("LikedSong not found with id " + id));
    }

    public void deleteLikedSong(Long id) {
        likedSongRepository.deleteById(id);
    }
}
