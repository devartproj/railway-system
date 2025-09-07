package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Station;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StationDao {

    public List<Station> getAllStations() {
        List<Station> stations = new ArrayList<>();
        String sql = "SELECT * FROM stations";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Station station = new Station(
                        resultSet.getInt("station_id"),
                        resultSet.getString("station_name"),
                        resultSet.getString("city"),
                        resultSet.getInt("capacity"),
                        resultSet.getString("opening_date")
                );
                stations.add(station);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return stations;
    }

    public Station getStationById(int stationId) {
        String sql = "SELECT * FROM stations WHERE station_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, stationId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Station(
                            resultSet.getInt("station_id"),
                            resultSet.getString("station_name"),
                            resultSet.getString("city"),
                            resultSet.getInt("capacity"),
                            resultSet.getString("opening_date")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addStation(Station station) {
        String sql = "INSERT INTO stations (station_name, city, capacity, opening_date) VALUES (?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, station.getStationName());
            statement.setString(2, station.getCity());
            statement.setInt(3, station.getCapacity());
            statement.setString(4, station.getOpeningDate());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStation(Station station) {
        String sql = "UPDATE stations SET station_name = ?, city = ?, capacity = ?, opening_date = ? WHERE station_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, station.getStationName());
            statement.setString(2, station.getCity());
            statement.setInt(3, station.getCapacity());
            statement.setString(4, station.getOpeningDate());
            statement.setInt(5, station.getStationId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteStation(int stationId) {
        String sql = "DELETE FROM stations WHERE station_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, stationId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}