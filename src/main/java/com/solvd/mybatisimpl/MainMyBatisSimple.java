package com.solvd.mybatisimpl;

import com.solvd.mybatisimpl.util.SimpleMyBatis;

public class MainMyBatisSimple {
    public static void main(String[] args) {
        System.out.println("Simple MyBatis Test Application");
        System.out.println("==============================");

        // Test database connection with simplified configuration
        try {
            System.out.println("Testing database connection...");
            SimpleMyBatis.testConnection();
            System.out.println("Test completed.");
        } catch (Exception e) {
            System.err.println("Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
