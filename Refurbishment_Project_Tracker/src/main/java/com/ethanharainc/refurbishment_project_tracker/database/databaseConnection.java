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
    //connection information
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/refurb_tracker";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "password123";
    
    public static Connection getConnection(){
        Connection connection = null;
        //attempt to connect to the database using the provided creds
        try {
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("\nSUCCESS: Connected to the internal PostgresSQL database\n");
        } catch(SQLException error){
            System.out.println("\nERROR: Failed to connect to database\n");
            System.out.println(error.getMessage());
        }
        
        return connection;
    }
}
