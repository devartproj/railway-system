package com.solvd.service;

import com.solvd.dao.PassengerDao;
import com.solvd.dao.ScheduleDao;
import com.solvd.dao.TicketDao;
import com.solvd.model.Passenger;
import com.solvd.model.Schedule;
import com.solvd.model.Ticket;

import java.sql.Timestamp;
import java.util.List;

public class BookingService {
    private final PassengerDao passengerDao;
    private final ScheduleDao scheduleDao;
    private final TicketDao ticketDao;

    public BookingService() {
        this.passengerDao = new PassengerDao();
        this.scheduleDao = new ScheduleDao();
        this.ticketDao = new TicketDao();
    }

    public boolean bookTicket(int passengerId, int scheduleId, String seatNumber, double price, String ticketClass) {
        Ticket ticket = new Ticket();
        ticket.setPassengerId(passengerId);
        ticket.setScheduleId(scheduleId);
        ticket.setSeatNumber(seatNumber);
        ticket.setPrice(price);
        ticket.setTicketClass(ticketClass);
        ticket.setPurchaseDate(new Timestamp(System.currentTimeMillis()));

        return ticketDao.addTicket(ticket);
    }

    public boolean cancelTicket(int ticketId) {
        return ticketDao.deleteTicket(ticketId);
    }

    public List<Ticket> getPassengerTickets(int passengerId) {
        List<Ticket> allTickets = ticketDao.getAllTickets();
        return allTickets.stream()
                .filter(ticket -> ticket.getPassengerId() == passengerId)
                .toList();
    }

    public List<Schedule> getAvailableSchedules() {
        return scheduleDao.getAllSchedules().stream()
                .filter(schedule -> "On Time".equals(schedule.getStatus()))
                .toList();
    }

    public boolean registerPassenger(String firstName, String lastName, String email, String phone, java.sql.Date dateOfBirth) {
        Passenger passenger = new Passenger();
        passenger.setFirstName(firstName);
        passenger.setLastName(lastName);
        passenger.setEmail(email);
        passenger.setPhone(phone);
        passenger.setDateOfBirth(dateOfBirth);

        return passengerDao.addPassenger(passenger);
    }

    public void printAllBookings() {
        List<Ticket> tickets = ticketDao.getAllTickets();
        System.out.println("=== All Bookings ===");
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
        System.out.println("====================");
    }
}