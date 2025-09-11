package com.solvd.mybatisimpl.dao.impl;

import com.solvd.model.Route;
import com.solvd.mybatisimpl.dao.IRouteDao;
import com.solvd.mybatisimpl.util.MyBatisSessionFactory;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class RouteDaoImpl implements IRouteDao {

    @Override
    public List<Route> getAllRoutes() {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectList("com.solvd.mybatisimpl.dao.IRouteDao.getAllRoutes");
        }
    }

    @Override
    public Route getRouteById(int routeId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectOne("com.solvd.mybatisimpl.dao.IRouteDao.getRouteById", routeId);
        }
    }

    @Override
    public List<Route> getLongDistanceRoutes(int minDistance) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            return session.selectList("com.solvd.mybatisimpl.dao.IRouteDao.getLongDistanceRoutes", minDistance);
        }
    }

    @Override
    public boolean addRoute(Route route) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.insert("com.solvd.mybatisimpl.dao.IRouteDao.addRoute", route);
            return result > 0;
        }
    }

    @Override
    public boolean updateRoute(Route route) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.update("com.solvd.mybatisimpl.dao.IRouteDao.updateRoute", route);
            return result > 0;
        }
    }

    @Override
    public boolean deleteRoute(int routeId) {
        try (SqlSession session = MyBatisSessionFactory.openSession()) {
            int result = session.delete("com.solvd.mybatisimpl.dao.IRouteDao.deleteRoute", routeId);
            return result > 0;
        }
    }
}
