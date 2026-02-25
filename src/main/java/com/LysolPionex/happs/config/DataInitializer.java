package com.LysolPionex.happs.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.LysolPionex.happs.User;
import com.LysolPionex.happs.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {  // only if empty
                var users = List.of(
                    createUser("alice@test.local", "alice_dev"),
                    createUser("bob@test.local",   "bob_test"),
                    createUser("charlie@test.local", "charlie_qa"),
                    createUser("dev1@happs.test",  "devuser1"),
                    createUser("admin@happs.test", "testadmin")
                );
                userRepository.saveAll(users);
                System.out.println("Inserted " + users.size() + " test users");
            }
        };
    }

    private User createUser(String email, String username) {
        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        return user;
    }
}