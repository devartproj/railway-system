package com.solvd.mybatisimpl.dao.impl;

import com.solvd.model.Station;
import com.solvd.mybatisimpl.dao.IStationDao;
import com.solvd.mybatisimpl.util.MyBatisSessionFactory;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class StationDaoImpl implements IStationDao {

    @Override
    public List<Station> getAllStations() {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectList("com.solvd.mybatisimpl.dao.IStationDao.getAllStations");
        }
    }

    @Override
    public Station getStationById(int stationId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectOne("com.solvd.mybatisimpl.dao.IStationDao.getStationById", stationId);
        }
    }

    @Override
    public boolean addStation(Station station) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.insert("com.solvd.mybatisimpl.dao.IStationDao.addStation", station);
            return result > 0;
        }
    }

    @Override
    public boolean updateStation(Station station) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.update("com.solvd.mybatisimpl.dao.IStationDao.updateStation", station);
            return result > 0;
        }
    }

    @Override
    public boolean deleteStation(int stationId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.delete("com.solvd.mybatisimpl.dao.IStationDao.deleteStation", stationId);
            return result > 0;
        }
    }
}
