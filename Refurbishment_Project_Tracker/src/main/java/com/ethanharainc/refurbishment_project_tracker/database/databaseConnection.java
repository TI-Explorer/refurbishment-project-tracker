/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author eman
 */
public class databaseConnection {
 
    public static Connection getConnection() throws SQLException{
        
        //connection variables
        String url;
        String user;
        String password;
        
        //get the variables from the .env file
        try {
            url = EnvConfig.require("DB_URL");
            user = EnvConfig.require("DB_USER");
            password = EnvConfig.require("DB_PASSWORD");
        } catch (IllegalStateException error) {
            throw new SQLException("Database settings are missing! \n Error: " + error.getMessage());
        }
        
        //connect to the database and display a success message before returning
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("\nSuccess: Connected to the PostgreSQL database\n");
            return conn;
        } catch (SQLException error) {
            System.err.println("There was an error connecting to the database! \nError: " + error.getMessage());
            throw error;
        }
    }
}
