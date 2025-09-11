package com.solvd.mybatisimpl.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;

public class MyBatisSessionFactory {
    private static SqlSessionFactory sqlSessionFactory;

    static {
        try {
            System.out.println("Initializing MyBatis SqlSessionFactory...");
            Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
            System.out.println("MyBatis SqlSessionFactory initialized successfully");
        } catch (IOException e) {
            System.err.println("ERROR: Failed to load mybatis-config.xml: " + e.getMessage());
            throw new RuntimeException("Error initializing MyBatis SqlSessionFactory: " + e.getMessage(), e);
        } catch (Exception e) {
            System.err.println("ERROR: Failed to initialize MyBatis: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error initializing MyBatis SqlSessionFactory: " + e.getMessage(), e);
        }
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }

    public static SqlSession openSession() {
        return sqlSessionFactory.openSession(true); // Auto-commit
    }
}
