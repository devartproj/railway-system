package com.solvd.mybatisimpl.dao;

import com.solvd.model.Train;

import java.util.List;

public interface ITrainDao {
    List<Train> getAllTrains();

    Train getTrainById(int trainId);

    boolean addTrain(Train train);

    boolean updateTrain(Train train);

    boolean deleteTrain(int trainId);
}
