package com.solvd;

// Import service interfaces
import com.solvd.service.*;
// Import MyBatis implementations
import com.solvd.mybatisimpl.service.StationServiceImpl;
import com.solvd.mybatisimpl.service.TrainServiceImpl;
import com.solvd.mybatisimpl.service.RouteServiceImpl;

import java.sql.Date;

public class MainMyBatis {
    public static void main(String[] args) {
        System.out.println("Railway System Management Application with MyBatis");
        System.out.println("======================================================");

        try {
            // Initialize services with MyBatis implementations
            IStationService stationService = new StationServiceImpl();
            ITrainService trainService = new TrainServiceImpl();
            IRouteService routeService = new RouteServiceImpl();
            BookingService bookingService = new BookingService();
            ReportService reportService = new ReportService();
            XMLDataService xmlDataService = new XMLDataService();
            CargoTypeJAXBService cargoTypeJAXBService = new CargoTypeJAXBService();

            // Demonstrate station operations
            System.out.println("\n1. Station Operations:");
            stationService.printAllStations();

            // Demonstrate XML operations
            System.out.println("\n2. XML Data Operations:");

            // Load and display cargo types using DOM parser
            System.out.println("\n2.1. Cargo Types (DOM Parser):");
            xmlDataService.loadCargoTypesDOM("src/main/resources/cargo_types.xml")
                    .forEach(System.out::println);

            // Load and display cargo types using JAXB
            System.out.println("\n2.2. Cargo Types (JAXB Parser with Schema Validation):");
            xmlDataService.loadCargoTypesJAXB("src/main/resources/cargo_types.xml")
                    .forEach(System.out::println);

            // Generate reports from XML data
            System.out.println("\n2.3. Cargo Type Report (DOM):");
            xmlDataService.printCargoTypeReport("src/main/resources/cargo_types.xml");

            System.out.println("\n2.4. Cargo Type Report (JAXB with Schema Validation):");
            cargoTypeJAXBService.printCargoTypeReport("src/main/resources/cargo_types.xml");

            // Demonstrate business logic with XML data
            System.out.println("\n2.5. Hazardous Cargo Types (DOM):");
            xmlDataService.getHazardousCargoTypes("src/main/resources/cargo_types.xml")
                    .forEach(System.out::println);

            System.out.println("\n2.6. Hazardous Cargo Types (JAXB with Schema Validation):");
            cargoTypeJAXBService.getHazardousCargoTypes("src/main/resources/cargo_types.xml")
                    .forEach(System.out::println);

            System.out.println("\n3. Original System Operations:");
            trainService.printAllTrains();
            routeService.printAllRoutes();
            bookingService.printAllBookings();
            reportService.generateSystemReport();

            // Demonstrate JSON-based services
            System.out.println("\n4. JSON Data Operations:");

            // Employee JSON Service demonstration
            System.out.println("\n4.1. Employee Data from JSON:");
            EmployeeJSONService employeeService = new EmployeeJSONService();
            employeeService.printAllEmployees();

            System.out.println("\n4.2. Employee Filtering - Train Operators:");
            employeeService.getEmployeesByPosition("Train Operator")
                    .forEach(System.out::println);

            // Cargo Shipment JSON Service demonstration
            System.out.println("\n4.3. Cargo Shipments from JSON:");
            CargoShipmentJSONService shipmentService = new CargoShipmentJSONService();
            shipmentService.printAllShipments();

            System.out.println("\n4.4. Hazardous Cargo Shipments:");
            shipmentService.getHazardousShipments()
                    .forEach(System.out::println);

            System.out.println("\n4.5. Total Cargo Weight: " + 
                    shipmentService.getTotalShipmentWeight() + " kg");

            // Show detailed information for a specific shipment
            System.out.println("\n4.6. Detailed Cargo Shipment Information:");
            shipmentService.printShipmentDetails(1);

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\nApplication completed successfully!");
    }
}
