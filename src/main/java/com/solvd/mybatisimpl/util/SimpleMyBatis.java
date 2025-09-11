package com.solvd.mybatisimpl.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;

/**
 * A simplified MyBatis configuration class for testing and debugging.
 * This class uses a minimal configuration to establish if basic connectivity works.
 */
public class SimpleMyBatis {
    private static SqlSessionFactory sqlSessionFactory;

    static {
        try {
            // Load a simplified configuration file for testing
            System.out.println("Initializing Simple MyBatis Configuration...");
            Reader reader = Resources.getResourceAsReader("simple-mybatis-config.xml");
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
            System.out.println("Simple MyBatis SqlSessionFactory initialized successfully");
        } catch (IOException e) {
            System.err.println("ERROR: Failed to load simple-mybatis-config.xml: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("ERROR: Failed to initialize Simple MyBatis: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }

    public static SqlSession openSession() {
        if (sqlSessionFactory == null) {
            throw new RuntimeException("SqlSessionFactory is not initialized. Check logs for errors.");
        }
        return sqlSessionFactory.openSession(true); // Auto-commit
    }

    /**
     * Test method to verify database connectivity
     */
    public static void testConnection() {
        try (SqlSession session = openSession()) {
            if (session != null) {
                System.out.println("Database connection successful!");
            }
        } catch (Exception e) {
            System.err.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
