package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Train;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainDao {

    public List<Train> getAllTrains() {
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM trains";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Train train = new Train(
                        resultSet.getInt("train_id"),
                        resultSet.getString("train_number"),
                        resultSet.getString("train_name"),
                        resultSet.getInt("capacity"),
                        resultSet.getString("train_type"),
                        resultSet.getString("manufacturer")
                );
                trains.add(train);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return trains;
    }

    public Train getTrainById(int trainId) {
        String sql = "SELECT * FROM trains WHERE train_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, trainId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Train(
                            resultSet.getInt("train_id"),
                            resultSet.getString("train_number"),
                            resultSet.getString("train_name"),
                            resultSet.getInt("capacity"),
                            resultSet.getString("train_type"),
                            resultSet.getString("manufacturer")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addTrain(Train train) {
        String sql = "INSERT INTO trains (train_number, train_name, capacity, train_type, manufacturer) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, train.getTrainNumber());
            statement.setString(2, train.getTrainName());
            statement.setInt(3, train.getCapacity());
            statement.setString(4, train.getTrainType());
            statement.setString(5, train.getManufacturer());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateTrain(Train train) {
        String sql = "UPDATE trains SET train_number = ?, train_name = ?, capacity = ?, train_type = ?, manufacturer = ? WHERE train_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, train.getTrainNumber());
            statement.setString(2, train.getTrainName());
            statement.setInt(3, train.getCapacity());
            statement.setString(4, train.getTrainType());
            statement.setString(5, train.getManufacturer());
            statement.setInt(6, train.getTrainId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteTrain(int trainId) {
        String sql = "DELETE FROM trains WHERE train_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, trainId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}