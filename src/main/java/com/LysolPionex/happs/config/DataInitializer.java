package com.LysolPionex.happs.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.LysolPionex.happs.User;
import com.LysolPionex.happs.Timeline;
import com.LysolPionex.happs.repository.UserRepository;
import com.LysolPionex.happs.repository.TimelineRepository;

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

    @Bean
    CommandLineRunner initTimelines(TimelineRepository timelineRepository, UserRepository userRepository) {
        return args -> {
            if (timelineRepository.count() == 0) {
                
                var timelineAlice1 =    createTimeline("Alice's Life", userRepository.findByUsername("alice_dev").orElseThrow());
                var timelineAlice2 =    createTimeline("Alice's Work", userRepository.findByUsername("alice_dev").orElseThrow());
                var timelineAlice3 =    createTimeline("Alice's Health", userRepository.findByUsername("alice_dev").orElseThrow());
                
                var timelineBob1 =    createTimeline("Bob's Journey", userRepository.findByUsername("bob_test").orElseThrow());
                var timelineBob2 =    createTimeline("Bob's Vacation", userRepository.findByUsername("bob_test").orElseThrow());
                
                var timelineCharlie1 =    createTimeline("Charlie's QA Timeline", userRepository.findByUsername("charlie_qa").orElseThrow());
                var timelineCharlie2 =    createTimeline("Charlie's Personal Timeline", userRepository.findByUsername("charlie_qa").orElseThrow());
                var timelineCharlie3 =    createTimeline("Charlie's Volunteering", userRepository.findByUsername("charlie_qa").orElseThrow());
                var timelineCharlie4 =    createTimeline("Charlie's Stock Trading", userRepository.findByUsername("charlie_qa").orElseThrow());

                var timelineDev1 =    createTimeline("DevUser1's Timeline 1", userRepository.findByUsername("devuser1").orElseThrow());
                var timelineDev2 =    createTimeline("DevUser1's Timeline 2", userRepository.findByUsername("devuser1").orElseThrow());
                var timelineDev3 =    createTimeline("DevUser1's Timeline 3", userRepository.findByUsername("devuser1").orElseThrow());

                var timelineAdmin1 =    createTimeline("Admin's Timeline", userRepository.findByUsername("testadmin").orElseThrow());

                var timelines = List.of(
                    timelineAlice1,
                    timelineAlice2,
                    timelineAlice3,
                    timelineBob1,
                    timelineBob2,
                    timelineCharlie1,
                    timelineCharlie2,
                    timelineCharlie3,
                    timelineCharlie4,
                    timelineDev1,
                    timelineDev2,
                    timelineDev3,
                    timelineAdmin1
                );
                
                timelineRepository.saveAll(timelines);
                System.out.println("Inserted " + timelines.size() + " test timelines");
            }
        };
    }

    private User createUser(String email, String username) {
        User user = new User();
        user.setEmail(email);
        user.setUsername(username);
        return user;
    }

    private Timeline createTimeline(String name, User owner) {
        Timeline timeline = new Timeline();
        timeline.setName(name);
        timeline.setOwner(owner);
        return timeline;
    }
}