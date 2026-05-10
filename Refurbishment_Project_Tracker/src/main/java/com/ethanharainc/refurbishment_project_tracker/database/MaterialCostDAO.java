/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ethanharainc.refurbishment_project_tracker.database;

import com.ethanharainc.refurbishment_project_tracker.models.MaterialCost;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;
/**
 *
 * @author eman 
 */

public class MaterialCostDAO {

    public static boolean insertMaterialCost(MaterialCost material){
        Connection connection = null;
        PreparedStatement pstmt = null;
        
        //attempts to connect to the database to insert a new material cost
        try {
           connection = databaseConnection.getConnection();
           
           //auto commit set to false to allow for transactions
           connection.setAutoCommit(false);
           
           //creates a new string with a SQL command and fills out the command with the variables passed in
           String sql = "INSERT INTO material_cost (project_id, description, cost) VALUES (?, ?, ?)";
           pstmt = connection.prepareStatement(sql);
           pstmt.setInt(1, material.getProjectID());
           pstmt.setString(2, material.getDesc());
           pstmt.setDouble(3, material.getCost());
           
           //executes the SQL command
           int rowsAffected = pstmt.executeUpdate();
           
           //if the database is affected then postgres databse has staged the rows so it commits the transaction and is a success
           if(rowsAffected > 0){
               connection.commit();
               System.out.println("SUCCESS: Transaction committed. Saved '" + material.getDesc() + "'.");
               //returns true when the transaction was successful
               return true;
           }
           
        } catch (SQLException error){
            if(connection != null){
                //if anything fails this attempts to rollback the transaction
                //this checks that the connection is still valid and if so rolls back the transaction
                try {
                    connection.rollback();
                    System.out.println("CRITICAL ERROR: Transaction rolled back to prevent data corruption");
                    
                } catch (SQLException e){
                    System.out.println("FATAL: Could not roll back transaction!" + e.getMessage() +"\n");
                }
                
                System.out.println("SQL Error: " + error.getMessage());
            }
        } finally {
            //the finally block will always run and it attempts to close all the connections to avoid memory leaks
            try {
                if (pstmt != null){
                    pstmt.close();
                }
                if (connection != null){
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException error) {
                System.out.println("Error closing database resources: " + error.getMessage());
            }
        }
        
        //returns false when something fails and the transaction was not completed
        return false;
    }
}
