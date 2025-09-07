package com.solvd.service;

import com.solvd.dao.*;

import java.util.List;
import java.util.stream.Collectors;

public class ReportService {
    private final StationDao stationDao;
    private final TrainDao trainDao;
    private final RouteDao routeDao;
    private final ScheduleDao scheduleDao;
    private final TicketDao ticketDao;
    private final PassengerDao passengerDao;
    private final CargoDao cargoDao;
    private final EmployeeDao employeeDao;

    public ReportService() {
        this.stationDao = new StationDao();
        this.trainDao = new TrainDao();
        this.routeDao = new RouteDao();
        this.scheduleDao = new ScheduleDao();
        this.ticketDao = new TicketDao();
        this.passengerDao = new PassengerDao();
        this.cargoDao = new CargoDao();
        this.employeeDao = new EmployeeDao();
    }

    public void generateSystemReport() {
        try {
            System.out.println("=== Railway System Report ===");
            System.out.println("Stations: " + stationDao.getAllStations().size());
            System.out.println("Trains: " + trainDao.getAllTrains().size());
            System.out.println("Routes: " + routeDao.getAllRoutes().size());
            System.out.println("Schedules: " + scheduleDao.getAllSchedules().size());
            System.out.println("Passengers: " + passengerDao.getAllPassengers().size());
            System.out.println("Tickets: " + ticketDao.getAllTickets().size());

            // Add try-catch for potentially problematic operations
            try {
                System.out.println("Cargo Shipments: " + cargoDao.getAllCargoShipments().size());
            } catch (Exception e) {
                System.out.println("Cargo Shipments: Error - " + e.getMessage());
            }

            try {
                System.out.println("Employees: " + employeeDao.getAllEmployees().size());
            } catch (Exception e) {
                System.out.println("Employees: Error - " + e.getMessage());
            }

            System.out.println("=============================");
        } catch (Exception e) {
            System.err.println("Error generating system report: " + e.getMessage());
        }
    }

    public void generateRevenueReport() {
        double totalTicketRevenue = ticketDao.getAllTickets().stream()
                .mapToDouble(ticket -> ticket.getPrice())
                .sum();

        double totalCargoRevenue = cargoDao.getAllCargoShipments().stream()
                .mapToDouble(cargo -> cargo.getShipmentValue())
                .sum();

        System.out.println("=== Revenue Report ===");
        System.out.println("Ticket Sales: $" + String.format("%.2f", totalTicketRevenue));
        System.out.println("Cargo Shipments: $" + String.format("%.2f", totalCargoRevenue));
        System.out.println("Total Revenue: $" + String.format("%.2f", totalTicketRevenue + totalCargoRevenue));
        System.out.println("======================");
    }

    public void generateMaintenanceReport() {
        // This would typically connect to a maintenance database
        System.out.println("=== Maintenance Report ===");
        System.out.println("Maintenance data would be shown here");
        System.out.println("===========================");
    }

    public void printDelayedSchedules() {
        List<com.solvd.model.Schedule> delayedSchedules = scheduleDao.getAllSchedules().stream()
                .filter(schedule -> "Delayed".equals(schedule.getStatus()))
                .collect(Collectors.toList());

        System.out.println("=== Delayed Schedules ===");
        for (com.solvd.model.Schedule schedule : delayedSchedules) {
            System.out.println("Schedule ID: " + schedule.getScheduleId() +
                    ", Train ID: " + schedule.getTrainId() +
                    ", Status: " + schedule.getStatus());
        }
        System.out.println("=========================");
    }
}