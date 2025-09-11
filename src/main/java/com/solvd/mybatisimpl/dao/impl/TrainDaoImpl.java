package com.solvd.mybatisimpl.dao.impl;

import com.solvd.model.Train;
import com.solvd.mybatisimpl.dao.ITrainDao;
import com.solvd.mybatisimpl.util.MyBatisSessionFactory;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class TrainDaoImpl implements ITrainDao {

    @Override
    public List<Train> getAllTrains() {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectList("com.solvd.mybatisimpl.dao.ITrainDao.getAllTrains");
        }
    }

    @Override
    public Train getTrainById(int trainId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectOne("com.solvd.mybatisimpl.dao.ITrainDao.getTrainById", trainId);
        }
    }

    @Override
    public boolean addTrain(Train train) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.insert("com.solvd.mybatisimpl.dao.ITrainDao.addTrain", train);
            return result > 0;
        }
    }

    @Override
    public boolean updateTrain(Train train) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.update("com.solvd.mybatisimpl.dao.ITrainDao.updateTrain", train);
            return result > 0;
        }
    }

    @Override
    public boolean deleteTrain(int trainId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.delete("com.solvd.mybatisimpl.dao.ITrainDao.deleteTrain", trainId);
            return result > 0;
        }
    }
}
