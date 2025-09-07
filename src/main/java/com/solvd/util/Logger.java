package com.solvd.util;

public class Logger {
    public static void info(String message) {
        System.out.println("[INFO] " + message);
    }

    public static void error(String message, Exception e) {
        System.err.println("[ERROR] " + message);
        if (e != null) {
            e.printStackTrace();
        }
    }

    public static void debug(String message) {
        System.out.println("[DEBUG] " + message);
    }
}