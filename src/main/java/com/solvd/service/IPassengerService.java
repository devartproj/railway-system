package com.solvd.service;

import com.solvd.model.Passenger;

import java.util.List;

public interface IPassengerService {
    List<Passenger> getAllPassengers();

    Passenger getPassengerById(int passengerId);

    boolean addPassenger(Passenger passenger);

    boolean updatePassenger(Passenger passenger);

    boolean deletePassenger(int passengerId);

    void printAllPassengers();
}
