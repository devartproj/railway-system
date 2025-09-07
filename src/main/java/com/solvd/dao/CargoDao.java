package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Cargo;
import com.solvd.util.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CargoDao {

    public List<Cargo> getAllCargoShipments() {
        List<Cargo> cargoShipments = new ArrayList<>();
        String sql = "SELECT * FROM cargo_shipments";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Cargo cargo = new Cargo(
                        resultSet.getInt("shipment_id"),
                        resultSet.getInt("schedule_id"),
                        resultSet.getInt("cargo_type_id"),
                        resultSet.getDouble("weight_kg"),
                        resultSet.getString("sender_name"),
                        resultSet.getString("receiver_name"),
                        resultSet.getDouble("shipment_value")
                );
                cargoShipments.add(cargo);
            }
        } catch (SQLException e) {
            Logger.error("Error getting all cargo shipments", e);
            throw new RuntimeException("Database error", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Logger.error("Interrupted while getting connection", e);
            throw new RuntimeException("Interrupted", e);
        }
        return cargoShipments;
    }

    public Cargo getCargoById(int shipmentId) {
        String sql = "SELECT * FROM cargo_shipments WHERE shipment_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, shipmentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Cargo(
                            resultSet.getInt("shipment_id"),
                            resultSet.getInt("schedule_id"),
                            resultSet.getInt("cargo_type_id"),
                            resultSet.getDouble("weight_kg"),
                            resultSet.getString("sender_name"),
                            resultSet.getString("receiver_name"),
                            resultSet.getDouble("shipment_value")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addCargo(Cargo cargo) {
        String sql = "INSERT INTO cargo_shipments (schedule_id, cargo_type_id, weight_kg, sender_name, receiver_name, shipment_value) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cargo.getScheduleId());
            statement.setInt(2, cargo.getCargoTypeId());
            statement.setDouble(3, cargo.getWeightKg());
            statement.setString(4, cargo.getSenderName());
            statement.setString(5, cargo.getReceiverName());
            statement.setDouble(6, cargo.getShipmentValue());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateCargo(Cargo cargo) {
        String sql = "UPDATE cargo_shipments SET schedule_id = ?, cargo_type_id = ?, weight_kg = ?, sender_name = ?, receiver_name = ?, shipment_value = ? WHERE shipment_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, cargo.getScheduleId());
            statement.setInt(2, cargo.getCargoTypeId());
            statement.setDouble(3, cargo.getWeightKg());
            statement.setString(4, cargo.getSenderName());
            statement.setString(5, cargo.getReceiverName());
            statement.setDouble(6, cargo.getShipmentValue());
            statement.setInt(7, cargo.getShipmentId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteCargo(int shipmentId) {
        String sql = "DELETE FROM cargo_shipments WHERE shipment_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, shipmentId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}