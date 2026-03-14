package com.example.springapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "songs")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long songId;

    private String title;
    private String duration;        // keep as String if you used it earlier ("4:29")
    private String genre;
    @Column(length = 2048)
    private String fileUrl;
    @Column(length = 2048)
    private String image;           // Added for frontend compatibility
    @Column(name = "release_year")
    private Integer year;           // Added for frontend compatibility
    private Integer plays;          // Added for frontend compatibility
    private String status;          // Added for frontend compatibility ("active", "inactive")
    private LocalDate releaseDate;

    @ManyToOne
    @JoinColumn(name = "album_id")
    @JsonIgnoreProperties({"songs"})   // prevents serializing album.songs back again
    private Album album;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    @JsonIgnoreProperties({"songs","albums"}) // prevents deep recursion
    private Artist artist;

    @ManyToMany(mappedBy = "likedSongs")
    @JsonIgnore
    private java.util.Set<User> likedByUsers;

    // --- getters & setters ---

    public Long getSongId() { return songId; }
    public void setSongId(Long songId) { this.songId = songId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getFileUrl() { return fileUrl; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public Integer getPlays() { return plays; }
    public void setPlays(Integer plays) { this.plays = plays; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }

    public Album getAlbum() { return album; }      // <-- real getter
    public void setAlbum(Album album) { this.album = album; }

    public Artist getArtist() { return artist; }  // <-- real getter
    public void setArtist(Artist artist) { this.artist = artist; }

    public java.util.Set<User> getLikedByUsers() { return likedByUsers; }
    public void setLikedByUsers(java.util.Set<User> likedByUsers) { this.likedByUsers = likedByUsers; }
}
