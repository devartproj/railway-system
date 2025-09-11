package com.solvd.model.jaxb;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
public class CargoTypeJAXB {
    @XmlElement(required = true)
    private int id;

    @XmlElement(required = true)
    private String name;

    @XmlElement(required = true)
    private String description;

    @XmlElement(required = true)
    private boolean hazardous;

    // Default constructor required for JAXB
    public CargoTypeJAXB() {
    }

    public CargoTypeJAXB(int id, String name, String description, boolean hazardous) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.hazardous = hazardous;
    }

    // Getters and setters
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
