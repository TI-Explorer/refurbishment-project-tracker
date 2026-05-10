/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.database;

import com.ethanharainc.refurbishment_project_tracker.models.Project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author eman
 */
public class ProjectDAO {
    public static int insertproject(Project project){
        Connection connection = null;
        PreparedStatement pstmt = null;
        
        //will hold the auto generated ID from postgres database once the project is added
        ResultSet rs = null;
        //default is -1 so that it will be known if it failed
        int generatedId = -1;
        
        //attempts to connect to the database to add the new project
        try {
            connection = databaseConnection.getConnection();
            //auto commit is false to allow for manual transactions
            connection.setAutoCommit(false);
            
            //preapres a string that is a SQL statement with variables in the so that they can be added from the 
            //variables passed into the function
            String sql = "INSERT INTO project (name, status, initial_cost, potential_sell_price) VALUES (?, ?, ?, ?)";
            
            //gets the generated primary key from the database
            pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            //bind the variables to the placeholders to prevent a SQL injection
            pstmt.setString(1, project.getName());
            pstmt.setString(2, project.getStatus());
            pstmt.setDouble(3, project.getInitialPrice());
            pstmt.setDouble(4, project.getPotentialSellPrice());
            
            //executes the SQL command
            int rowsAffected = pstmt.executeUpdate();
            
            //if the insert worked then the generated key is grabbed from the new ID
            if(rowsAffected > 0){
                rs = pstmt.getGeneratedKeys();
                if(rs.next()){
                    generatedId = rs.getInt(1);
                }
                //commits the transaction and displays a success message
                connection.commit();
                System.out.println("SUCCESS: Transaction committed! Created project '" + project.getName() + "' with ID: " + generatedId);
            }
        } catch (SQLException error){
            if (connection != null){
                //attempts to rollback the transaction if something fails to prevent data corruption
                try {
                    connection.rollback();
                    System.out.println("CRITIAL ERROR: Transaction rolled back");
                } catch (SQLException e){
                    System.out.println("FATAL: Could not roll back transaction! " + e.getMessage());
                }
                System.err.println("SQL Error: " + error.getMessage());
            }
        } finally {
            
            //attempts to close all of the connections to prevent memory leaks
            try {
                if (rs != null){
                    rs.close();
                }
                if(pstmt != null){
                    pstmt.close();
                }
                if(connection != null){
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException error){
                System.err.println("Error closing database resources: " + error.getMessage());
            }
        }
        
        //returns the generated projectID (primary key) in the database
        return generatedId;
    }
    
    
    public static List<Project> getAllProjects(){
        List<Project> projectList = new ArrayList<>();
        Connection connection = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        //attempt to connect to the database and run a select query
        try {
            connection = databaseConnection.getConnection();
            
            String sql = "SELECT * FROM project ORDER BY project_id ASC";
            
            pstmt = connection.prepareStatement(sql);
            
            //executes the SQL query
            rs = pstmt.executeQuery();
            
            //loop through every single row returned by the query
            while (rs.next()) {
                //make variables to hold all of the project info for each project returned
                int id = rs.getInt("project_id");
                String name = rs.getString("name");
                String status = rs.getString("status");
                double cost = rs.getDouble("initial_cost");
                double sellPrice = rs.getDouble("potential_sell_price");
                
                Project p;
                //if there is a selling price set then it adds a new project made with the sell price constructor
                //otherwise it uses the no sell price constructor and adds the new project to the list
                if (sellPrice > 0.0){
                    p = new Project(id, name, status, cost, sellPrice);
                }
                else {
                    p = new Project(id, name, status, cost);
                }
                
                projectList.add(p);
            }
        } catch (SQLException error){
            //catches if there is an erorr and displays it to the console
            System.out.println("SQL ERROR while getting projects: " + error.getMessage());
        } finally {
            //attempts to close all of the connections to avoid a memeory leak
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (connection != null) connection.close();
            } catch (SQLException error) {
                System.out.println("Error closing database read resources: " + error.getMessage());
            }
        
        }
        
        //return the list of projects
        return projectList;
    }   
}
