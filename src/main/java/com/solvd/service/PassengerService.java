package com.solvd.service;

import com.solvd.dao.PassengerDao;
import com.solvd.model.Passenger;

import java.util.List;

public class PassengerService implements IPassengerService {
    private final PassengerDao passengerDao;

    public PassengerService() {
        this.passengerDao = new PassengerDao();
    }

    @Override
    public List<Passenger> getAllPassengers() {
        return passengerDao.getAllPassengers();
    }

    @Override
    public Passenger getPassengerById(int passengerId) {
        return passengerDao.getPassengerById(passengerId);
    }

    @Override
    public boolean addPassenger(Passenger passenger) {
        return passengerDao.addPassenger(passenger);
    }

    @Override
    public boolean updatePassenger(Passenger passenger) {
        return passengerDao.updatePassenger(passenger);
    }

    @Override
    public boolean deletePassenger(int passengerId) {
        return passengerDao.deletePassenger(passengerId);
    }

    @Override
    public void printAllPassengers() {
        List<Passenger> passengers = getAllPassengers();
        System.out.println("=== All Passengers ====");
        if (passengers.isEmpty()) {
            System.out.println("No passengers found.");
        } else {
            for (Passenger passenger : passengers) {
                System.out.println(passenger);
            }
        }
        System.out.println("=========================");
    }
}
