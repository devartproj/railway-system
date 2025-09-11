package com.solvd.mybatisimpl.service;

import com.solvd.model.Route;
import com.solvd.mybatisimpl.dao.IRouteDao;
import com.solvd.mybatisimpl.dao.impl.RouteDaoImpl;
import com.solvd.service.RouteService;

import java.util.List;

public class RouteServiceImpl extends RouteService {
    private final IRouteDao routeDao;

    public RouteServiceImpl() {
        super(); // Call parent constructor
        this.routeDao = new RouteDaoImpl();
    }

    @Override
    public List<Route> getAllRoutes() {
        return routeDao.getAllRoutes();
    }

    @Override
    public Route getRouteById(int routeId) {
        return routeDao.getRouteById(routeId);
    }

    @Override
    public List<Route> getLongDistanceRoutes(int minDistance) {
        return routeDao.getLongDistanceRoutes(minDistance);
    }

    @Override
    public void printAllRoutes() {
        List<Route> routes = getAllRoutes();
        System.out.println("=== All Routes (MyBatis) ====");
        for (Route route : routes) {
            System.out.println(route);
        }
        System.out.println("============================");
    }
}
