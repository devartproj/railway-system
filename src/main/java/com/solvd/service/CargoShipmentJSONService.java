package com.solvd.service;

import com.solvd.model.CargoShipment;
import com.solvd.model.Station;
import com.solvd.util.json.JsonUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CargoShipmentJSONService {
    private static final String SHIPMENTS_JSON = "src/main/resources/cargo_shipments.json";

    // Get all cargo shipments from JSON
    public List<CargoShipment> getAllShipments() {
        try {
            return JsonUtil.readList(SHIPMENTS_JSON, CargoShipment.class);
        } catch (IOException e) {
            System.err.println("Error reading cargo shipments from JSON: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Get shipment by ID
    public CargoShipment getShipmentById(int id) {
        List<CargoShipment> shipments = getAllShipments();
        return shipments.stream()
                .filter(shipment -> shipment.getShipmentId() == id)
                .findFirst()
                .orElse(null);
    }

    // Get shipments by tracking number
    public CargoShipment getShipmentByTrackingNumber(String trackingNumber) {
        List<CargoShipment> shipments = getAllShipments();
        return shipments.stream()
                .filter(shipment -> shipment.getTrackingNumber().equals(trackingNumber))
                .findFirst()
                .orElse(null);
    }

    // Get shipments by origin station
    public List<CargoShipment> getShipmentsByOriginStation(int stationId) {
        List<CargoShipment> shipments = getAllShipments();
        return shipments.stream()
                .filter(shipment -> shipment.getOriginStation().getStationId() == stationId)
                .collect(Collectors.toList());
    }

    // Get shipments containing hazardous cargo
    public List<CargoShipment> getHazardousShipments() {
        List<CargoShipment> shipments = getAllShipments();
        return shipments.stream()
                .filter(shipment -> shipment.getCargoType() != null && shipment.getCargoType().isHazardous())
                .collect(Collectors.toList());
    }

    // Get total weight of all shipments
    public double getTotalShipmentWeight() {
        List<CargoShipment> shipments = getAllShipments();
        return shipments.stream()
                .mapToDouble(CargoShipment::getWeight)
                .sum();
    }

    // Save shipment data back to JSON
    public boolean saveShipment(CargoShipment shipment) {
        List<CargoShipment> shipments = getAllShipments();

        // Check if shipment already exists (update) or is new (add)
        boolean exists = false;
        for (int i = 0; i < shipments.size(); i++) {
            if (shipments.get(i).getShipmentId() == shipment.getShipmentId()) {
                shipments.set(i, shipment);
                exists = true;
                break;
            }
        }

        if (!exists) {
            shipments.add(shipment);
        }

        // Save back to JSON file
        try {
            JsonUtil.writeValue(SHIPMENTS_JSON, shipments);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving shipments to JSON: " + e.getMessage());
            return false;
        }
    }

    // Print all shipments
    public void printAllShipments() {
        List<CargoShipment> shipments = getAllShipments();
        System.out.println("=== Cargo Shipments from JSON ====");
        if (shipments.isEmpty()) {
            System.out.println("No cargo shipments found.");
        } else {
            shipments.forEach(System.out::println);
        }
    }

    // Print shipment details including items
    public void printShipmentDetails(int shipmentId) {
        CargoShipment shipment = getShipmentById(shipmentId);
        if (shipment == null) {
            System.out.println("Shipment not found with ID: " + shipmentId);
            return;
        }

        System.out.println("\n=== Shipment Details ====");
        System.out.println("ID: " + shipment.getShipmentId());
        System.out.println("Tracking Number: " + shipment.getTrackingNumber());
        System.out.println("Date: " + shipment.getShipmentDate());
        System.out.println("Weight: " + shipment.getWeight());
        System.out.println("Cargo Type: " + shipment.getCargoType().getName());
        System.out.println("Origin: " + shipment.getOriginStation().getStationName() + 
                            " (" + shipment.getOriginStation().getCity() + ")");
        System.out.println("Destination: " + shipment.getDestinationStation().getStationName() + 
                            " (" + shipment.getDestinationStation().getCity() + ")");

        System.out.println("\nItems:");
        shipment.getItems().forEach(item -> {
            System.out.println("  - " + item.getDescription() + 
                               " (Weight: " + item.getWeight() + 
                               " kg, Value: $" + item.getValue() + ")");
        });
    }
}
