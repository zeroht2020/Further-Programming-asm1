package models;

public class Ticket {
    public enum TicketType {
        GENERAL, VIP, EARLY_BIRD, STUDENT, GROUP
    }

    public enum PaymentStatus {
        PENDING, PAID, CANCELLED, REFUNDED
    }

    private String ticketId;
    private TicketType type;
    private double price;
    private PaymentStatus paymentStatus;
    private String attendeeId;
    private String eventId;

    public Ticket(String ticketId, TicketType type, double price,
                  PaymentStatus paymentStatus, String attendeeId, String eventId) {
        this.ticketId = ticketId;
        this.type = type;
        this.price = price;
        this.paymentStatus = paymentStatus;
        this.attendeeId = attendeeId;
        this.eventId = eventId;
    }

    // Getters and setters
    public String getTicketId() { return ticketId; }
    public TicketType getType() { return type; }
    public double getPrice() { return price; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public String getAttendeeId() { return attendeeId; }
    public String getEventId() { return eventId; }

    public void setPaymentStatus(PaymentStatus status) { this.paymentStatus = status; }

    @Override
    public String toString() {
        return String.format("%s,%s,%.2f,%s,%s,%s",
                ticketId, type.name(), price, paymentStatus.name(),
                attendeeId, eventId);
    }
}