package com.example.springapp.service;

import com.example.springapp.model.Artist;
import com.example.springapp.repository.ArtistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;

    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }

    public Optional<Artist> getArtistById(Long id) {
        return artistRepository.findById(id);
    }

    public Artist createArtist(Artist artist) {
        return artistRepository.save(artist);
    }

    public Artist updateArtist(Long id, Artist artistDetails) {
        return artistRepository.findById(id).map(artist -> {
            artist.setName(artistDetails.getName());
            artist.setBio(artistDetails.getBio());
            artist.setGenre(artistDetails.getGenre());
            artist.setCountry(artistDetails.getCountry());
            artist.setImage(artistDetails.getImage());
            return artistRepository.save(artist);
        }).orElseThrow(() -> new RuntimeException("Artist not found with id " + id));
    }

    public void deleteArtist(Long id) {
        artistRepository.deleteById(id);
    }
}
