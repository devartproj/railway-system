package com.solvd.service;

import com.solvd.dao.TrainDao;
import com.solvd.model.Train;

import java.util.List;

public class TrainService implements ITrainService {
    private final TrainDao trainDao;

    public TrainService() {
        this.trainDao = new TrainDao();
    }

    public List<Train> getAllTrains() {
        return trainDao.getAllTrains();
    }

    public Train getTrainById(int trainId) {
        return trainDao.getTrainById(trainId);
    }

    public boolean addTrain(String trainNumber, String trainName, int capacity, String trainType, String manufacturer) {
        Train train = new Train();
        train.setTrainNumber(trainNumber);
        train.setTrainName(trainName);
        train.setCapacity(capacity);
        train.setTrainType(trainType);
        train.setManufacturer(manufacturer);
        return trainDao.addTrain(train);
    }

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

    public boolean deleteTrain(int trainId) {
        return trainDao.deleteTrain(trainId);
    }

    public void printAllTrains() {
        List<Train> trains = getAllTrains();
        System.out.println("=== All Trains ===");
        for (Train train : trains) {
            System.out.println(train);
        }
        System.out.println("==================");
    }
}