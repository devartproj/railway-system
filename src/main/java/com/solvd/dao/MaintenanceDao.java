package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Maintenance;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaintenanceDao {

    public List<Maintenance> getAllMaintenance() {
        List<Maintenance> maintenanceList = new ArrayList<>();
        String sql = "SELECT * FROM maintenance";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Maintenance maintenance = new Maintenance(
                        resultSet.getInt("maintenance_id"),
                        resultSet.getInt("train_id"),
                        resultSet.getDate("maintenance_date"),
                        resultSet.getString("maintenance_type"),
                        resultSet.getDouble("cost"),
                        resultSet.getString("description")
                );
                maintenanceList.add(maintenance);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return maintenanceList;
    }
}