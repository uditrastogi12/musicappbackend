package com.example.musicapp.service;

import com.example.musicapp.model.Song;
import com.example.musicapp.repository.SongRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SongService {
    private final SongRepository repo;

    public SongService(SongRepository repo) {
        this.repo = repo;
    }

    public Song addSong(Song song) {
        return repo.save(song);
    }

    public List<Song> getAllSongs() {
        return repo.findAll();
    }

    public List<Song> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }

    public List<Song> searchByArtist(String artist) {
        return repo.findByArtistContainingIgnoreCase(artist);
    }

    public List<Song> searchByGenre(String genre) {
        return repo.findByGenreContainingIgnoreCase(genre);
    }

    public Optional<Song> getSong(Long id) {
        return repo.findById(id);
    }
}
