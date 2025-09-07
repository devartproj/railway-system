package com.solvd.model;

public class Station {
    private int stationId;
    private String stationName;
    private String city;
    private int capacity;
    private String openingDate;

    // Constructors, getters, setters
    public Station() {}

    public Station(int stationId, String stationName, String city, int capacity, String openingDate) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.city = city;
        this.capacity = capacity;
        this.openingDate = openingDate;
    }

    // Getters and setters...
    public int getStationId() { return stationId; }
    public void setStationId(int stationId) { this.stationId = stationId; }
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getOpeningDate() { return openingDate; }
    public void setOpeningDate(String openingDate) { this.openingDate = openingDate; }

    @Override
    public String toString() {
        return String.format("Station{id=%d, name='%s', city='%s', capacity=%d}",
                stationId, stationName, city, capacity);
    }
}