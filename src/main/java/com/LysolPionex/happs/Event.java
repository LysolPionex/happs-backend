package com.LysolPionex.happs;

import java.time.Instant;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "events")
public class Event {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID eventId;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @ManyToOne
    @JoinColumn(name = "timeline_id")
    private Timeline timeline;

    @Column(name = "created_at")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private Instant createdAt;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private Instant eventTime;
    
    @Column(unique = false, nullable = false)
    private String name;
    
    //other attributes
    //description
    //location
    //metrics
    //labels
    //actors (people/animals/characters whose names might come up repeatedly. e.g. presidents, senators, businessmen, or doctors, nutritionist, or dog1, dog2 etc.)
    //        (might be a subset of labels, but there might be a reason to separate them off)
    
    public Event() {}
    
    public Event(User user, Timeline timeline, Instant eventTime, String title) {
        super();
        this.eventId = UUID.randomUUID();
        this.user = user;
        this.timeline = timeline;
        this.createdAt = Instant.now();
        this.eventTime = eventTime;
        this.name = title;
    }

    public UUID getEventId() {
        return eventId;
    }

    public void setEventId(UUID id) {
        this.eventId = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


    public Timeline getTimeline() {
        return timeline;
    }


    public void setTimeline(Timeline timeline) {
        this.timeline = timeline;
    }


    public Instant getEventTime() {
        return eventTime;
    }


    public void setEventTime(Instant eventTime) {
        this.eventTime = eventTime;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @PrePersist
    private void prePersist() {
        this.createdAt = Instant.now();
    }
}
