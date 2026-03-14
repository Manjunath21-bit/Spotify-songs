package com.example.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "albums")
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long albumId;

    private String title;
    private String genre;           // Added for frontend compatibility
    private String image;           // Added for frontend compatibility (alternative to coverImage)
    private Integer trackCount;     // Added for frontend compatibility
    private String duration;        // Added for frontend compatibility
    private Integer totalPlays;     // Added for frontend compatibility
    private String status;          // Added for frontend compatibility ("active", "inactive")
    private LocalDate releaseDate;
    private String coverImage;

    @ManyToOne
    @JoinColumn(name = "artist_id", nullable = false)
    private Artist artist;

    // Getters and Setters
    public Long getAlbumId() {
        return albumId;
    }
    public void setAlbumId(Long albumId) {
        this.albumId = albumId;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }

    public Integer getTrackCount() {
        return trackCount;
    }
    public void setTrackCount(Integer trackCount) {
        this.trackCount = trackCount;
    }

    public String getDuration() {
        return duration;
    }
    public void setDuration(String duration) {
        this.duration = duration;
    }

    public Integer getTotalPlays() {
        return totalPlays;
    }
    public void setTotalPlays(Integer totalPlays) {
        this.totalPlays = totalPlays;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }
    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getCoverImage() {
        return coverImage;
    }
    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public Artist getArtist() {
        return artist;
    }
    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
