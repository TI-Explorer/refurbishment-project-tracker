/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.controllers;

import com.ethanharainc.refurbishment_project_tracker.database.LaborLogDAO;
import com.ethanharainc.refurbishment_project_tracker.models.LaborLog;
/**
 *
 * @author eman
 */
public class LaborLogController {
    public static String addLaborLog(int projectID, String hourStr, String rateStr) {
        double hours;
        double rate;
        
        //validating that both the hours and rate before casting them to doubles
        try {
            if(hourStr == null || hourStr.trim().isEmpty() || rateStr == null || rateStr.trim().isEmpty()){
                return "ERROR: Hours and rate cannot be empty!";
            }
            
            hours = Double.parseDouble(hourStr);
            rate = Double.parseDouble(rateStr);
        } catch (NumberFormatException error){
            return "ERROR: Hours and rate must be valid numbers! " + error.getMessage();
        }
        
        //validating that rate and hours are both not negative
        if(hours < 0 || rate < 0){
            return "ERROR: Neither hours or rate can be negative";
        }
        
        //creates a new labor log item
        LaborLog newLog = new LaborLog(0, projectID, hours, rate);
        
        //attempts to add the labor log to the database and will return true if successful or false if it fails
        boolean isAdded = LaborLogDAO.insertLaborLog(newLog);
        
        //if the labor log was added to the database then a success string is returned 
        //otherwise an error message is returned
        if(isAdded) {
            return "SUCCESS: Added " + hours + " hours worked to project " + projectID;
        }
        else {
            return "CRITICAL ERROR: Failed to save labor log to the database!";
        }
    }
}
