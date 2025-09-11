package com.solvd.mybatisimpl.service;

import com.solvd.model.Station;
import com.solvd.mybatisimpl.dao.IStationDao;
import com.solvd.mybatisimpl.dao.impl.StationDaoImpl;
import com.solvd.service.StationService;

import java.util.List;

public class StationServiceImpl extends StationService {
    private final IStationDao stationDao;

    public StationServiceImpl() {
        super(); // Call parent constructor
        this.stationDao = new StationDaoImpl();
    }

    @Override
    public List<Station> getAllStations() {
        // Override to use MyBatis implementation
        return stationDao.getAllStations();
    }

    @Override
    public Station getStationById(int stationId) {
        return stationDao.getStationById(stationId);
    }

    @Override
    public boolean addStation(String stationName, String city, int capacity, String openingDate) {
        Station station = new Station();
        station.setStationName(stationName);
        station.setCity(city);
        station.setCapacity(capacity);
        station.setOpeningDate(openingDate);
        return stationDao.addStation(station);
    }

    @Override
    public boolean updateStation(int stationId, String stationName, String city, int capacity, String openingDate) {
        Station station = new Station();
        station.setStationId(stationId);
        station.setStationName(stationName);
        station.setCity(city);
        station.setCapacity(capacity);
        station.setOpeningDate(openingDate);
        return stationDao.updateStation(station);
    }

    @Override
    public boolean deleteStation(int stationId) {
        return stationDao.deleteStation(stationId);
    }

    @Override
    public void printAllStations() {
        // Override to customize the display for MyBatis implementation
        List<Station> stations = getAllStations();
        System.out.println("=== All Stations (MyBatis) ====");
        if (stations.isEmpty()) {
            System.out.println("No stations found.");
        } else {
            for (Station station : stations) {
                System.out.println(station);
            }
        }
        System.out.println("=============================");
    }
}
