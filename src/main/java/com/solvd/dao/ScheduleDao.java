package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Schedule;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScheduleDao {

    public List<Schedule> getAllSchedules() {
        List<Schedule> schedules = new ArrayList<>();
        String sql = "SELECT * FROM schedule";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Schedule schedule = new Schedule(
                        resultSet.getInt("schedule_id"),
                        resultSet.getInt("train_id"),
                        resultSet.getInt("route_id"),
                        resultSet.getTimestamp("departure_time"),
                        resultSet.getTimestamp("arrival_time"),
                        resultSet.getString("status")
                );
                schedules.add(schedule);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return schedules;
    }

    public Schedule getScheduleById(int scheduleId) {
        String sql = "SELECT * FROM schedule WHERE schedule_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, scheduleId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Schedule(
                            resultSet.getInt("schedule_id"),
                            resultSet.getInt("train_id"),
                            resultSet.getInt("route_id"),
                            resultSet.getTimestamp("departure_time"),
                            resultSet.getTimestamp("arrival_time"),
                            resultSet.getString("status")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addSchedule(Schedule schedule) {
        String sql = "INSERT INTO schedule (train_id, route_id, departure_time, arrival_time, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, schedule.getTrainId());
            statement.setInt(2, schedule.getRouteId());
            statement.setTimestamp(3, schedule.getDepartureTime());
            statement.setTimestamp(4, schedule.getArrivalTime());
            statement.setString(5, schedule.getStatus());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateSchedule(Schedule schedule) {
        String sql = "UPDATE schedule SET train_id = ?, route_id = ?, departure_time = ?, arrival_time = ?, status = ? WHERE schedule_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, schedule.getTrainId());
            statement.setInt(2, schedule.getRouteId());
            statement.setTimestamp(3, schedule.getDepartureTime());
            statement.setTimestamp(4, schedule.getArrivalTime());
            statement.setString(5, schedule.getStatus());
            statement.setInt(6, schedule.getScheduleId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteSchedule(int scheduleId) {
        String sql = "DELETE FROM schedule WHERE schedule_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, scheduleId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}