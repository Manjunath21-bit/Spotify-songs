package com.example.springapp.service;

import com.example.springapp.model.Album;
import com.example.springapp.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    public List<Album> getAllAlbums() {
        return albumRepository.findAll();
    }

    public Optional<Album> getAlbumById(Long id) {
        return albumRepository.findById(id);
    }

    public Album createAlbum(Album album) {
        return albumRepository.save(album);
    }

    public Album updateAlbum(Long id, Album albumDetails) {
        return albumRepository.findById(id).map(album -> {
            album.setTitle(albumDetails.getTitle());
            album.setReleaseDate(albumDetails.getReleaseDate());
            album.setCoverImage(albumDetails.getCoverImage());
            album.setArtist(albumDetails.getArtist());
            // Update new fields
            album.setGenre(albumDetails.getGenre());
            album.setImage(albumDetails.getImage());
            album.setTrackCount(albumDetails.getTrackCount());
            album.setDuration(albumDetails.getDuration());
            album.setTotalPlays(albumDetails.getTotalPlays());
            album.setStatus(albumDetails.getStatus());
            return albumRepository.save(album);
        }).orElseThrow(() -> new RuntimeException("Album not found with id " + id));
    }

    public void deleteAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}
