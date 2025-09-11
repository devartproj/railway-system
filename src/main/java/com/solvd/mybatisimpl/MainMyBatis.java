package com.solvd.mybatisimpl;

import com.solvd.mybatisimpl.service.RouteServiceImpl;
import com.solvd.mybatisimpl.service.StationServiceImpl;
import com.solvd.mybatisimpl.service.TrainServiceImpl;
import com.solvd.service.*;

public class MainMyBatis {
    public static void main(String[] args) {
        System.out.println("Railway System Management Application with MyBatis");
        System.out.println("==============================================");

        try {
            System.out.println("Initializing MyBatis services...");

            // Initialize services with MyBatis implementations
            try {
                StationService stationService = new StationServiceImpl();
                System.out.println("Station service initialized successfully");

                TrainService trainService = new TrainServiceImpl();
                System.out.println("Train service initialized successfully");

                RouteService routeService = new RouteServiceImpl();
                System.out.println("Route service initialized successfully");

                // We're keeping the original implementations for these services since they're not yet migrated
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
                System.err.println("Error initializing services: " + e.getMessage());
                e.printStackTrace();
                return; // Exit the method if services can't be initialized
            }
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\nApplication completed successfully!");
    }
}
