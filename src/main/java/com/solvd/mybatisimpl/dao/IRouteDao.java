package com.solvd.mybatisimpl.dao;

import com.solvd.model.Route;

import java.util.List;

public interface IRouteDao {
    List<Route> getAllRoutes();

    Route getRouteById(int routeId);

    List<Route> getLongDistanceRoutes(int minDistance);

    boolean addRoute(Route route);

    boolean updateRoute(Route route);

    boolean deleteRoute(int routeId);
}
