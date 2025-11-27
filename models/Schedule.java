package models;

import java.time.LocalDateTime;
import java.util.*;

public class Schedule {
    private Map<String, List<LocalDateTime>> presenterSchedules;
    private Map<String, List<LocalDateTime>> attendeeSchedules;

    public Schedule() {
        this.presenterSchedules = new HashMap<>();
        this.attendeeSchedules = new HashMap<>();
    }

    public boolean checkPresenterAvailability(String presenterId, LocalDateTime dateTime) {
        List<LocalDateTime> schedule = presenterSchedules.get(presenterId);
        if (schedule == null) return true;

        for (LocalDateTime existingTime : schedule) {
            if (Math.abs(existingTime.getHour() - dateTime.getHour()) < 2 &&
                    existingTime.toLocalDate().equals(dateTime.toLocalDate())) {
                return false;
            }
        }
        return true;
    }

    public boolean checkAttendeeAvailability(String attendeeId, LocalDateTime dateTime) {
        List<LocalDateTime> schedule = attendeeSchedules.get(attendeeId);
        if (schedule == null) return true;

        for (LocalDateTime existingTime : schedule) {
            if (existingTime.equals(dateTime)) {
                return false;
            }
        }
        return true;
    }

    public void addPresenterSchedule(String presenterId, LocalDateTime dateTime) {
        presenterSchedules.computeIfAbsent(presenterId, k -> new ArrayList<>()).add(dateTime);
    }

    public void addAttendeeSchedule(String attendeeId, LocalDateTime dateTime) {
        attendeeSchedules.computeIfAbsent(attendeeId, k -> new ArrayList<>()).add(dateTime);
    }
}