/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.models;

/**
 *
 * @author eman
 */
public class MaterialCost {
    //attributes
    private final int id;
    private final int projectID;
    private String description;
    private double cost;
    
    //constructor
    public MaterialCost(int id, int projectId, String desc, double cost){
        this.id = id;
        this.projectID = projectId;
        this.description = desc;
        this.cost = cost;
    }
    
    //getters
    public int getID(){
        return this.id;
    }
    
    public int getProjectID(){
        return this.projectID;
    }
    
    public String getDesc(){
        return this.description;
    }
    
    public double getCost(){
        return this.cost;
    }
    
    //setters
    public void setDesc(String desc){
        this.description = desc;
    }
    
    public void setCost(double cost){
        this.cost = cost;
    }
    
    //toString override for debugging and printing
    @Override
    public String toString(){
        StringBuilder materialCostToString = new StringBuilder();
        materialCostToString.append("\n----------------------\n");
        materialCostToString.append("Material Cost ID: ").append(this.id);
        materialCostToString.append("\nMaterial Cost Project ID: ").append(this.projectID);
        materialCostToString.append("\nMaterial Cost Description: ").append(this.description);
        materialCostToString.append("\nMaterial Cost: $").append(String.format("%.2f", this.cost));
        materialCostToString.append("\n----------------------\n");
        
        return materialCostToString.toString();
    }
}
