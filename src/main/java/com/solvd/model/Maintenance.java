package com.solvd.model;

import java.sql.Date;

public class Maintenance {
    private int maintenanceId;
    private int trainId;
    private Date maintenanceDate;
    private String maintenanceType;
    private double cost;
    private String description;

    public Maintenance() {}

    public Maintenance(int maintenanceId, int trainId, Date maintenanceDate,
                       String maintenanceType, double cost, String description) {
        this.maintenanceId = maintenanceId;
        this.trainId = trainId;
        this.maintenanceDate = maintenanceDate;
        this.maintenanceType = maintenanceType;
        this.cost = cost;
        this.description = description;
    }

    // Getters and setters...
    public int getMaintenanceId() { return maintenanceId; }
    public void setMaintenanceId(int maintenanceId) { this.maintenanceId = maintenanceId; }
    public int getTrainId() { return trainId; }
    public void setTrainId(int trainId) { this.trainId = trainId; }
    public Date getMaintenanceDate() { return maintenanceDate; }
    public void setMaintenanceDate(Date maintenanceDate) { this.maintenanceDate = maintenanceDate; }
    public String getMaintenanceType() { return maintenanceType; }
    public void setMaintenanceType(String maintenanceType) { this.maintenanceType = maintenanceType; }
    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("Maintenance{id=%d, trainId=%d, date=%s, cost=%.2f}",
                maintenanceId, trainId, maintenanceDate, cost);
    }
}