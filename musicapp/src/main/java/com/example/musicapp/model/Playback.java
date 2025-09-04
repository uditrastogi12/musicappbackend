package com.example.musicapp.model;

import jakarta.persistence.*;

@Entity
public class Playback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;

    @ManyToOne
    private Song currentSong;

    private String status; // PLAYING, PAUSED, STOPPED

    // --- Constructors ---
    public Playback() {}

    public Playback(Long id, User user, Song currentSong, String status) {
        this.id = id;
        this.user = user;
        this.currentSong = currentSong;
        this.status = status;
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Song getCurrentSong() { return currentSong; }
    public void setCurrentSong(Song currentSong) { this.currentSong = currentSong; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
