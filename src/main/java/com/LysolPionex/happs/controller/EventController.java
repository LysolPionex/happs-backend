package com.LysolPionex.happs.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LysolPionex.happs.Event;
import com.LysolPionex.happs.repository.EventRepository;

@RestController
@RequestMapping("/api/events")
public class EventController {
    @Autowired
    private EventRepository eventRepository;

    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event){
        if(event.getTimeline() == null || event.getUser() == null) {
            return ResponseEntity.badRequest().build();
        }

        Event savedEvent = eventRepository.save(event);
        return ResponseEntity.ok(savedEvent);
    }

    @GetMapping
    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }
    
    @GetMapping("/{eventId}")
    public ResponseEntity<Event> getEventById(UUID eventId){
        if(eventId == null) {
            return ResponseEntity.badRequest().build();
        }

        return eventRepository.findById(eventId)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/timeline/{timelineId}")
    public ResponseEntity<List<Event>> getEventsByTimelineId(UUID timelineId){
        if(timelineId == null) {
            return ResponseEntity.badRequest().build();
        }

        List<Event> events = eventRepository.findByTimelineId(timelineId);
        return ResponseEntity.ok(events);
    }   
}
