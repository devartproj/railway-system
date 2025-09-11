package com.solvd.service;

import com.solvd.model.CargoType;
import com.solvd.model.MaintenanceRecord;
import com.solvd.util.xml.CargoTypeDOMParser;
import com.solvd.util.xml.CargoTypeJAXBParser;

import java.util.List;

public class XMLDataService {
    private final CargoTypeDOMParser cargoTypeDOMParser;
    private final CargoTypeJAXBParser cargoTypeJAXBParser;

    public XMLDataService() {
        this.cargoTypeDOMParser = new CargoTypeDOMParser();
        this.cargoTypeJAXBParser = new CargoTypeJAXBParser();
    }

    // Cargo Type operations
    public List<CargoType> loadCargoTypesDOM(String filePath) {
        return cargoTypeDOMParser.parse(filePath);
    }

    public void saveCargoTypesDOM(List<CargoType> cargoTypes, String filePath) {
        cargoTypeDOMParser.export(cargoTypes, filePath);
    }

    // JAXB operations
    public List<CargoType> loadCargoTypesJAXB(String filePath) {
        return cargoTypeJAXBParser.parse(filePath);
    }

    public void saveCargoTypesJAXB(List<CargoType> cargoTypes, String filePath) {
        cargoTypeJAXBParser.export(cargoTypes, filePath);
    }

    // Business logic methods
    public List<CargoType> getHazardousCargoTypes(String filePath) {
        List<CargoType> allCargoTypes = loadCargoTypesDOM(filePath);
        return allCargoTypes.stream()
                .filter(CargoType::isHazardous)
                .toList();
    }

    public void printCargoTypeReport(String filePath) {
        List<CargoType> cargoTypes = loadCargoTypesDOM(filePath);

        System.out.println("=== Cargo Types Report ===");
        System.out.println("Total types: " + cargoTypes.size());

        long hazardousCount = cargoTypes.stream()
                .filter(CargoType::isHazardous)
                .count();

        System.out.println("Hazardous types: " + hazardousCount);
        System.out.println("Non-hazardous types: " + (cargoTypes.size() - hazardousCount));

        System.out.println("\nHazardous cargo types:");
        cargoTypes.stream()
                .filter(CargoType::isHazardous)
                .forEach(System.out::println);
    }

    public void printMaintenanceReport(String filePath) {

    }
}
