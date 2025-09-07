package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Passenger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDao {

    public List<Passenger> getAllPassengers() {
        List<Passenger> passengers = new ArrayList<>();
        String sql = "SELECT * FROM passengers";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Passenger passenger = new Passenger(
                        resultSet.getInt("passenger_id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("email"),
                        resultSet.getString("phone"),
                        resultSet.getDate("date_of_birth")
                );
                passengers.add(passenger);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return passengers;
    }

    public Passenger getPassengerById(int passengerId) {
        String sql = "SELECT * FROM passengers WHERE passenger_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, passengerId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Passenger(
                            resultSet.getInt("passenger_id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getString("email"),
                            resultSet.getString("phone"),
                            resultSet.getDate("date_of_birth")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addPassenger(Passenger passenger) {
        String sql = "INSERT INTO passengers (first_name, last_name, email, phone, date_of_birth) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, passenger.getFirstName());
            statement.setString(2, passenger.getLastName());
            statement.setString(3, passenger.getEmail());
            statement.setString(4, passenger.getPhone());
            statement.setDate(5, passenger.getDateOfBirth());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updatePassenger(Passenger passenger) {
        String sql = "UPDATE passengers SET first_name = ?, last_name = ?, email = ?, phone = ?, date_of_birth = ? WHERE passenger_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, passenger.getFirstName());
            statement.setString(2, passenger.getLastName());
            statement.setString(3, passenger.getEmail());
            statement.setString(4, passenger.getPhone());
            statement.setDate(5, passenger.getDateOfBirth());
            statement.setInt(6, passenger.getPassengerId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deletePassenger(int passengerId) {
        String sql = "DELETE FROM passengers WHERE passenger_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, passengerId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}