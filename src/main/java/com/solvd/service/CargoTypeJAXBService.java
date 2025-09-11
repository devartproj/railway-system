package com.solvd.service;

import com.solvd.model.CargoType;
import com.solvd.util.xml.CargoTypeJAXBParser;

import java.util.List;

public class CargoTypeJAXBService {
    private final CargoTypeJAXBParser jaxbParser;

    public CargoTypeJAXBService() {
        this.jaxbParser = new CargoTypeJAXBParser();
    }

    public List<CargoType> getAllCargoTypes(String xmlFilePath) {
        return jaxbParser.parse(xmlFilePath);
    }

    public List<CargoType> getHazardousCargoTypes(String xmlFilePath) {
        List<CargoType> allCargoTypes = jaxbParser.parse(xmlFilePath);
        return allCargoTypes.stream()
                .filter(CargoType::isHazardous)
                .toList();
    }

    public void saveCargoTypes(List<CargoType> cargoTypes, String xmlFilePath) {
        jaxbParser.export(cargoTypes, xmlFilePath);
    }

    public void printCargoTypeReport(String xmlFilePath) {
        List<CargoType> cargoTypes = jaxbParser.parse(xmlFilePath);

        System.out.println("=== Cargo Types Report (JAXB) ====");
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
}
