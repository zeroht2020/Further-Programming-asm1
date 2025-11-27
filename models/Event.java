package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Event {
    public enum EventType {
        CONFERENCE, WORKSHOP, CONCERT, EXHIBITION
    }

    private String eventId;
    private String name;
    private EventType type;
    private LocalDateTime dateTime;
    private String location;
    private int duration; // in hours
    private List<String> sessionIds;

    public Event(String eventId, String name, EventType type,
                 LocalDateTime dateTime, String location, int duration) {
        this.eventId = eventId;
        this.name = name;
        this.type = type;
        this.dateTime = dateTime;
        this.location = location;
        this.duration = duration;
        this.sessionIds = new ArrayList<>();
    }

    public void addSession(String sessionId) {
        if (!sessionIds.contains(sessionId)) {
            sessionIds.add(sessionId);
        }
    }

    // Getters and setters
    public String getEventId() { return eventId; }
    public String getName() { return name; }
    public EventType getType() { return type; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getLocation() { return location; }
    public int getDuration() { return duration; }
    public List<String> getSessionIds() { return sessionIds; }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%s,%s,%d,%s",
                eventId, name, type.name(),
                dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                location, duration, String.join(";", sessionIds));
    }
}