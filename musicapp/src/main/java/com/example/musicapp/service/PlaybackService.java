package com.example.musicapp.service;

import com.example.musicapp.model.Playback;
import com.example.musicapp.model.Song;
import com.example.musicapp.model.User;
import com.example.musicapp.repository.PlaybackRepository;
import com.example.musicapp.repository.SongRepository;
import com.example.musicapp.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PlaybackService {
    private final PlaybackRepository playbackRepo;
    private final UserRepository userRepo;
    private final SongRepository songRepo;

    public PlaybackService(PlaybackRepository playbackRepo, UserRepository userRepo, SongRepository songRepo) {
        this.playbackRepo = playbackRepo;
        this.userRepo = userRepo;
        this.songRepo = songRepo;
    }

    public Playback playSong(Long userId, Long songId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Song song = songRepo.findById(songId).orElseThrow(() -> new RuntimeException("Song not found"));
        Playback playback = playbackRepo.findByUserId(userId).orElse(new Playback());
        playback.setUser(user);
        playback.setCurrentSong(song);
        playback.setStatus("PLAYING");
        return playbackRepo.save(playback);
    }

    public Playback pause(Long userId) {
        Playback playback = playbackRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("No active playback"));
        playback.setStatus("PAUSED");
        return playbackRepo.save(playback);
    }

    public Playback resume(Long userId) {
        Playback playback = playbackRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("No active playback"));
        playback.setStatus("PLAYING");
        return playbackRepo.save(playback);
    }

    public Playback stop(Long userId) {
        Playback playback = playbackRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("No active playback"));
        playback.setStatus("STOPPED");
        playback.setCurrentSong(null);
        return playbackRepo.save(playback);
    }

    public Playback getCurrent(Long userId) {
        return playbackRepo.findByUserId(userId).orElseThrow(() -> new RuntimeException("No active playback"));
    }
}
