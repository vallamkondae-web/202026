package com.example.demo.config;

import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("user@example.com").isEmpty()) {
                User defaultUser = new User(
                        "Default User",
                        "user@example.com",
                        passwordEncoder.encode("pass1"),
                        Role.USER
                );
                userRepository.save(defaultUser);
                System.out.println(">>> Initialized default user: user@example.com / pass1");
            }
        };
    }
}

