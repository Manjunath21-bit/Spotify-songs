package com.example.springapp.service;

import com.example.springapp.model.Playlist;
import com.example.springapp.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;

    public PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    public List<Playlist> getAllPlaylists() {
        return playlistRepository.findAll();
    }

    public Optional<Playlist> getPlaylistById(Long id) {
        return playlistRepository.findById(id);
    }

    public Playlist createPlaylist(Playlist playlist) {
        return playlistRepository.save(playlist);
    }

    public Playlist updatePlaylist(Long id, Playlist playlistDetails) {
        return playlistRepository.findById(id).map(playlist -> {
            playlist.setUserId(playlistDetails.getUserId());
            playlist.setName(playlistDetails.getName());
            playlist.setDescription(playlistDetails.getDescription());
            playlist.setPublic(playlistDetails.isPublic());
            return playlistRepository.save(playlist);
        }).orElseThrow(() -> new RuntimeException("Playlist not found with id " + id));
    }

    public void deletePlaylist(Long id) {
        playlistRepository.deleteById(id);
    }
}
