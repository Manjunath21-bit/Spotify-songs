package com.example.springapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "playlist_songs")
public class PlaylistSong {

    @EmbeddedId
    private PlaylistSongId id;

    @Column(nullable = false)
    private LocalDateTime addedAt = LocalDateTime.now();

    public PlaylistSong() {}

    public PlaylistSong(PlaylistSongId id) {
        this.id = id;
    }

    public PlaylistSongId getId() {
        return id;
    }

    public void setId(PlaylistSongId id) {
        this.id = id;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
}
