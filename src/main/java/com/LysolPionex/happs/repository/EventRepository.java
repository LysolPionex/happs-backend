package com.LysolPionex.happs.repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.LysolPionex.happs.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, UUID>{
    List<Event> findByTimelineId(UUID timelineId);
    List<Event> findByUserUserId(UUID userId);
    List<Event> findByEventTimeBetween(Instant start, Instant end);
    
}
