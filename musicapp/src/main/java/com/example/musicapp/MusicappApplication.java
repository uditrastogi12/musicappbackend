package com.example.musicapp;

import com.example.musicapp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MusicappApplication {

	public static void main(String[] args) {

		SpringApplication.run(MusicappApplication.class, args);

		System.out.println("Hello Music");

	}

	// Temporary debug runner to check admin password hash
	@Bean
	CommandLineRunner verifyAdminPwd(UserRepository repo, BCryptPasswordEncoder enc) {
		return args -> repo.findByUsername("admin").ifPresent(u -> {
			boolean ok = enc.matches("admin123", u.getPassword());
			System.out.println("✅ BCrypt matches('admin123', stored) = " + ok);
		});
	}

	@Bean
	CommandLineRunner generateAdminHash(BCryptPasswordEncoder enc) {
		return args -> {
			String raw = "admin123";
			String hash = enc.encode(raw);
			System.out.println("🔑 Generated hash for '" + raw + "' = " + hash);
		};
	}

}
