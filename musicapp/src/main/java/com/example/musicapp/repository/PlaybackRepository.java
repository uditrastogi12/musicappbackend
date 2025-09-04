package com.example.musicapp.repository;

import com.example.musicapp.model.Playback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PlaybackRepository extends JpaRepository<Playback, Long> {
    Optional<Playback> findByUserId(Long userId);
}
