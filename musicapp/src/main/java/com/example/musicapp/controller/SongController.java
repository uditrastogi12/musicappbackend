package com.example.musicapp.controller;

import com.example.musicapp.model.Song;
import com.example.musicapp.service.SongService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
public class SongController {

    private final SongService service;

    public SongController(SongService service) {
        this.service = service;
    }

    /**
     * Add a new song (ADMIN only)
     */
    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Song> addSong(@RequestBody Song song) {
        return ResponseEntity.ok(service.addSong(song));
    }

    /**
     * Get all songs (USER or ADMIN)
     */
    @GetMapping("/all")
    public ResponseEntity<List<Song>> getAllSongs() {
        return ResponseEntity.ok(service.getAllSongs());
    }

    /**
     * Search songs by title, artist, or genre (USER or ADMIN)
     */
    @GetMapping("/search")
    public ResponseEntity<List<Song>> search(@RequestParam(required = false) String title,
                                             @RequestParam(required = false) String artist,
                                             @RequestParam(required = false) String genre) {
        if (title != null) {
            return ResponseEntity.ok(service.searchByTitle(title));
        }
        if (artist != null) {
            return ResponseEntity.ok(service.searchByArtist(artist));
        }
        if (genre != null) {
            return ResponseEntity.ok(service.searchByGenre(genre));
        }
        return ResponseEntity.badRequest().build();
    }
}
