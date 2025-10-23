package com.example.inventory.config;

import com.example.inventory.domain.User;
import com.example.inventory.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@Profile("dev")
public class DevDataSeeder {
  @Bean
  CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder) {
    return args -> {
      if (!users.existsByUsername("admin")) {
        User u = new User();
        u.setUsername("admin");
        u.setPasswordHash(encoder.encode("admin123"));
        u.setRoles(Set.of("ADMIN"));
        users.save(u);
      }
    };
  }
}
