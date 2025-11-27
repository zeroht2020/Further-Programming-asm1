package models;

import java.time.LocalDate;
import java.util.*;

public class Attendee extends Person {
    private List<String> registeredSessionIds;
    private List<String> purchasedTicketIds;

    public Attendee(String id, String fullName, LocalDate dateOfBirth,
                    String email, String phoneNumber) {
        super(id, fullName, dateOfBirth, email, phoneNumber);
        this.registeredSessionIds = new ArrayList<>();
        this.purchasedTicketIds = new ArrayList<>();
    }

    public void addSession(String sessionId) {
        if (!registeredSessionIds.contains(sessionId)) {
            registeredSessionIds.add(sessionId);
        }
    }

    public void addTicket(String ticketId) {
        if (!purchasedTicketIds.contains(ticketId)) {
            purchasedTicketIds.add(ticketId);
        }
    }

    // Getters and setters
    public List<String> getRegisteredSessionIds() { return registeredSessionIds; }
    public List<String> getPurchasedTicketIds() { return purchasedTicketIds; }

    @Override
    public String toString() {
        return super.toString() + "," +
                String.join(";", registeredSessionIds) + "," +
                String.join(";", purchasedTicketIds);
    }
}