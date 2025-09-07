package com.solvd.model;

public class Route {
    private int routeId;
    private String routeName;
    private int startStationId;
    private int endStationId;
    private double totalDistanceKm;

    // Constructors, getters, setters
    public Route() {}

    public Route(int routeId, String routeName, int startStationId, int endStationId, double totalDistanceKm) {
        this.routeId = routeId;
        this.routeName = routeName;
        this.startStationId = startStationId;
        this.endStationId = endStationId;
        this.totalDistanceKm = totalDistanceKm;
    }

    // Getters and setters...
    public int getRouteId() { return routeId; }
    public void setRouteId(int routeId) { this.routeId = routeId; }
    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }
    public int getStartStationId() { return startStationId; }
    public void setStartStationId(int startStationId) { this.startStationId = startStationId; }
    public int getEndStationId() { return endStationId; }
    public void setEndStationId(int endStationId) { this.endStationId = endStationId; }
    public double getTotalDistanceKm() { return totalDistanceKm; }
    public void setTotalDistanceKm(double totalDistanceKm) { this.totalDistanceKm = totalDistanceKm; }

    @Override
    public String toString() {
        return String.format("Route{id=%d, name='%s', distance=%.2f km}",
                routeId, routeName, totalDistanceKm);
    }
}