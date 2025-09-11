package com.solvd.mybatisimpl.dao;

import com.solvd.model.Ticket;

import java.util.List;

public interface ITicketDao {
    List<Ticket> getAllTickets();

    Ticket getTicketById(int ticketId);

    List<Ticket> getTicketsByPassengerId(int passengerId);

    boolean addTicket(Ticket ticket);

    boolean updateTicket(Ticket ticket);

    boolean deleteTicket(int ticketId);
}
