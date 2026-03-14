package com.example.springapp.repository;

import com.example.springapp.model.Album;
import com.example.springapp.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {
    Optional<Album> findByTitleAndArtist(String title, Artist artist);
}
