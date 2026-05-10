/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.database;

import com.ethanharainc.refurbishment_project_tracker.models.LaborLog;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author eman
 */
public class LaborLogDAO {
    
    public static boolean insertLaborLog(LaborLog log) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        //attempts to connect to the database to insert a new labor log
        try {
            conn = databaseConnection.getConnection();
            //auto commit set to false to allow for transactions
            conn.setAutoCommit(false);
            
            //creates a new string with a SQL command and fills out the command with the variables passed in
            String sql = "INSERT INTO labor_log (project_id, hours_worked, hourly_rate) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, log.getProjectId());
            pstmt.setDouble(2, log.getHours());
            pstmt.setDouble(3, log.getRate());
            
            //executes the SQL command
            int rowsAffected = pstmt.executeUpdate();
            
            //if the database is affected then postgres databse has staged the rows so it commits the transaction and is a success
            if(rowsAffected > 0){
                conn.commit();
                System.out.println("SUCCESS: Transaction committed. Saved labor log for project: " + log.getProjectId());
                
                //return if the transaction is complete
                return true;
            }
        } catch (SQLException error){
            //if anything fails this attempts to rollback the transaction
            //this checks that the connection is still valid and if so rolls back the transaction
            if(conn != null) {
                try {
                    conn.rollback();
                    System.out.println("CRITICAL ERROR: Transaction rolled back");
                } catch (SQLException e){
                    System.out.println("FATAL: Could not roll back transaction");
                }
                
                System.out.println("SQL Error: " + error.getMessage());
            }
        } finally {
            
            //the finally block will always run and it closes all the connections to avoid memory leaks
            try {
                if (pstmt != null){
                    pstmt.close();
                }
                if (conn != null){
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException error){
                System.out.println("Error closing database resources: " + error.getMessage());
            }
        }
        //returns false if the transaction or anything failed
        return false;
    }
}
