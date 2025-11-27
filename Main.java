import services.EventManagementService;
import models.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    private static EventManagementService service = new EventManagementService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        service.loadData();

        boolean running = true;
        while (running) {
            displayMainMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        manageAttendees();
                        break;
                    case 2:
                        managePresenters();
                        break;
                    case 3:
                        manageEvents();
                        break;
                    case 4:
                        manageSessions();
                        break;
                    case 5:
                        manageTickets();
                        break;
                    case 6:
                        generateReports();
                        break;
                    case 7:
                        running = false;
                        service.saveData();
                        System.out.println("Data saved. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
                scanner.nextLine(); // Clear invalid input
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n====== Event Management System ======");
        System.out.println("1. Manage Attendees");
        System.out.println("2. Manage Presenters");
        System.out.println("3. Manage Events");
        System.out.println("4. Manage Sessions");
        System.out.println("5. Manage Tickets");
        System.out.println("6. Generate Reports");
        System.out.println("7. Exit and Save");
        System.out.print("Enter your choice: ");
    }

    private static void manageAttendees() {
        System.out.println("\n--- Attendee Management ---");
        System.out.println("1. Add Attendee");
        System.out.println("2. View All Attendees");
        System.out.println("3. Update Attendee");
        System.out.println("4. Delete Attendee");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addAttendee();
                    break;
                case 2:
                    viewAllAttendees();
                    break;
                case 3:
                    updateAttendee();
                    break;
                case 4:
                    deleteAttendee();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }

    private static void addAttendee() {
        try {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Full Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
            String dob = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();

            Attendee attendee = new Attendee(
                    id, name, LocalDate.parse(dob), email, phone
            );
            service.addAttendee(attendee);
            System.out.println("Attendee added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding attendee: " + e.getMessage());
        }
    }

    private static void viewAllAttendees() {
        List<Attendee> attendees = service.getAllAttendees();
        if (attendees.isEmpty()) {
            System.out.println("No attendees found.");
        } else {
            System.out.println("\n--- All Attendees ---");
            for (Attendee a : attendees) {
                System.out.printf("ID: %s, Name: %s, Email: %s\n",
                        a.getId(), a.getFullName(), a.getEmail());
            }
        }
    }

    private static void updateAttendee() {
        System.out.print("Enter Attendee ID to update: ");
        String id = scanner.nextLine();
        Attendee attendee = service.getAttendeeById(id);
        if (attendee == null) {
            System.out.println("Attendee not found.");
            return;
        }

        System.out.print("Enter new name (or press Enter to keep current): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) attendee.setFullName(name);

        System.out.print("Enter new email (or press Enter to keep current): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) attendee.setEmail(email);

        System.out.print("Enter new phone (or press Enter to keep current): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) attendee.setPhoneNumber(phone);

        service.updateAttendee(attendee);
        System.out.println("Attendee updated successfully!");
    }

    private static void deleteAttendee() {
        System.out.print("Enter Attendee ID to delete: ");
        String id = scanner.nextLine();
        service.deleteAttendee(id);
        System.out.println("Attendee deleted successfully!");
    }

    private static void managePresenters() {
        System.out.println("\n--- Presenter Management ---");
        System.out.println("1. Add Presenter");
        System.out.println("2. View All Presenters");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addPresenter();
                    break;
                case 2:
                    viewAllPresenters();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }

    private static void addPresenter() {
        try {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Full Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
            String dob = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine();

            System.out.println("Select Role:");
            System.out.println("1. Keynote Speaker");
            System.out.println("2. Panelist");
            System.out.println("3. Moderator");
            System.out.println("4. Workshop Leader");
            System.out.println("5. Guest Speaker");
            System.out.print("Enter choice: ");
            int roleChoice = scanner.nextInt();
            scanner.nextLine();

            Presenter.Role role = Presenter.Role.values()[roleChoice - 1];

            Presenter presenter = new Presenter(
                    id, name, LocalDate.parse(dob), email, phone, role
            );
            service.addPresenter(presenter);
            System.out.println("Presenter added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding presenter: " + e.getMessage());
        }
    }

    private static void viewAllPresenters() {
        List<Presenter> presenters = service.getAllPresenters();
        if (presenters.isEmpty()) {
            System.out.println("No presenters found.");
        } else {
            System.out.println("\n--- All Presenters ---");
            for (Presenter p : presenters) {
                System.out.printf("ID: %s, Name: %s, Role: %s\n",
                        p.getId(), p.getFullName(), p.getRole().getDisplayName());
            }
        }
    }

    private static void manageEvents() {
        System.out.println("\n--- Event Management ---");
        System.out.println("1. Add Event");
        System.out.println("2. View All Events");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addEvent();
                    break;
                case 2:
                    viewAllEvents();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }

    private static void addEvent() {
        try {
            System.out.print("Enter Event ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Event Name: ");
            String name = scanner.nextLine();

            System.out.println("Select Event Type:");
            System.out.println("1. Conference");
            System.out.println("2. Workshop");
            System.out.println("3. Concert");
            System.out.println("4. Exhibition");
            System.out.print("Enter choice: ");
            int typeChoice = scanner.nextInt();
            scanner.nextLine();

            Event.EventType type = Event.EventType.values()[typeChoice - 1];

            System.out.print("Enter Date and Time (YYYY-MM-DDTHH:MM:SS): ");
            String datetime = scanner.nextLine();
            System.out.print("Enter Location: ");
            String location = scanner.nextLine();
            System.out.print("Enter Duration (hours): ");
            int duration = scanner.nextInt();
            scanner.nextLine();

            Event event = new Event(
                    id, name, type, LocalDateTime.parse(datetime), location, duration
            );
            service.addEvent(event);
            System.out.println("Event added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding event: " + e.getMessage());
        }
    }

    private static void viewAllEvents() {
        List<Event> events = service.getAllEvents();
        if (events.isEmpty()) {
            System.out.println("No events found.");
        } else {
            System.out.println("\n--- All Events ---");
            for (Event e : events) {
                System.out.printf("ID: %s, Name: %s, Type: %s, Date: %s\n",
                        e.getEventId(), e.getName(), e.getType(),
                        e.getDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE));
            }
        }
    }

    private static void manageSessions() {
        System.out.println("\n--- Session Management ---");
        System.out.println("1. Add Session");
        System.out.println("2. View All Sessions");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addSession();
                    break;
                case 2:
                    viewAllSessions();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }

    private static void addSession() {
        try {
            System.out.print("Enter Session ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Title: ");
            String title = scanner.nextLine();
            System.out.print("Enter Description: ");
            String description = scanner.nextLine();
            System.out.print("Enter Date and Time (YYYY-MM-DDTHH:MM:SS): ");
            String datetime = scanner.nextLine();
            System.out.print("Enter Venue: ");
            String venue = scanner.nextLine();
            System.out.print("Enter Capacity: ");
            int capacity = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Event ID: ");
            String eventId = scanner.nextLine();

            Session session = new Session(
                    id, title, description, LocalDateTime.parse(datetime),
                    venue, capacity, eventId
            );
            service.addSession(session);
            System.out.println("Session added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding session: " + e.getMessage());
        }
    }

    private static void viewAllSessions() {
        List<Session> sessions = service.getAllSessions();
        if (sessions.isEmpty()) {
            System.out.println("No sessions found.");
        } else {
            System.out.println("\n--- All Sessions ---");
            for (Session s : sessions) {
                System.out.printf("ID: %s, Title: %s, Venue: %s, Capacity: %d\n",
                        s.getSessionId(), s.getTitle(), s.getVenue(), s.getCapacity());
            }
        }
    }

    private static void manageTickets() {
        System.out.println("\n--- Ticket Management ---");
        System.out.println("1. Add Ticket");
        System.out.println("2. View All Tickets");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTicket();
                    break;
                case 2:
                    viewAllTickets();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }

    private static void addTicket() {
        try {
            System.out.print("Enter Ticket ID: ");
            String id = scanner.nextLine();

            System.out.println("Select Ticket Type:");
            System.out.println("1. General");
            System.out.println("2. VIP");
            System.out.println("3. Early Bird");
            System.out.println("4. Student");
            System.out.println("5. Group");
            System.out.print("Enter choice: ");
            int typeChoice = scanner.nextInt();
            scanner.nextLine();

            Ticket.TicketType type = Ticket.TicketType.values()[typeChoice - 1];

            System.out.print("Enter Price: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("Select Payment Status:");
            System.out.println("1. Pending");
            System.out.println("2. Paid");
            System.out.println("3. Cancelled");
            System.out.println("4. Refunded");
            System.out.print("Enter choice: ");
            int statusChoice = scanner.nextInt();
            scanner.nextLine();

            Ticket.PaymentStatus status = Ticket.PaymentStatus.values()[statusChoice - 1];

            System.out.print("Enter Attendee ID: ");
            String attendeeId = scanner.nextLine();
            System.out.print("Enter Event ID: ");
            String eventId = scanner.nextLine();

            Ticket ticket = new Ticket(id, type, price, status, attendeeId, eventId);
            service.addTicket(ticket);
            System.out.println("Ticket added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding ticket: " + e.getMessage());
        }
    }

    private static void viewAllTickets() {
        List<Ticket> tickets = service.getAllTickets();
        if (tickets.isEmpty()) {
            System.out.println("No tickets found.");
        } else {
            System.out.println("\n--- All Tickets ---");
            for (Ticket t : tickets) {
                System.out.printf("ID: %s, Type: %s, Price: $%.2f, Status: %s\n",
                        t.getTicketId(), t.getType(), t.getPrice(), t.getPaymentStatus());
            }
        }
    }

    private static void generateReports() {
        System.out.println("\n--- Reports ---");
        System.out.println("1. Event Report");
        System.out.println("2. Attendance Report");
        System.out.println("3. Revenue Report");
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Event ID: ");
                    String eventId = scanner.nextLine();
                    System.out.println(service.generateEventReport(eventId));
                    break;
                case 2:
                    System.out.println(service.generateAttendanceReport());
                    break;
                case 3:
                    System.out.println(service.generateRevenueReport());
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input.");
            scanner.nextLine();
        }
    }
}


