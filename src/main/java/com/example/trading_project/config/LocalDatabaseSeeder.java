package com.example.trading_project.config;

import com.example.trading_project.model.Role;
import com.example.trading_project.model.User;
import com.example.trading_project.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("seed")
public class LocalDatabaseSeeder {

    @Bean
    CommandLineRunner seedUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            List<User> users = new ArrayList<>();

            // Hash once: all generated users share this test password.
            String passwordHash =
                    passwordEncoder.encode("LocalTest123!");

            for (int i = 1; i <= 1000; i++) {
                String email = "testuser" + i + "@example.com";

                if (userRepository.existsByEmail(email)) {
                    continue;
                }

                User user = new User(
                        "Test" + i,
                        "User",
                        email,
                        passwordHash
                );

                user.setRole(Role.USER);
                users.add(user);
            }

            userRepository.saveAll(users);

            System.out.println("Created " + users.size() + " test users.");
        };
    }
}
