package com.solvd.service;

import com.solvd.dao.RouteDao;
import com.solvd.model.Route;

import java.util.ArrayList;
import java.util.List;

public class RouteService implements IRouteService {
    private final RouteDao routeDao;

    public RouteService() {
        this.routeDao = new RouteDao();
    }

    public List<Route> getAllRoutes() {
        return routeDao.getAllRoutes();
    }

    public Route getRouteById(int routeId) {
        return routeDao.getRouteById(routeId);
    }

    @Override
    public List<Route> getLongDistanceRoutes(int minDistance) {
        List<Route> allRoutes = getAllRoutes();
        List<Route> longDistanceRoutes = new ArrayList<>();

        for (Route route : allRoutes) {
            // Using the correct getter method for distance property
            if (route.getTotalDistanceKm() > minDistance) {
                longDistanceRoutes.add(route);
            }
        }

        return longDistanceRoutes;
    }

    public boolean addRoute(String routeName, int startStationId, int endStationId, double totalDistanceKm) {
        Route route = new Route();
        route.setRouteName(routeName);
        route.setStartStationId(startStationId);
        route.setEndStationId(endStationId);
        route.setTotalDistanceKm(totalDistanceKm);
        return routeDao.addRoute(route);
    }

    public boolean updateRoute(int routeId, String routeName, int startStationId, int endStationId, double totalDistanceKm) {
        Route route = new Route();
        route.setRouteId(routeId);
        route.setRouteName(routeName);
        route.setStartStationId(startStationId);
        route.setEndStationId(endStationId);
        route.setTotalDistanceKm(totalDistanceKm);
        return routeDao.updateRoute(route);
    }

    public boolean deleteRoute(int routeId) {
        return routeDao.deleteRoute(routeId);
    }

    public void printAllRoutes() {
        List<Route> routes = getAllRoutes();
        System.out.println("=== All Routes ===");
        for (Route route : routes) {
            System.out.println(route);
        }
        System.out.println("==================");
    }

    public List<Route> getLongDistanceRoutes(double minDistance) {
        List<Route> routes = getAllRoutes();
        return routes.stream()
                .filter(route -> route.getTotalDistanceKm() > minDistance)
                .toList();
    }
}