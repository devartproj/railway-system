package com.solvd.service;

import com.solvd.model.Station;

import java.util.List;

public interface IStationService {
    List<Station> getAllStations();

    Station getStationById(int stationId);

    boolean addStation(String stationName, String city, int capacity, String openingDate);

    boolean updateStation(int stationId, String stationName, String city, int capacity, String openingDate);

    boolean deleteStation(int stationId);

    void printAllStations();
}
