package com.example.musicapp.controller;

import com.example.musicapp.model.Playback;
import com.example.musicapp.model.User;
import com.example.musicapp.service.PlaybackService;
import com.example.musicapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("/api/playback")
public class PlaybackController {

    private final PlaybackService playbackService;
    private final UserService userService;

    public PlaybackController(PlaybackService playbackService, UserService userService) {
        this.playbackService = playbackService;
        this.userService = userService;
    }

    @PostMapping("/play")
    public ResponseEntity<Playback> play(Authentication authentication, @RequestParam Long songId) {
        Long userId = resolveUserId(authentication);
        return ResponseEntity.ok(playbackService.playSong(userId, songId));
    }

    @PostMapping("/pause")
    public ResponseEntity<Playback> pause(Authentication authentication) {
        Long userId = resolveUserId(authentication);
        return ResponseEntity.ok(playbackService.pause(userId));
    }

    @PostMapping("/resume")
    public ResponseEntity<Playback> resume(Authentication authentication) {
        Long userId = resolveUserId(authentication);
        return ResponseEntity.ok(playbackService.resume(userId));
    }

    @PostMapping("/stop")
    public ResponseEntity<Playback> stop(Authentication authentication) {
        Long userId = resolveUserId(authentication);
        return ResponseEntity.ok(playbackService.stop(userId));
    }

    @GetMapping("/current")
    public ResponseEntity<Playback> current(Authentication authentication) {
        Long userId = resolveUserId(authentication);
        return ResponseEntity.ok(playbackService.getCurrent(userId));
    }

    private Long resolveUserId(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User not found"));
        return user.getId();
    }
}
