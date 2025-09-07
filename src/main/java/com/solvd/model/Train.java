package com.solvd.model;

public class Train {
    private int trainId;
    private String trainNumber;
    private String trainName;
    private int capacity;
    private String trainType;
    private String manufacturer;

    // Constructors, getters, setters
    public Train() {}

    public Train(int trainId, String trainNumber, String trainName, int capacity,
                 String trainType, String manufacturer) {
        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.capacity = capacity;
        this.trainType = trainType;
        this.manufacturer = manufacturer;
    }

    // Getters and setters...
    public int getTrainId() { return trainId; }
    public void setTrainId(int trainId) { this.trainId = trainId; }
    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }
    public String getTrainName() { return trainName; }
    public void setTrainName(String trainName) { this.trainName = trainName; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getTrainType() { return trainType; }
    public void setTrainType(String trainType) { this.trainType = trainType; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    @Override
    public String toString() {
        return String.format("Train{id=%d, number='%s', name='%s', type='%s'}",
                trainId, trainNumber, trainName, trainType);
    }
}
