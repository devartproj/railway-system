package com.solvd.model;

public class Cargo {
    private int shipmentId;
    private int scheduleId;
    private int cargoTypeId;
    private double weightKg;
    private String senderName;
    private String receiverName;
    private double shipmentValue;

    // Constructors, getters, setters
    public Cargo() {}

    public Cargo(int shipmentId, int scheduleId, int cargoTypeId, double weightKg,
                 String senderName, String receiverName, double shipmentValue) {
        this.shipmentId = shipmentId;
        this.scheduleId = scheduleId;
        this.cargoTypeId = cargoTypeId;
        this.weightKg = weightKg;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.shipmentValue = shipmentValue;
    }

    // Getters and setters...
    public int getShipmentId() { return shipmentId; }
    public void setShipmentId(int shipmentId) { this.shipmentId = shipmentId; }
    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }
    public int getCargoTypeId() { return cargoTypeId; }
    public void setCargoTypeId(int cargoTypeId) { this.cargoTypeId = cargoTypeId; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    public double getShipmentValue() { return shipmentValue; }
    public void setShipmentValue(double shipmentValue) { this.shipmentValue = shipmentValue; }

    @Override
    public String toString() {
        return String.format("Cargo{id=%d, weight=%.2f kg, value=%.2f}",
                shipmentId, weightKg, shipmentValue);
    }
}
