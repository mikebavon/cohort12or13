package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static DatabaseConnection instance;

    private Connection connection;

    private DatabaseConnection(String databaseName, String databaseUsername, String databasePassword){
        System.out.println("Database connection established!! : " + databaseName);

        try {
            connection = DriverManager.getConnection("url", databaseUsername, databasePassword);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static DatabaseConnection getInstance(String databaseName, String databaseUsername, String databasePassword){
        if (instance == null)
            instance = new DatabaseConnection(databaseName, databaseUsername, databasePassword);

        return instance;
    }

    public Connection getConnection(){
        return connection;
    }

}
