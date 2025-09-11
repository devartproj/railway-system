package com.solvd.service;

import com.solvd.model.Route;

import java.util.List;

public interface IRouteService {
    List<Route> getAllRoutes();

    Route getRouteById(int routeId);

    List<Route> getLongDistanceRoutes(int minDistance);

    void printAllRoutes();
}
