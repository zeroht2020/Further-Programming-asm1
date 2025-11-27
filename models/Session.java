package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Session {
    private String sessionId;
    private String title;
    private String description;
    private LocalDateTime scheduledDateTime;
    private String venue;
    private int capacity;
    private List<String> presenterIds;
    private String eventId;

    public Session(String sessionId, String title, String description,
                   LocalDateTime scheduledDateTime, String venue,
                   int capacity, String eventId) {
        this.sessionId = sessionId;
        this.title = title;
        this.description = description;
        this.scheduledDateTime = scheduledDateTime;
        this.venue = venue;
        this.capacity = capacity;
        this.eventId = eventId;
        this.presenterIds = new ArrayList<>();
    }

    public void addPresenter(String presenterId) {
        if (!presenterIds.contains(presenterId)) {
            presenterIds.add(presenterId);
        }
    }

    // Getters and setters
    public String getSessionId() { return sessionId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getScheduledDateTime() { return scheduledDateTime; }
    public String getVenue() { return venue; }
    public int getCapacity() { return capacity; }
    public List<String> getPresenterIds() { return presenterIds; }
    public String getEventId() { return eventId; }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%s,%s,%d,%s,%s",
                sessionId, title, description,
                scheduledDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                venue, capacity, eventId, String.join(";", presenterIds));
    }
}