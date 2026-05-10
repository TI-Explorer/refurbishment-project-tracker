/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.controllers;

import com.ethanharainc.refurbishment_project_tracker.database.MaterialCostDAO;
import com.ethanharainc.refurbishment_project_tracker.models.MaterialCost;

/**
 *
 * @author eman
 */

public class MaterialCostController {
    public static String addMaterialCost(int projectID, String description, String costStr){
        
        //checks the description passed in through the form
        if (description == null || description.trim().isEmpty()){
            return "ERROR: Material description cannot be empty!";
        }
        
        double cost;
        
        //checks that the item cost is not empty and is valid before casting it to the cost double
        try {
            if (costStr == null || costStr.trim().isEmpty()){
                return "ERROR: Material cost cannot be empty!";
            }
            cost = Double.parseDouble(costStr);
        } catch (NumberFormatException error){
            return "ERROR: Material cost must be a valid number " + error.getMessage();
        }
          
        //validates that the cost is not a negative number
        if (cost < 0){
            return "ERROR: Material cost cannot be negative!";
        }
        
        //makes a new materialCost item from the data passed from the form
        MaterialCost newMaterial = new MaterialCost(0, projectID, description, cost);
        
        //if this is returned true then the material was added to the database
        boolean isAdded = MaterialCostDAO.insertMaterialCost(newMaterial);
        
        //if the material was added and returned true then a success string is returned to the view
        //otherwise a error string is passed returned
        if(isAdded){
            return "SUCCESS: Added '" + description + "' to project " + projectID;
        } 
        else {
            return "CRITICAL ERROR: Failed to save material cost to the database!";
        }
    }
}
