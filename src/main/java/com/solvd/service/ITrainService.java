package com.solvd.service;

import com.solvd.model.Train;

import java.util.List;

public interface ITrainService {
    List<Train> getAllTrains();

    Train getTrainById(int trainId);

    boolean addTrain(String trainNumber, String trainName, int capacity, String trainType, String manufacturer);

    boolean updateTrain(int trainId, String trainNumber, String trainName, int capacity, String trainType, String manufacturer);

    boolean deleteTrain(int trainId);

    void printAllTrains();
}
