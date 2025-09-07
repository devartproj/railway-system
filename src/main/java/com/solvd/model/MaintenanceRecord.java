package com.solvd.model;

import java.time.LocalDate;

public class MaintenanceRecord {
    private int id;
    private int trainId;
    private LocalDate date;
    private String type;
    private double cost;
    private String description;

    public MaintenanceRecord() {
    }

    public MaintenanceRecord(int id, int trainId, LocalDate date, String type, double cost, String description) {
        this.id = id;
        this.trainId = trainId;
        this.date = date;
        this.type = type;
        this.cost = cost;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTrainId() {
        return trainId;
    }

    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("MaintenanceRecord{id=%d, trainId=%d, type='%s', cost=%.2f}",
                id, trainId, type, cost);
    }
}