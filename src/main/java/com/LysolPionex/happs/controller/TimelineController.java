package com.LysolPionex.happs.controller;


import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LysolPionex.happs.repository.TimelineRepository;
import com.LysolPionex.happs.Timeline;

@RestController
@RequestMapping("/api/timelines")
public class TimelineController {
    @Autowired
    private TimelineRepository timelineRepository;
    
    @PostMapping
    public ResponseEntity<Timeline> createTimeline(@RequestBody Timeline timeline){
        if(timeline.getOwner() == null) {
            return ResponseEntity.badRequest().build();
        }
        Timeline savedTimeline = timelineRepository.save(timeline);
        return ResponseEntity.ok(savedTimeline);
    }

    @GetMapping
    public List<Timeline> getAllTimelines(){
        return timelineRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Timeline> getTimelinesByUser(@PathVariable UUID userId){
        
        return timelineRepository.findByOwnerUserId(userId);
    }

    @GetMapping("/{timelineId}")
    public ResponseEntity<Timeline> getTimelineById(@PathVariable UUID timelineId){
        return timelineRepository.findById(timelineId)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
