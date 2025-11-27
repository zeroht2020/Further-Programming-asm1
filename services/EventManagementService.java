package services;

import interfaces.EventManager;
import models.*;
import utils.FileHandler;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class EventManagementService implements EventManager {
    private Map<String, Attendee> attendees;
    private Map<String, Presenter> presenters;
    private Map<String, Event> events;
    private Map<String, Session> sessions;
    private Map<String, Ticket> tickets;
    private FileHandler fileHandler;

    public EventManagementService() {
        this.attendees = new HashMap<>();
        this.presenters = new HashMap<>();
        this.events = new HashMap<>();
        this.sessions = new HashMap<>();
        this.tickets = new HashMap<>();
        this.fileHandler = new FileHandler();
    }

    // Attendee operations
    @Override
    public void addAttendee(Attendee attendee) {
        attendees.put(attendee.getId(), attendee);
    }

    @Override
    public void updateAttendee(Attendee attendee) {
        if (attendees.containsKey(attendee.getId())) {
            attendees.put(attendee.getId(), attendee);
        }
    }

    @Override
    public void deleteAttendee(String attendeeId) {
        attendees.remove(attendeeId);
    }

    @Override
    public Attendee getAttendeeById(String id) {
        return attendees.get(id);
    }

    @Override
    public List<Attendee> getAllAttendees() {
        return new ArrayList<>(attendees.values());
    }

    // Presenter operations
    @Override
    public void addPresenter(Presenter presenter) {
        presenters.put(presenter.getId(), presenter);
    }

    @Override
    public void updatePresenter(Presenter presenter) {
        if (presenters.containsKey(presenter.getId())) {
            presenters.put(presenter.getId(), presenter);
        }
    }

    @Override
    public void deletePresenter(String presenterId) {
        presenters.remove(presenterId);
    }

    @Override
    public Presenter getPresenterById(String id) {
        return presenters.get(id);
    }

    @Override
    public List<Presenter> getAllPresenters() {
        return new ArrayList<>(presenters.values());
    }

    @Override
    public List<Presenter> getPresentersByRole(Presenter.Role role) {
        return presenters.values().stream()
                .filter(p -> p.getRole() == role)
                .collect(Collectors.toList());
    }

    // Event operations
    @Override
    public void addEvent(Event event) {
        events.put(event.getEventId(), event);
    }

    @Override
    public void updateEvent(Event event) {
        if (events.containsKey(event.getEventId())) {
            events.put(event.getEventId(), event);
        }
    }

    @Override
    public void deleteEvent(String eventId) {
        events.remove(eventId);
    }

    @Override
    public Event getEventById(String id) {
        return events.get(id);
    }

    @Override
    public List<Event> getAllEvents() {
        return new ArrayList<>(events.values());
    }

    @Override
    public List<Event> getEventsByType(Event.EventType type) {
        return events.values().stream()
                .filter(e -> e.getType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public List<Event> getEventsByDate(LocalDateTime date) {
        return events.values().stream()
                .filter(e -> e.getDateTime().toLocalDate().equals(date.toLocalDate()))
                .collect(Collectors.toList());
    }

    // Session operations
    @Override
    public void addSession(Session session) {
        sessions.put(session.getSessionId(), session);
    }

    @Override
    public void updateSession(Session session) {
        if (sessions.containsKey(session.getSessionId())) {
            sessions.put(session.getSessionId(), session);
        }
    }

    @Override
    public void deleteSession(String sessionId) {
        sessions.remove(sessionId);
    }

    @Override
    public Session getSessionById(String id) {
        return sessions.get(id);
    }

    @Override
    public List<Session> getAllSessions() {
        return new ArrayList<>(sessions.values());
    }

    @Override
    public List<Session> getSessionsByDate(LocalDateTime date) {
        return sessions.values().stream()
                .filter(s -> s.getScheduledDateTime().toLocalDate().equals(date.toLocalDate()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Session> getSessionsByPresenter(String presenterName) {
        List<Session> result = new ArrayList<>();
        Presenter presenter = presenters.values().stream()
                .filter(p -> p.getFullName().equalsIgnoreCase(presenterName))
                .findFirst()
                .orElse(null);

        if (presenter != null) {
            for (String sessionId : presenter.getAssignedSessionIds()) {
                Session session = sessions.get(sessionId);
                if (session != null) {
                    result.add(session);
                }
            }
        }
        return result;
    }

    // Ticket operations
    @Override
    public void addTicket(Ticket ticket) {
        tickets.put(ticket.getTicketId(), ticket);
    }

    @Override
    public void updateTicket(Ticket ticket) {
        if (tickets.containsKey(ticket.getTicketId())) {
            tickets.put(ticket.getTicketId(), ticket);
        }
    }

    @Override
    public void deleteTicket(String ticketId) {
        tickets.remove(ticketId);
    }

    @Override
    public Ticket getTicketById(String id) {
        return tickets.get(id);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets.values());
    }

    @Override
    public List<Ticket> getTicketsByType(Ticket.TicketType type) {
        return tickets.values().stream()
                .filter(t -> t.getType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public List<Ticket> getTicketsByEvent(String eventId) {
        return tickets.values().stream()
                .filter(t -> t.getEventId().equals(eventId))
                .collect(Collectors.toList());
    }

    // Reporting
    @Override
    public String generateEventReport(String eventId) {
        Event event = events.get(eventId);
        if (event == null) return "Event not found";

        StringBuilder report = new StringBuilder();
        report.append("===== EVENT REPORT =====\n");
        report.append("Event: ").append(event.getName()).append("\n");
        report.append("Type: ").append(event.getType()).append("\n");
        report.append("Date: ").append(event.getDateTime()).append("\n");
        report.append("Location: ").append(event.getLocation()).append("\n");
        report.append("Duration: ").append(event.getDuration()).append(" hours\n");

        List<Ticket> eventTickets = getTicketsByEvent(eventId);
        report.append("Tickets Sold: ").append(eventTickets.size()).append("\n");

        double totalRevenue = eventTickets.stream()
                .filter(t -> t.getPaymentStatus() == Ticket.PaymentStatus.PAID)
                .mapToDouble(Ticket::getPrice)
                .sum();
        report.append("Total Revenue: $").append(String.format("%.2f", totalRevenue)).append("\n");

        return report.toString();
    }

    @Override
    public String generateAttendanceReport() {
        StringBuilder report = new StringBuilder();
        report.append("===== ATTENDANCE REPORT =====\n");
        report.append("Total Attendees: ").append(attendees.size()).append("\n");
        report.append("Total Events: ").append(events.size()).append("\n");
        report.append("Total Sessions: ").append(sessions.size()).append("\n");

        for (Event event : events.values()) {
            List<Ticket> eventTickets = getTicketsByEvent(event.getEventId());
            report.append("\n").append(event.getName()).append(": ")
                    .append(eventTickets.size()).append(" attendees");
        }

        return report.toString();
    }

    @Override
    public String generateRevenueReport() {
        StringBuilder report = new StringBuilder();
        report.append("===== REVENUE REPORT =====\n");

        double totalRevenue = tickets.values().stream()
                .filter(t -> t.getPaymentStatus() == Ticket.PaymentStatus.PAID)
                .mapToDouble(Ticket::getPrice)
                .sum();

        report.append("Total Revenue: $").append(String.format("%.2f", totalRevenue)).append("\n\n");

        for (Event event : events.values()) {
            List<Ticket> eventTickets = getTicketsByEvent(event.getEventId());
            double eventRevenue = eventTickets.stream()
                    .filter(t -> t.getPaymentStatus() == Ticket.PaymentStatus.PAID)
                    .mapToDouble(Ticket::getPrice)
                    .sum();
            report.append(event.getName()).append(": $")
                    .append(String.format("%.2f", eventRevenue)).append("\n");
        }

        return report.toString();
    }

    // File operations
    @Override
    public void loadData() {
        List<Attendee> attendeeList = fileHandler.loadAttendees();
        for (Attendee a : attendeeList) {
            attendees.put(a.getId(), a);
        }

        List<Presenter> presenterList = fileHandler.loadPresenters();
        for (Presenter p : presenterList) {
            presenters.put(p.getId(), p);
        }

        List<Event> eventList = fileHandler.loadEvents();
        for (Event e : eventList) {
            events.put(e.getEventId(), e);
        }

        List<Session> sessionList = fileHandler.loadSessions();
        for (Session s : sessionList) {
            sessions.put(s.getSessionId(), s);
        }

        List<Ticket> ticketList = fileHandler.loadTickets();
        for (Ticket t : ticketList) {
            tickets.put(t.getTicketId(), t);
        }

        System.out.println("Data loaded successfully!");
    }

    @Override
    public void saveData() {
        fileHandler.saveAttendees(new ArrayList<>(attendees.values()));
        fileHandler.savePresenters(new ArrayList<>(presenters.values()));
        fileHandler.saveEvents(new ArrayList<>(events.values()));
        fileHandler.saveSessions(new ArrayList<>(sessions.values()));
        fileHandler.saveTickets(new ArrayList<>(tickets.values()));
        System.out.println("Data saved successfully!");
    }
}