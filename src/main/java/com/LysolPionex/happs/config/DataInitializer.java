package com.LysolPionex.happs.config;

import java.time.Instant;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.LysolPionex.happs.User;
import com.LysolPionex.happs.Event;
import com.LysolPionex.happs.Timeline;
import com.LysolPionex.happs.repository.UserRepository;
import com.LysolPionex.happs.repository.EventRepository;
import com.LysolPionex.happs.repository.TimelineRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository userRepository, TimelineRepository timelineRepository, EventRepository eventRepository) {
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
            
                
                User alice = userRepository.findByUsername("alice_dev").orElseThrow();
                User bob = userRepository.findByUsername("bob_test").orElseThrow();
                User charlie = userRepository.findByUsername("charlie_qa").orElseThrow();
                User dev1 = userRepository.findByUsername("devuser1").orElseThrow();
                User admin = userRepository.findByUsername("testadmin").orElseThrow();

                var timelineAlice1 =    createTimeline("Alice's Life", alice);
                var timelineAlice2 =    createTimeline("Alice's Work", alice);
                var timelineAlice3 =    createTimeline("Alice's Health", alice);

                var timelineBob1 =    createTimeline("Bob's Journey", bob);
                var timelineBob2 =    createTimeline("Bob's Vacation", bob);
                
                var timelineCharlie1 =    createTimeline("Charlie's QA Timeline", charlie);
                var timelineCharlie2 =    createTimeline("Charlie's Personal Timeline", charlie);
                var timelineCharlie3 =    createTimeline("Charlie's Volunteering", charlie);
                var timelineCharlie4 =    createTimeline("Charlie's Stock Trading", charlie);

                var timelineDev1 =    createTimeline("DevUser1's Timeline 1", dev1);
                var timelineDev2 =    createTimeline("DevUser1's Timeline 2", dev1);
                var timelineDev3 =    createTimeline("DevUser1's Timeline 3", dev1);

                var timelineAdmin1 =    createTimeline("Admin's Timeline", admin);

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

                // Create some events for Alice's Life timeline
                var timelineA1event1 = createEvent("Born", Instant.parse("1990-01-07T05:35:00Z"), timelineAlice1, alice);
                var timelineA1event2 = createEvent("Graduated", Instant.parse("2012-05-03T12:00:00Z"), timelineAlice1, alice);
                var timelineA1event3 = createEvent("Started first job", Instant.parse("2013-01-01T08:00:00Z"), timelineAlice1, alice);
                var timelineA1event4 = createEvent("Got married", Instant.parse("2018-05-13T14:00:00Z"), timelineAlice1, alice);

                // Create some events for Alice's Work timeline
                var timelineA2event1 = createEvent("Joined Company A", Instant.parse("2013-01-01T08:00:00Z"), timelineAlice2, alice);
                var timelineA2event2 = createEvent("Promoted to Manager", Instant.parse("2016-01-01T08:00:00Z"), timelineAlice2, alice);
                var timelineA2event3 = createEvent("Started Project X", Instant.parse("2019-01-01T08:00:00Z"), timelineAlice2, alice);

                // Create some events for Alice's Health timeline
                var timelineA3event1 = createEvent("Started running", Instant.parse("2015-03-14T09:00:00Z"), timelineAlice3, alice);
                var timelineA3event2 = createEvent("Contracted deadly virus", Instant.parse("2021-11-21T21:30:00Z"), timelineAlice3, alice);
                var timelineA3event3 = createEvent("Died", Instant.parse("2021-12-31T02:23:00Z"), timelineAlice3, alice);
                var timelineA4event4 = createEvent("Frozen", Instant.parse("2021-12-31T02:25:00Z"), timelineAlice3, alice);
                var timelineA4event5 = createEvent("Reanimated", Instant.parse("2022-10-31T00:00:00Z"), timelineAlice3, alice);
                var timelineA4event6 = createEvent("Started Zombie Advocacy Group (ZAG)", Instant.parse("2022-08-04T10:00:00Z"), timelineAlice3, alice);

                // Create some events for Bob's Journey timeline
                var timelineB1event1 = createEvent("Born", Instant.parse("1985-11-07T07:12:00Z"), timelineBob1, bob);
                var timelineB1event2 = createEvent("Traveled to 10th country", Instant.parse("2010-04-13T20:21:00Z"), timelineBob1, bob);

                // Create some events for Bob's Vacation timeline
                var timelineB2event1 = createEvent("Vacation to Hawaii", Instant.parse("2018-06-01T10:00:00Z"), timelineBob2, bob);
                var timelineB2event2 = createEvent("Vacation to Japan", Instant.parse("2019-02-20T00:00:00Z"), timelineBob2, bob);
                var timelineB2event3 = createEvent("Vacation to Italy", Instant.parse("2020-02-29T04:32:00Z"), timelineBob2, bob);
                var timelineB2event4 = createEvent("Vacation to Australia", Instant.parse("2021-01-01T00:00:02Z"), timelineBob2, bob);

                // Create some events for Charlie's QA Timeline
                var timelineC1event1 = createEvent("Began diagnosing computer explosions", Instant.parse("2010-01-01T08:00:00Z"), timelineCharlie1, charlie);
                var timelineC1event2 = createEvent("Diagnosed 100th explosion", Instant.parse("2015-07-04T23:30:00Z"), timelineCharlie1, charlie);
                var timelineC1event3 = createEvent("Traced explosions to their source", Instant.parse("2020-01-01T10:30:00Z"), timelineCharlie1, charlie);
                var timelineC1event4 = createEvent("Invented explosion-proof computer case", Instant.parse("2021-05-04T05:40:00Z"), timelineCharlie1, charlie);
                var timelineC1event5 = createEvent("Recommended not using trinitrotoleune in chip production", Instant.parse("2021-05-05T08:30:00Z"), timelineCharlie1, charlie);
                var timelineC1event6 = createEvent("Won Nobel Prize in Computer Safety", Instant.parse("2022-07-01T00:00:00Z"), timelineCharlie1, charlie);

                // Create some events for Charlie's Personal Timeline
                var timelineC2event1 = createEvent("Adopted a dog", Instant.parse("2012-09-15T14:00:00Z"), timelineCharlie2, charlie);
                var timelineC2event2 = createEvent("Adopted a cat", Instant.parse("2014-11-20T18:30:00Z"), timelineCharlie2, charlie);
                var timelineC2event3 = createEvent("Adopted a parrot", Instant.parse("2016-03-10T12:00:00Z"), timelineCharlie2, charlie);
                var timelineC2event4 = createEvent("Adopted a hamster", Instant.parse("2018-01-01T00:00:00Z"), timelineCharlie2, charlie);
                var timelineC2event5 = createEvent("Adopted a rabbit", Instant.parse("2019-05-20T15:30:00Z"), timelineCharlie2, charlie);

                // Create some events for Charlie's Volunteering timeline
                var timelineC3event1 = createEvent("Saved an earthworm from being stepped on", Instant.parse("2013-04-22T10:00:00Z"), timelineCharlie3, charlie);
                var timelineC3event2 = createEvent("Saved a kitten from a tree", Instant.parse("2015-06-01T14:30:00Z"), timelineCharlie3, charlie);
                var timelineC3event3 = createEvent("Saved a dog from a river", Instant.parse("2017-09-10T18:00:00Z"), timelineCharlie3, charlie);
                var timelineC3event4 = createEvent("Saved a family from a burning building", Instant.parse("2019-11-05T22:00:00Z"), timelineCharlie3, charlie);
                var timelineC3event5 = createEvent("Saved a town from a tornado", Instant.parse("2020-05-15T12:00:00Z"), timelineCharlie3, charlie);
                var timelineC3event6 = createEvent("Saved the world from an alien invasion", Instant.parse("2021-12-31T23:59:00Z"), timelineCharlie3, charlie);

                // Create some events for Charlie's Stock Trading timeline
                var timelineC4event1 = createEvent("Bought 100 shares of XYZ", Instant.parse("2020-01-02T09:30:00Z"), timelineCharlie4, charlie);
                var timelineC4event2 = createEvent("Sold 50 shares of XYZ", Instant.parse("2020-06-01T15:45:00Z"), timelineCharlie4, charlie);
                var timelineC4event3 = createEvent("Bought 200 shares of ABC", Instant.parse("2021-01-04T10:00:00Z"), timelineCharlie4, charlie);
                var timelineC4event4 = createEvent("Sold 100 shares of ABC", Instant.parse("2021-07-01T14:30:00Z"), timelineCharlie4, charlie);
                var timelineC4event5 = createEvent("Bought 150 shares of DEF", Instant.parse("2022-01-03T11:00:00Z"), timelineCharlie4, charlie);
                var timelineC4event6 = createEvent("Sold 150 shares of DEF", Instant.parse("2022-06-01T16:00:00Z"), timelineCharlie4, charlie);

                // Create some events for DevUser1's timelines
                var timelineD1event1 = createEvent("Started using HAPPS", Instant.parse("2023-01-01T00:00:00Z"), timelineDev1, dev1);
                var timelineD1event2 = createEvent("Reported a bug", Instant.parse("2023-01-15T12:00:00Z"), timelineDev1, dev1);
                var timelineD1event3 = createEvent("Submitted a feature request", Instant.parse("2023-02-01T09:30:00Z"), timelineDev1, dev1);

                var timelineD2event1 = createEvent("Started using HAPPS", Instant.parse("2023-01-01T00:00:00Z"), timelineDev2, dev1);
                var timelineD2event2 = createEvent("Couldn't find a single bug", Instant.parse("2029-01-15T12:00:00Z"), timelineDev2, dev1);

                var timelineD3event1 = createEvent("Started using HAPPS", Instant.parse("2023-01-01T00:00:00Z"), timelineDev3, dev1);
                var timelineD3event2 = createEvent("Submitted a pull request", Instant.parse("2023-03-01T10:00:00Z"), timelineDev3, dev1);
                

                // Create some events for Admin's Timeline
                var timelineAdmin1event1 = createEvent("Created HAPPS", Instant.parse("2020-01-01T00:00:00Z"), timelineAdmin1, admin);
                var timelineAdmin1event2 = createEvent("Launched HAPPS", Instant.parse("2021-01-01T00:00:00Z"), timelineAdmin1, admin);
                var timelineAdmin1event3 = createEvent("Reached 1000 users", Instant.parse("2022-01-01T00:00:00Z"), timelineAdmin1, admin);

                var events = List.of(
                    timelineA1event1, timelineA1event2, timelineA1event3, timelineA1event4,
                    timelineA2event1, timelineA2event2, timelineA2event3,
                    timelineA3event1, timelineA3event2, timelineA3event3, timelineA4event4, timelineA4event5, timelineA4event6,
                    timelineB1event1, timelineB1event2,
                    timelineB2event1, timelineB2event2, timelineB2event3, timelineB2event4,
                    timelineC1event1, timelineC1event2, timelineC1event3, timelineC1event4, timelineC1event5, timelineC1event6,
                    timelineC2event1, timelineC2event2, timelineC2event3, timelineC2event4, timelineC2event5,
                    timelineC3event1, timelineC3event2, timelineC3event3, timelineC3event4, timelineC3event5, timelineC3event6,
                    timelineC4event1, timelineC4event2, timelineC4event3, timelineC4event4, timelineC4event5, timelineC4event6,
                    timelineD1event1, timelineD1event2, timelineD1event3,
                    timelineD2event1, timelineD2event2,
                    timelineD3event1, timelineD3event2,
                    timelineAdmin1event1, timelineAdmin1event2,timelineAdmin1event3
                );
                
                eventRepository.saveAll(events);
                System.out.println("Inserted " + events.size() + " test events");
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

    private Event createEvent(String name, Instant eventTime,Timeline timeline, User user) {
        Event event = new Event();
        event.setName(name);
        event.setTimeline(timeline);
        event.setUser(user);
        event.setEventTime(eventTime);
        return event;
    }
}