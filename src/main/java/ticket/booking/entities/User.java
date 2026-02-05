package ticket.booking.entities;

import java.util.ArrayList;
import java.util.List;

public class User {

    private String name;
    private String hashedPassword;
    private List<Ticket> ticketsBooked;
    private String userId;

    // Required for Jackson
    public User() {
        this.ticketsBooked = new ArrayList<>();
    }

    public User(String name, String hashedPassword, List<Ticket> ticketsBooked, String userId) {
        this.name = name;
        this.hashedPassword = hashedPassword;
        this.ticketsBooked = ticketsBooked != null ? ticketsBooked : new ArrayList<>();
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public List<Ticket> getTicketsBooked() {
        return ticketsBooked;
    }

    public String getUserId() {
        return userId;
    }

    public void printTickets() {
        if (ticketsBooked.isEmpty()) {
            System.out.println("No tickets booked.");
            return;
        }

        for (Ticket ticket : ticketsBooked) {
            System.out.println(ticket.getTicketInfo());
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public void setTicketsBooked(List<Ticket> ticketsBooked) {
        this.ticketsBooked = ticketsBooked != null ? ticketsBooked : new ArrayList<>();
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
