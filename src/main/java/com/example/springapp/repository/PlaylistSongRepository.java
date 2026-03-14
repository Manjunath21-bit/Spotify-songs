package com.example.springapp.repository;

import com.example.springapp.model.PlaylistSong;
import com.example.springapp.model.PlaylistSongId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaylistSongRepository extends JpaRepository<PlaylistSong, PlaylistSongId> {
}
