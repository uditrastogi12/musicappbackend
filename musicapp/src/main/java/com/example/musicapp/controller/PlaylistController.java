package com.example.musicapp.controller;

import com.example.musicapp.model.Playlist;
import com.example.musicapp.model.User;
import com.example.musicapp.repository.UserRepository;
import com.example.musicapp.service.PlaylistService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {
    private final PlaylistService service;
    private final UserRepository userRepo;

    public PlaylistController(PlaylistService service, UserRepository userRepo) {
        this.service = service;
        this.userRepo = userRepo;
    }

    @PostMapping("/create")
    public ResponseEntity<Playlist> create(Authentication authentication, @RequestParam String name) {
        String username = authentication.getName();
        User user = userRepo.findByUsername(username).orElseThrow();
        return ResponseEntity.ok(service.createPlaylist(user.getId(), name));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Playlist>> getUserPlaylists(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepo.findByUsername(username).orElseThrow();
        return ResponseEntity.ok(service.getUserPlaylists(user.getId()));
    }

    @PostMapping("/{playlistId}/addSong")
    public ResponseEntity<Playlist> addSong(@PathVariable Long playlistId, @RequestParam Long songId) {
        return ResponseEntity.ok(service.addSongToPlaylist(playlistId, songId));
    }

    @DeleteMapping("/{playlistId}/removeSong")
    public ResponseEntity<Playlist> removeSong(@PathVariable Long playlistId, @RequestParam Long songId) {
        return ResponseEntity.ok(service.removeSongFromPlaylist(playlistId, songId));
    }
}
