package models;

import java.time.LocalDate;
import java.util.*;

public class Presenter extends Person {
    public enum Role {
        KEYNOTE_SPEAKER("Keynote Speaker"),
        PANELIST("Panelist"),
        MODERATOR("Moderator"),
        WORKSHOP_LEADER("Workshop Leader"),
        GUEST_SPEAKER("Guest Speaker");

        private String displayName;

        Role(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() { return displayName; }
    }

    private Role role;
    private List<String> assignedSessionIds;

    public Presenter(String id, String fullName, LocalDate dateOfBirth,
                     String email, String phoneNumber, Role role) {
        super(id, fullName, dateOfBirth, email, phoneNumber);
        this.role = role;
        this.assignedSessionIds = new ArrayList<>();
    }

    public void addSession(String sessionId) {
        if (!assignedSessionIds.contains(sessionId)) {
            assignedSessionIds.add(sessionId);
        }
    }

    // Getters and setters
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public List<String> getAssignedSessionIds() { return assignedSessionIds; }

    @Override
    public String toString() {
        return super.toString() + "," + role.name() + "," +
                String.join(";", assignedSessionIds);
    }
}