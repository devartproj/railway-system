package com.solvd.model;

import java.sql.Timestamp;

public class Ticket {
    private int ticketId;
    private int passengerId;
    private int scheduleId;
    private String seatNumber;
    private double price;
    private Timestamp purchaseDate;
    private String ticketClass;

    // Constructors, getters, setters
    public Ticket() {}

    public Ticket(int ticketId, int passengerId, int scheduleId, String seatNumber,
                  double price, Timestamp purchaseDate, String ticketClass) {
        this.ticketId = ticketId;
        this.passengerId = passengerId;
        this.scheduleId = scheduleId;
        this.seatNumber = seatNumber;
        this.price = price;
        this.purchaseDate = purchaseDate;
        this.ticketClass = ticketClass;
    }

    // Getters and setters...
    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }
    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int passengerId) { this.passengerId = passengerId; }
    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Timestamp getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(Timestamp purchaseDate) { this.purchaseDate = purchaseDate; }
    public String getTicketClass() { return ticketClass; }
    public void setTicketClass(String ticketClass) { this.ticketClass = ticketClass; }

    @Override
    public String toString() {
        return String.format("Ticket{id=%d, passengerId=%d, scheduleId=%d, price=%.2f}",
                ticketId, passengerId, scheduleId, price);
    }
}
