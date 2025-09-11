package com.solvd.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

// Only include non-null values
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CargoShipment {
    private int shipmentId;
    private String trackingNumber;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate shipmentDate;

    private double weight;
    private CargoType cargoType;
    private Station originStation;
    private Station destinationStation;
    private List<CargoItem> items;

    public CargoShipment() {}

    public CargoShipment(int shipmentId, String trackingNumber, LocalDate shipmentDate, 
                        double weight, CargoType cargoType, Station originStation, 
                        Station destinationStation, List<CargoItem> items) {
        this.shipmentId = shipmentId;
        this.trackingNumber = trackingNumber;
        this.shipmentDate = shipmentDate;
        this.weight = weight;
        this.cargoType = cargoType;
        this.originStation = originStation;
        this.destinationStation = destinationStation;
        this.items = items;
    }

    public int getShipmentId() { return shipmentId; }

    public void setShipmentId(int shipmentId) { this.shipmentId = shipmentId; }

    public String getTrackingNumber() { return trackingNumber; }

    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public LocalDate getShipmentDate() { return shipmentDate; }

    public void setShipmentDate(LocalDate shipmentDate) { this.shipmentDate = shipmentDate; }

    public double getWeight() { return weight; }

    public void setWeight(double weight) { this.weight = weight; }

    public CargoType getCargoType() { return cargoType; }

    public void setCargoType(CargoType cargoType) { this.cargoType = cargoType; }

    public Station getOriginStation() { return originStation; }

    public void setOriginStation(Station originStation) { this.originStation = originStation; }

    public Station getDestinationStation() { return destinationStation; }

    public void setDestinationStation(Station destinationStation) { this.destinationStation = destinationStation; }

    public List<CargoItem> getItems() { return items; }

    public void setItems(List<CargoItem> items) { this.items = items; }

    @Override
    public String toString() {
        return String.format("CargoShipment{id=%d, tracking='%s', date=%s, weight=%.2f, type=%s}",
                shipmentId, trackingNumber, shipmentDate, weight, cargoType != null ? cargoType.getName() : "N/A");
    }
}
