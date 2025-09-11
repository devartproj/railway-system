package com.solvd.mybatisimpl.service;

import com.solvd.model.Train;
import com.solvd.mybatisimpl.dao.ITrainDao;
import com.solvd.mybatisimpl.dao.impl.TrainDaoImpl;
import com.solvd.service.TrainService;

import java.util.List;

public class TrainServiceImpl extends TrainService {
    private final ITrainDao trainDao;

    public TrainServiceImpl() {
        super(); // Call parent constructor
        this.trainDao = new TrainDaoImpl();
    }

    @Override
    public List<Train> getAllTrains() {
        return trainDao.getAllTrains();
    }

    @Override
    public Train getTrainById(int trainId) {
        return trainDao.getTrainById(trainId);
    }

    @Override
    public boolean addTrain(String trainNumber, String trainName, int capacity, String trainType, String manufacturer) {
        Train train = new Train();
        train.setTrainNumber(trainNumber);
        train.setTrainName(trainName);
        train.setCapacity(capacity);
        train.setTrainType(trainType);
        train.setManufacturer(manufacturer);
        return trainDao.addTrain(train);
    }

    @Override
    public boolean updateTrain(int trainId, String trainNumber, String trainName, int capacity, String trainType, String manufacturer) {
        Train train = new Train();
        train.setTrainId(trainId);
        train.setTrainNumber(trainNumber);
        train.setTrainName(trainName);
        train.setCapacity(capacity);
        train.setTrainType(trainType);
        train.setManufacturer(manufacturer);
        return trainDao.updateTrain(train);
    }

    @Override
    public boolean deleteTrain(int trainId) {
        return trainDao.deleteTrain(trainId);
    }

    @Override
    public void printAllTrains() {
        List<Train> trains = getAllTrains();
        System.out.println("=== All Trains (MyBatis) ====");
        for (Train train : trains) {
            System.out.println(train);
        }
        System.out.println("============================");
    }
}
