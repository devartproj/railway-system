package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDao {

    public List<Ticket> getAllTickets() {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT * FROM tickets";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Ticket ticket = new Ticket(
                        resultSet.getInt("ticket_id"),
                        resultSet.getInt("passenger_id"),
                        resultSet.getInt("schedule_id"),
                        resultSet.getString("seat_number"),
                        resultSet.getDouble("price"),
                        resultSet.getTimestamp("purchase_date"),
                        resultSet.getString("class")
                );
                tickets.add(ticket);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    public Ticket getTicketById(int ticketId) {
        String sql = "SELECT * FROM tickets WHERE ticket_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, ticketId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Ticket(
                            resultSet.getInt("ticket_id"),
                            resultSet.getInt("passenger_id"),
                            resultSet.getInt("schedule_id"),
                            resultSet.getString("seat_number"),
                            resultSet.getDouble("price"),
                            resultSet.getTimestamp("purchase_date"),
                            resultSet.getString("class")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addTicket(Ticket ticket) {
        String sql = "INSERT INTO tickets (passenger_id, schedule_id, seat_number, price, class) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, ticket.getPassengerId());
            statement.setInt(2, ticket.getScheduleId());
            statement.setString(3, ticket.getSeatNumber());
            statement.setDouble(4, ticket.getPrice());
            statement.setString(5, ticket.getTicketClass());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateTicket(Ticket ticket) {
        String sql = "UPDATE tickets SET passenger_id = ?, schedule_id = ?, seat_number = ?, price = ?, class = ? WHERE ticket_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, ticket.getPassengerId());
            statement.setInt(2, ticket.getScheduleId());
            statement.setString(3, ticket.getSeatNumber());
            statement.setDouble(4, ticket.getPrice());
            statement.setString(5, ticket.getTicketClass());
            statement.setInt(6, ticket.getTicketId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteTicket(int ticketId) {
        String sql = "DELETE FROM tickets WHERE ticket_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, ticketId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}