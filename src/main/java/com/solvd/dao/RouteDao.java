package com.solvd.dao;

import com.solvd.connection.ConnectionPool;
import com.solvd.model.Route;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RouteDao {

    public List<Route> getAllRoutes() {
        List<Route> routes = new ArrayList<>();
        String sql = "SELECT * FROM routes";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Route route = new Route(
                        resultSet.getInt("route_id"),
                        resultSet.getString("route_name"),
                        resultSet.getInt("start_station_id"),
                        resultSet.getInt("end_station_id"),
                        resultSet.getDouble("total_distance_km")
                );
                routes.add(route);
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return routes;
    }

    public Route getRouteById(int routeId) {
        String sql = "SELECT * FROM routes WHERE route_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, routeId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Route(
                            resultSet.getInt("route_id"),
                            resultSet.getString("route_name"),
                            resultSet.getInt("start_station_id"),
                            resultSet.getInt("end_station_id"),
                            resultSet.getDouble("total_distance_km")
                    );
                }
            }
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addRoute(Route route) {
        String sql = "INSERT INTO routes (route_name, start_station_id, end_station_id, total_distance_km) VALUES (?, ?, ?, ?)";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, route.getRouteName());
            statement.setInt(2, route.getStartStationId());
            statement.setInt(3, route.getEndStationId());
            statement.setDouble(4, route.getTotalDistanceKm());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateRoute(Route route) {
        String sql = "UPDATE routes SET route_name = ?, start_station_id = ?, end_station_id = ?, total_distance_km = ? WHERE route_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, route.getRouteName());
            statement.setInt(2, route.getStartStationId());
            statement.setInt(3, route.getEndStationId());
            statement.setDouble(4, route.getTotalDistanceKm());
            statement.setInt(5, route.getRouteId());

            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteRoute(int routeId) {
        String sql = "DELETE FROM routes WHERE route_id = ?";

        try (Connection connection = ConnectionPool.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, routeId);
            return statement.executeUpdate() > 0;
        } catch (SQLException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}