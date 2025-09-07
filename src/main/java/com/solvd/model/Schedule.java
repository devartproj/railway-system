package com.solvd.model;

import java.sql.Timestamp;

public class Schedule {
    private int scheduleId;
    private int trainId;
    private int routeId;
    private Timestamp departureTime;
    private Timestamp arrivalTime;
    private String status;

    // Constructors, getters, setters
    public Schedule() {}

    public Schedule(int scheduleId, int trainId, int routeId, Timestamp departureTime,
                    Timestamp arrivalTime, String status) {
        this.scheduleId = scheduleId;
        this.trainId = trainId;
        this.routeId = routeId;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
    }

    // Getters and setters...
    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }
    public int getTrainId() { return trainId; }
    public void setTrainId(int trainId) { this.trainId = trainId; }
    public int getRouteId() { return routeId; }
    public void setRouteId(int routeId) { this.routeId = routeId; }
    public Timestamp getDepartureTime() { return departureTime; }
    public void setDepartureTime(Timestamp departureTime) { this.departureTime = departureTime; }
    public Timestamp getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Timestamp arrivalTime) { this.arrivalTime = arrivalTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Schedule{id=%d, trainId=%d, routeId=%d, departure=%s}",
                scheduleId, trainId, routeId, departureTime);
    }
}