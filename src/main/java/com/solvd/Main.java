package com.solvd;

import com.solvd.service.*;

import java.sql.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("Railway System Management Application with XML Support");
        System.out.println("======================================================");

        try {
            // Initialize services
            StationService stationService = new StationService();
            TrainService trainService = new TrainService();
            RouteService routeService = new RouteService();
            BookingService bookingService = new BookingService();
            ReportService reportService = new ReportService();
            XMLDataService xmlDataService = new XMLDataService();

            // Demonstrate station operations
            System.out.println("\n1. Station Operations:");
            stationService.printAllStations();

            // Demonstrate XML operations
            System.out.println("\n2. XML Data Operations:");

            // Load and display cargo types using parsers
            System.out.println("\n2.1. Cargo Types (DOM Parser):");
            xmlDataService.loadCargoTypesDOM("src/main/resources/cargo_types.xml")
                    .forEach(System.out::println);

            // Generate reports from XML data
            System.out.println("\n2.2. Cargo Type Report:");
            xmlDataService.printCargoTypeReport("src/main/resources/cargo_types.xml");

//            System.out.println("\n2.3. Maintenance Report:");
//            xmlDataService.printMaintenanceReport("src/main/resources/maintenance_records.xml");

            // Demonstrate business logic with XML data
            System.out.println("\n2.4. Hazardous Cargo Types:");
            xmlDataService.getHazardousCargoTypes("src/main/resources/cargo_types.xml")
                    .forEach(System.out::println);

            System.out.println("\n3. Original System Operations:");
            trainService.printAllTrains();
            routeService.printAllRoutes();
            bookingService.printAllBookings();
            reportService.generateSystemReport();

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\nApplication completed successfully!");
    }
}


//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Railway System Management Application");
//        System.out.println("=====================================");
//
//        try {
//            // Initialize services
//            StationService stationService = new StationService();
//            TrainService trainService = new TrainService();
//            RouteService routeService = new RouteService();
//            BookingService bookingService = new BookingService();
//            ReportService reportService = new ReportService();
//
//            // Demonstrate station operations
//            System.out.println("\n1. Station Operations:");
//            stationService.printAllStations();
//
//            // Demonstrate train operations
//            System.out.println("\n2. Train Operations:");
//            trainService.printAllTrains();
//
//            // Demonstrate route operations
//            System.out.println("\n3. Route Operations:");
//            routeService.printAllRoutes();
//
//            // Demonstrate long distance routes
//            System.out.println("\n4. Long Distance Routes (over 1000 km):");
//            routeService.getLongDistanceRoutes(1000).forEach(System.out::println);
//
//            // Demonstrate booking operations
//            System.out.println("\n5. Booking Operations:");
//            bookingService.printAllBookings();
//
//            // Demonstrate report generation
//            System.out.println("\n6. System Report:");
//            //reportService.generateSystemReport();
//
//            // Demonstrate revenue report
//            System.out.println("\n7. Revenue Report:");
//            reportService.generateRevenueReport();
//
//            // Demonstrate delayed schedules
//            System.out.println("\n8. Delayed Schedules:");
//            reportService.printDelayedSchedules();
//
//            // Test adding new data
//            System.out.println("\n9. Testing CRUD operations:");
//            testCrudOperations(stationService, bookingService);
//
//        } catch (Exception e) {
//            System.err.println("Error occurred: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        System.out.println("\nApplication completed successfully!");
//    }

//    private static void testCrudOperations(StationService stationService, BookingService bookingService) {
//        try {
//            // Test adding a new station
//            boolean stationAdded = stationService.addStation("Test Station", "Test City", 1000, "2023-01-01");
//            System.out.println("Station added: " + stationAdded);
//
//            // Test adding a new passenger
//            boolean passengerAdded = bookingService.registerPassenger(
//                    "Test", "User", "test1.user@email.com", "555-TEST",
//                    Date.valueOf("1995-01-01")
//            );
//            System.out.println("Passenger added: " + passengerAdded);
//
//        } catch (Exception e) {
//            System.err.println("CRUD test failed: " + e.getMessage());
//        }
//    }
//}