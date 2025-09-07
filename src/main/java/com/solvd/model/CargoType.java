package com.solvd.model;

public class CargoType {
    private int id;
    private String name;
    private String description;
    private boolean hazardous;

    public CargoType() {
    }

    public CargoType(int id, String name, String description, boolean hazardous) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.hazardous = hazardous;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isHazardous() {
        return hazardous;
    }

    public void setHazardous(boolean hazardous) {
        this.hazardous = hazardous;
    }

    @Override
    public String toString() {
        return String.format("CargoType{id=%d, name='%s', hazardous=%s}",
                id, name, hazardous);
    }
}
