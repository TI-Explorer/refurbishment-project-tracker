/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.models;

/**
 *
 * @author eman
 */
public class LaborLog {
    
    //attributes
    private final int id;
    private final int projectID;
    private double hours;
    private double rate;
    
    //constructor
    public LaborLog(int id, int projectId, double hours, double rate){
        this.id = id;
        this.projectID = projectId;
        this.hours = hours;
        this.rate = rate;
    }
    
    //getters
    public int getID(){
        return this.id;
    }
    
    public int getProjectId(){
        return this.projectID;
    }
    
    public double getHours(){
        return this.hours;
    }
    
    public double getRate(){
        return this.rate;
    }
    
    //setters
    public void setHours(double hours){
        this.hours = hours;
    }
    
    public void setRate(double rate){
        this.rate = rate;
    }
    
    //calculating total cost of labor
    public double calculateLaborCost(){
        return this.hours * this.rate;
    }
    
    //toString override so that it can be printed and debugged
    @Override
    public String toString(){
        StringBuilder LaborLogString = new StringBuilder();
        
        LaborLogString.append("\n---------------------\n");
        LaborLogString.append("Labor Log ID: ").append(this.id);
        LaborLogString.append("\nLabor Log Project ID: ").append(this.projectID);
        LaborLogString.append("\nLabor Log Hours: ").append(this.hours);
        LaborLogString.append("\nLabor Log Rate: $").append(String.format("%.2f", this.rate)).append(" per hour");
        LaborLogString.append("\nTotal Cost of Labor: $").append(this.calculateLaborCost());
        LaborLogString.append("\n---------------------\n");
        
        return LaborLogString.toString();
    }
}
