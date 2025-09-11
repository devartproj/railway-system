package com.solvd.service;

import com.solvd.dao.StationDao;
import com.solvd.model.Station;

import java.util.List;

public class StationService implements IStationService {
    private final StationDao stationDao;

    public StationService() {
        this.stationDao = new StationDao();
    }

    public List<Station> getAllStations() {
        return stationDao.getAllStations();
    }

    public Station getStationById(int stationId) {
        return stationDao.getStationById(stationId);
    }

    public boolean addStation(String stationName, String city, int capacity, String openingDate) {
        Station station = new Station();
        station.setStationName(stationName);
        station.setCity(city);
        station.setCapacity(capacity);
        station.setOpeningDate(openingDate);
        return stationDao.addStation(station);
    }

    public boolean updateStation(int stationId, String stationName, String city, int capacity, String openingDate) {
        Station station = new Station();
        station.setStationId(stationId);
        station.setStationName(stationName);
        station.setCity(city);
        station.setCapacity(capacity);
        station.setOpeningDate(openingDate);
        return stationDao.updateStation(station);
    }

    public boolean deleteStation(int stationId) {
        return stationDao.deleteStation(stationId);
    }

    public void printAllStations() {
        List<Station> stations = getAllStations();
        System.out.println("=== All Stations ===");
        for (Station station : stations) {
            System.out.println(station);
        }
        System.out.println("====================");
    }
}