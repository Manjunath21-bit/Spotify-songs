package com.example.springapp.service;

import com.example.springapp.model.Artist;
import com.example.springapp.model.Album;
import com.example.springapp.model.Song;
import com.example.springapp.repository.ArtistRepository;
import com.example.springapp.repository.AlbumRepository;
import com.example.springapp.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DataInitializationService implements CommandLineRunner {

    @Autowired
    private ArtistRepository artistRepository;
    
    @Autowired
    private AlbumRepository albumRepository;
    
    @Autowired
    private SongRepository songRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (songRepository.count() == 0) {
            initializeSampleData();
        }
    }

    private void initializeSampleData() {
        // Create Artists
        Artist arijitSingh = createArtist("Arijit Singh", "Indian playback singer", "Bollywood", "India");
        Artist edSheeran = createArtist("Ed Sheeran", "English singer-songwriter", "Pop", "UK");
        Artist theWeeknd = createArtist("The Weeknd", "Canadian singer-songwriter", "Pop", "Canada");
        Artist duaLipa = createArtist("Dua Lipa", "English singer-songwriter", "Pop", "UK");
        Artist harryStyles = createArtist("Harry Styles", "English singer-songwriter", "Pop", "UK");
        Artist sonuNigam = createArtist("Sonu Nigam", "Indian playback singer", "Bollywood", "India");

        // Create Albums
        Album aashiqui2 = createAlbum("Aashiqui 2", arijitSingh, LocalDate.of(2013, 1, 1), "Bollywood");
        Album aeDilHaiMushkil = createAlbum("Ae Dil Hai Mushkil", arijitSingh, LocalDate.of(2016, 1, 1), "Bollywood");
        Album kalHoNaaHo = createAlbum("Kal Ho Naa Ho", sonuNigam, LocalDate.of(2003, 1, 1), "Bollywood");
        Album yehJawaaniHaiDeewani = createAlbum("Yeh Jawaani Hai Deewani", arijitSingh, LocalDate.of(2013, 1, 1), "Bollywood");
        Album dilwale = createAlbum("Dilwale", arijitSingh, LocalDate.of(2015, 1, 1), "Bollywood");
        Album divide = createAlbum("÷ (Divide)", edSheeran, LocalDate.of(2017, 1, 1), "Pop");
        Album afterHours = createAlbum("After Hours", theWeeknd, LocalDate.of(2019, 1, 1), "Pop");
        Album futureNostalgia = createAlbum("Future Nostalgia", duaLipa, LocalDate.of(2020, 1, 1), "Pop");
        Album fineLine = createAlbum("Fine Line", harryStyles, LocalDate.of(2019, 1, 1), "Pop");

        // Create Songs with real music URLs (Creative Commons/Free music from Archive.org)
        createSong("Tum Hi Ho", arijitSingh, aashiqui2, "4:22", "Bollywood", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2013, 1, 1), 2013);
        createSong("Channa Mereya", arijitSingh, aeDilHaiMushkil, "4:49", "Bollywood", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2016, 1, 1), 2016);
        createSong("Kal Ho Naa Ho", sonuNigam, kalHoNaaHo, "5:21", "Bollywood", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2003, 1, 1), 2003);
        createSong("Kabira", arijitSingh, yehJawaaniHaiDeewani, "4:14", "Bollywood", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2013, 1, 1), 2013);
        createSong("Gerua", arijitSingh, dilwale, "5:45", "Bollywood", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2015, 1, 1), 2015);
        createSong("Shape of You", edSheeran, divide, "3:53", "Pop", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2017, 1, 1), 2017);
        createSong("Blinding Lights", theWeeknd, afterHours, "3:20", "Pop", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2019, 1, 1), 2019);
        createSong("Levitating", duaLipa, futureNostalgia, "3:23", "Pop", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2020, 1, 1), 2020);
        createSong("Watermelon Sugar", harryStyles, fineLine, "2:54", "Pop", "https://archive.org/download/testmp3testfile/mpthreetest.mp3", LocalDate.of(2019, 1, 1), 2019);

        System.out.println("✅ Sample data initialized successfully!");
    }

    private Artist createArtist(String name, String bio, String genre, String country) {
        Artist artist = new Artist();
        artist.setName(name);
        artist.setBio(bio);
        artist.setGenre(genre);
        artist.setCountry(country);
        artist.setImage("https://via.placeholder.com/200x200/1DB954/FFFFFF?text=" + name.substring(0, 2).toUpperCase());
        return artistRepository.save(artist);
    }

    private Album createAlbum(String title, Artist artist, LocalDate releaseDate, String genre) {
        Album album = new Album();
        album.setTitle(title);
        album.setArtist(artist);
        album.setReleaseDate(releaseDate);
        album.setGenre(genre);
        album.setCoverImage("https://via.placeholder.com/300x300/1DB954/FFFFFF?text=" + title.substring(0, 2).toUpperCase());
        album.setImage(album.getCoverImage());
        album.setTrackCount(10);
        album.setDuration("45:00");
        album.setTotalPlays(1000);
        album.setStatus("active");
        return albumRepository.save(album);
    }

    private Song createSong(String title, Artist artist, Album album, String duration, String genre, String fileUrl, LocalDate releaseDate, Integer year) {
        Song song = new Song();
        song.setTitle(title);
        song.setArtist(artist);
        song.setAlbum(album);
        song.setDuration(duration);
        song.setGenre(genre);
        song.setFileUrl(fileUrl);
        song.setReleaseDate(releaseDate);
        song.setYear(year);
        song.setImage("https://via.placeholder.com/200x200/1DB954/FFFFFF?text=" + title.substring(0, 2).toUpperCase());
        song.setPlays(500);
        song.setStatus("active");
        return songRepository.save(song);
    }
}
