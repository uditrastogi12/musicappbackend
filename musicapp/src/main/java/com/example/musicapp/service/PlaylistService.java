package com.example.musicapp.service;

import com.example.musicapp.model.Playlist;
import com.example.musicapp.model.Song;
import com.example.musicapp.model.User;
import com.example.musicapp.repository.PlaylistRepository;
import com.example.musicapp.repository.SongRepository;
import com.example.musicapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaylistService {
    private final PlaylistRepository playlistRepo;
    private final UserRepository userRepo;
    private final SongRepository songRepo;

    public PlaylistService(PlaylistRepository playlistRepo, UserRepository userRepo, SongRepository songRepo) {
        this.playlistRepo = playlistRepo;
        this.userRepo = userRepo;
        this.songRepo = songRepo;
    }

    public Playlist createPlaylist(Long userId, String name) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Playlist playlist = new Playlist();
        playlist.setName(name);
        playlist.setUser(user);

        return playlistRepo.save(playlist);
    }

    public List<Playlist> getUserPlaylists(Long userId) {
        return playlistRepo.findByUserId(userId);
    }

    public Playlist addSongToPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepo.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));

        Song song = songRepo.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        playlist.getSongs().add(song);
        return playlistRepo.save(playlist);
    }

    public Playlist removeSongFromPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepo.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));

        Song song = songRepo.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found"));

        playlist.getSongs().remove(song);
        return playlistRepo.save(playlist);
    }
}
