package utils;

import models.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FileHandler {
    private static final String DATA_PATH = "data/";

    // Load methods
    public List<Attendee> loadAttendees() {
        List<Attendee> attendeeList = new ArrayList<>();
        File file = new File(DATA_PATH + "attendees.txt");
        if (!file.exists()) return attendeeList;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    Attendee attendee = new Attendee(
                            parts[0], parts[1],
                            LocalDate.parse(parts[2]),
                            parts[3], parts[4]
                    );

                    if (parts.length > 5 && !parts[5].isEmpty() && !parts[5].equals("")) {
                        String[] sessionIds = parts[5].split(";");
                        for (String sessionId : sessionIds) {
                            if (!sessionId.isEmpty()) attendee.addSession(sessionId);
                        }
                    }

                    if (parts.length > 6 && !parts[6].isEmpty() && !parts[6].equals("")) {
                        String[] ticketIds = parts[6].split(";");
                        for (String ticketId : ticketIds) {
                            if (!ticketId.isEmpty()) attendee.addTicket(ticketId);
                        }
                    }

                    attendeeList.add(attendee);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading attendees: " + e.getMessage());
        }
        return attendeeList;
    }

    public List<Presenter> loadPresenters() {
        List<Presenter> presenterList = new ArrayList<>();
        File file = new File(DATA_PATH + "presenters.txt");
        if (!file.exists()) return presenterList;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    Presenter presenter = new Presenter(
                            parts[0], parts[1],
                            LocalDate.parse(parts[2]),
                            parts[3], parts[4],
                            Presenter.Role.valueOf(parts[5])
                    );

                    if (parts.length > 6 && !parts[6].isEmpty() && !parts[6].equals("")) {
                        String[] sessionIds = parts[6].split(";");
                        for (String sessionId : sessionIds) {
                            if (!sessionId.isEmpty()) presenter.addSession(sessionId);
                        }
                    }

                    presenterList.add(presenter);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading presenters: " + e.getMessage());
        }
        return presenterList;
    }

    public List<Event> loadEvents() {
        List<Event> eventList = new ArrayList<>();
        File file = new File(DATA_PATH + "events.txt");
        if (!file.exists()) return eventList;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    Event event = new Event(
                            parts[0], parts[1],
                            Event.EventType.valueOf(parts[2]),
                            LocalDateTime.parse(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5])
                    );

                    if (parts.length > 6 && !parts[6].isEmpty() && !parts[6].equals("")) {
                        String[] sessionIds = parts[6].split(";");
                        for (String sessionId : sessionIds) {
                            if (!sessionId.isEmpty()) event.addSession(sessionId);
                        }
                    }

                    eventList.add(event);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading events: " + e.getMessage());
        }
        return eventList;
    }

    public List<Session> loadSessions() {
        List<Session> sessionList = new ArrayList<>();
        File file = new File(DATA_PATH + "sessions.txt");
        if (!file.exists()) return sessionList;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    Session session = new Session(
                            parts[0], parts[1], parts[2],
                            LocalDateTime.parse(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5]),
                            parts[6]
                    );

                    if (parts.length > 7 && !parts[7].isEmpty() && !parts[7].equals("")) {
                        String[] presenterIds = parts[7].split(";");
                        for (String presenterId : presenterIds) {
                            if (!presenterId.isEmpty()) session.addPresenter(presenterId);
                        }
                    }

                    sessionList.add(session);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading sessions: " + e.getMessage());
        }
        return sessionList;
    }

    public List<Ticket> loadTickets() {
        List<Ticket> ticketList = new ArrayList<>();
        File file = new File(DATA_PATH + "tickets.txt");
        if (!file.exists()) return ticketList;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    Ticket ticket = new Ticket(
                            parts[0],
                            Ticket.TicketType.valueOf(parts[1]),
                            Double.parseDouble(parts[2]),
                            Ticket.PaymentStatus.valueOf(parts[3]),
                            parts[4],
                            parts[5]
                    );
                    ticketList.add(ticket);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading tickets: " + e.getMessage());
        }
        return ticketList;
    }

    // Save methods
    public void saveAttendees(List<Attendee> attendees) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_PATH + "attendees.txt"))) {
            for (Attendee attendee : attendees) {
                writer.println(attendee.toString());
            }
        } catch (IOException e) {
            System.err.println("Error saving attendees: " + e.getMessage());
        }
    }

    public void savePresenters(List<Presenter> presenters) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_PATH + "presenters.txt"))) {
            for (Presenter presenter : presenters) {
                writer.println(presenter.toString());
            }
        } catch (IOException e) {
            System.err.println("Error saving presenters: " + e.getMessage());
        }
    }

    public void saveEvents(List<Event> events) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_PATH + "events.txt"))) {
            for (Event event : events) {
                writer.println(event.toString());
            }
        } catch (IOException e) {
            System.err.println("Error saving events: " + e.getMessage());
        }
    }

    public void saveSessions(List<Session> sessions) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_PATH + "sessions.txt"))) {
            for (Session session : sessions) {
                writer.println(session.toString());
            }
        } catch (IOException e) {
            System.err.println("Error saving sessions: " + e.getMessage());
        }
    }

    public void saveTickets(List<Ticket> tickets) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_PATH + "tickets.txt"))) {
            for (Ticket ticket : tickets) {
                writer.println(ticket.toString());
            }
        } catch (IOException e) {
            System.err.println("Error saving tickets: " + e.getMessage());
        }
    }
}