package interfaces;

import models.*;
import java.time.LocalDateTime;
import java.util.List;

public interface EventManager {
    // Attendee operations
    void addAttendee(Attendee attendee);
    void updateAttendee(Attendee attendee);
    void deleteAttendee(String attendeeId);
    Attendee getAttendeeById(String id);
    List<Attendee> getAllAttendees();

    // Presenter operations
    void addPresenter(Presenter presenter);
    void updatePresenter(Presenter presenter);
    void deletePresenter(String presenterId);
    Presenter getPresenterById(String id);
    List<Presenter> getAllPresenters();
    List<Presenter> getPresentersByRole(Presenter.Role role);

    // Event operations
    void addEvent(Event event);
    void updateEvent(Event event);
    void deleteEvent(String eventId);
    Event getEventById(String id);
    List<Event> getAllEvents();
    List<Event> getEventsByType(Event.EventType type);
    List<Event> getEventsByDate(LocalDateTime date);

    // Session operations
    void addSession(Session session);
    void updateSession(Session session);
    void deleteSession(String sessionId);
    Session getSessionById(String id);
    List<Session> getAllSessions();
    List<Session> getSessionsByDate(LocalDateTime date);
    List<Session> getSessionsByPresenter(String presenterName);

    // Ticket operations
    void addTicket(Ticket ticket);
    void updateTicket(Ticket ticket);
    void deleteTicket(String ticketId);
    Ticket getTicketById(String id);
    List<Ticket> getAllTickets();
    List<Ticket> getTicketsByType(Ticket.TicketType type);
    List<Ticket> getTicketsByEvent(String eventId);

    // Reporting
    String generateEventReport(String eventId);
    String generateAttendanceReport();
    String generateRevenueReport();

    // File operations
    void loadData();
    void saveData();
}