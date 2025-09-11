package com.solvd.mybatisimpl.dao;

import com.solvd.model.Passenger;
import java.util.List;

public interface IPassengerDao {
    List<Passenger> getAllPassengers();
    Passenger getPassengerById(int passengerId);
    boolean addPassenger(Passenger passenger);
    boolean updatePassenger(Passenger passenger);
    boolean deletePassenger(int passengerId);
}