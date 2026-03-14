package com.example.springapp.service;

import com.example.springapp.model.Song;
import com.example.springapp.model.User;
import com.example.springapp.model.Artist;
import com.example.springapp.model.Album;
import com.example.springapp.repository.SongRepository;
import com.example.springapp.repository.UserRepository;
import com.example.springapp.repository.ArtistRepository;
import com.example.springapp.repository.AlbumRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SongService {

    private final SongRepository songRepository;
    private final UserRepository userRepository;
    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;

    public SongService(SongRepository songRepository, UserRepository userRepository, 
                      ArtistRepository artistRepository, AlbumRepository albumRepository) {
        this.songRepository = songRepository;
        this.userRepository = userRepository;
        this.artistRepository = artistRepository;
        this.albumRepository = albumRepository;
    }

    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    public Optional<Song> getSongById(Long id) {
        return songRepository.findById(id);
    }

    @Transactional
    public Song createSong(Song song) {
        // Handle Artist - find existing or create new
        if (song.getArtist() != null) {
            Artist artist = handleArtist(song.getArtist());
            song.setArtist(artist);
        }
        
        // Handle Album - find existing or create new
        if (song.getAlbum() != null) {
            Album album = handleAlbum(song.getAlbum(), song.getArtist());
            song.setAlbum(album);
        }
        
        return songRepository.save(song);
    }

    @Transactional
    public Song updateSong(Long id, Song songDetails) {
        return songRepository.findById(id).map(song -> {
            song.setTitle(songDetails.getTitle());
            song.setDuration(songDetails.getDuration());
            song.setGenre(songDetails.getGenre());
            song.setFileUrl(songDetails.getFileUrl());
            song.setReleaseDate(songDetails.getReleaseDate());
            
            // Handle Artist - find existing or create new
            if (songDetails.getArtist() != null) {
                Artist artist = handleArtist(songDetails.getArtist());
                song.setArtist(artist);
            }
            
            // Handle Album - find existing or create new
            if (songDetails.getAlbum() != null) {
                Album album = handleAlbum(songDetails.getAlbum(), song.getArtist());
                song.setAlbum(album);
            }
            
            // Update new fields
            song.setImage(songDetails.getImage());
            song.setYear(songDetails.getYear());
            song.setPlays(songDetails.getPlays());
            song.setStatus(songDetails.getStatus());
            return songRepository.save(song);
        }).orElseThrow(() -> new RuntimeException("Song not found with id " + id));
    }
    
    private Artist handleArtist(Artist artistDetails) {
        // If artist has an ID, try to find existing artist
        if (artistDetails.getArtistId() != null) {
            return artistRepository.findById(artistDetails.getArtistId())
                .orElse(createNewArtist(artistDetails));
        }
        
        // If no ID, try to find by name
        if (artistDetails.getName() != null && !artistDetails.getName().trim().isEmpty()) {
            return artistRepository.findByName(artistDetails.getName())
                .orElse(createNewArtist(artistDetails));
        }
        
        return null;
    }
    
    private Album handleAlbum(Album albumDetails, Artist artist) {
        // If album has an ID, try to find existing album
        if (albumDetails.getAlbumId() != null) {
            return albumRepository.findById(albumDetails.getAlbumId())
                .orElse(createNewAlbum(albumDetails, artist));
        }
        
        // If no ID, try to find by title and artist
        if (albumDetails.getTitle() != null && !albumDetails.getTitle().trim().isEmpty() && artist != null) {
            return albumRepository.findByTitleAndArtist(albumDetails.getTitle(), artist)
                .orElse(createNewAlbum(albumDetails, artist));
        }
        
        return null;
    }
    
    private Artist createNewArtist(Artist artistDetails) {
        Artist newArtist = new Artist();
        newArtist.setName(artistDetails.getName());
        newArtist.setBio(artistDetails.getBio());
        newArtist.setGenre(artistDetails.getGenre());
        newArtist.setCountry(artistDetails.getCountry());
        newArtist.setImage(artistDetails.getImage());
        return artistRepository.save(newArtist);
    }
    
    private Album createNewAlbum(Album albumDetails, Artist artist) {
        Album newAlbum = new Album();
        newAlbum.setTitle(albumDetails.getTitle());
        newAlbum.setGenre(albumDetails.getGenre());
        newAlbum.setImage(albumDetails.getImage());
        newAlbum.setTrackCount(albumDetails.getTrackCount());
        newAlbum.setDuration(albumDetails.getDuration());
        newAlbum.setTotalPlays(albumDetails.getTotalPlays());
        newAlbum.setStatus(albumDetails.getStatus());
        newAlbum.setReleaseDate(albumDetails.getReleaseDate());
        newAlbum.setCoverImage(albumDetails.getCoverImage());
        newAlbum.setArtist(artist);
        return albumRepository.save(newAlbum);
    }

    public void deleteSong(Long id) {
        songRepository.deleteById(id);
    }

    public void likeSong(Long songId, Long userId) {
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found with id " + songId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        user.getLikedSongs().add(song);
        userRepository.save(user);
    }

    public void unlikeSong(Long songId, Long userId) {
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found with id " + songId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        user.getLikedSongs().remove(song);
        userRepository.save(user);
    }

    public List<Song> getLikedSongs(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));
        return List.copyOf(user.getLikedSongs());
    }
}
