package com.solvd.mybatisimpl.dao;

import com.solvd.model.Station;

import java.util.List;

public interface IStationDao {
    List<Station> getAllStations();

    Station getStationById(int stationId);

    boolean addStation(Station station);

    boolean updateStation(Station station);

    boolean deleteStation(int stationId);
}
