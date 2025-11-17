package com.LysolPionex.happs.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.LysolPionex.happs.Timeline;

@Repository
public interface TimelineRepository extends JpaRepository<Timeline, UUID>{
    List<Timeline> findByOwnerUserId(UUID ownerId);
    Optional<Timeline> findByOwnerUserIdAndName(UUID ownerId, String name);
    List<Timeline> findByNameContainingIgnoreCase(String name);
}
