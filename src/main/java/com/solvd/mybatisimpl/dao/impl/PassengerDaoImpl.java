package com.solvd.mybatisimpl.dao.impl;

import com.solvd.model.Passenger;
import com.solvd.mybatisimpl.dao.IPassengerDao;
import com.solvd.mybatisimpl.util.MyBatisSessionFactory;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class PassengerDaoImpl implements IPassengerDao {

    @Override
    public List<Passenger> getAllPassengers() {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectList("com.solvd.mybatisimpl.dao.IPassengerDao.getAllPassengers");
        }
    }

    @Override
    public Passenger getPassengerById(int passengerId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectOne("com.solvd.mybatisimpl.dao.IPassengerDao.getPassengerById", passengerId);
        }
    }

    @Override
    public boolean addPassenger(Passenger passenger) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.insert("com.solvd.mybatisimpl.dao.IPassengerDao.addPassenger", passenger);
            return result > 0;
        }
    }

    @Override
    public boolean updatePassenger(Passenger passenger) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.update("com.solvd.mybatisimpl.dao.IPassengerDao.updatePassenger", passenger);
            return result > 0;
        }
    }

    @Override
    public boolean deletePassenger(int passengerId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.delete("com.solvd.mybatisimpl.dao.IPassengerDao.deletePassenger", passengerId);
            return result > 0;
        }
    }
}
