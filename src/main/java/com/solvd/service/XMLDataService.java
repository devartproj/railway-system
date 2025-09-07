package com.solvd.service;

import com.solvd.model.CargoType;
import com.solvd.model.MaintenanceRecord;
import com.solvd.util.xml.CargoTypeDOMParser;

import java.util.List;

public class XMLDataService {
    private final CargoTypeDOMParser cargoTypeDOMParser;

    public XMLDataService() {
        this.cargoTypeDOMParser = new CargoTypeDOMParser();
    }

    // Cargo Type operations
    public List<CargoType> loadCargoTypesDOM(String filePath) {
        return cargoTypeDOMParser.parse(filePath);
    }


    public void saveCargoTypesDOM(List<CargoType> cargoTypes, String filePath) {
        cargoTypeDOMParser.export(cargoTypes, filePath);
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
