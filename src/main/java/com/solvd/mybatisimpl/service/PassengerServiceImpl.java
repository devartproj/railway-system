package com.solvd.mybatisimpl.service;

import com.solvd.model.Passenger;
import com.solvd.mybatisimpl.dao.IPassengerDao;
import com.solvd.mybatisimpl.dao.impl.PassengerDaoImpl;
import com.solvd.service.PassengerService;

import java.util.List;

public class PassengerServiceImpl extends PassengerService {
    private final IPassengerDao passengerDao;

    public PassengerServiceImpl() {
        super(); // Call parent constructor
        this.passengerDao = new PassengerDaoImpl();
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
}
