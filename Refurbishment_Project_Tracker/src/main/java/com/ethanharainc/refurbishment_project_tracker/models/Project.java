/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.models;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author eman
 */
public class Project {
    
    //attributes
    private final int id;
    private String name;
    private String status;
    private double intialItemCost;
    private double potentialItemSellPrice;
    private List<MaterialCost> materialCosts;
    private List<LaborLog> laborLogs;
    
    //constructor
    public Project(int id, String name, String status, double boughtPrice){
        this.id = id;
        this.name = name;
        this.status = status;
        this.intialItemCost = boughtPrice;
        this.potentialItemSellPrice = 0.0;
        this.materialCosts = new ArrayList<>();
        this.laborLogs = new ArrayList<>();
    }
    
    public Project(int id, String name, String status, double boughtPrice, double potentialItemSellPrice){
        this.id = id;
        this.name = name;
        this.status = status;
        this.intialItemCost = boughtPrice;
        this.potentialItemSellPrice = potentialItemSellPrice;
        this.materialCosts = new ArrayList<>();
        this.laborLogs = new ArrayList<>();
    }
    
    //getters
    public int getID(){
        return this.id;
    }
    
    public String getName(){
        return this.name;
    }
    
    public String getStatus(){
        return this.status;
    }
    
    public double getInitialPrice(){
        return this.intialItemCost;
    }
    
    public double getPotentialSellPrice(){
        return this.potentialItemSellPrice;
    }
    
    public List<MaterialCost> getMaterialCost(){
        return this.materialCosts;
    }
    
    public List<LaborLog> getLaborLogs(){
        return this.laborLogs;
    }
    
    //setters
    public void setName(String name){
        this.name = name;
    }
    
    public void setStatus(String status){
        this.status = status;
    }
    
    public void setInitialCost(double cost){
        this.intialItemCost = cost;
    }
    
    public void setPotentialCost(double cost){
        this.potentialItemSellPrice = cost;
    }
    
    //add to list attributes
    public void addMaterialCost(MaterialCost material){
        this.materialCosts.add(material);
    }
    
    public void addLaborLog(LaborLog log){
        this.laborLogs.add(log);
    }
    
    //calculate the total cost of a project
    private double calculateTotalCost(){
        double total = 0.0;
        
        for(MaterialCost material : this.materialCosts){
            total += material.getCost();
        }
        
        for(LaborLog log : this.laborLogs){
            total+= log.calculateLaborCost();
        }
        
        return total;
    }
    
    
    //calculate the profit of the project if it gets sold
    public double calculateProfit(){
       double net;
       double totalCost = 0.0;
       
       if(potentialItemSellPrice > 0.0){
           // selling price - (initial cost + refurb cost)
           totalCost += this.calculateTotalCost();
           totalCost += this.intialItemCost;
           
           net = this.potentialItemSellPrice - totalCost;
       }
       else if (potentialItemSellPrice == 0.0){
           return 0.0;
       }
       else{
           System.out.println("ERROR THERE NEEDS TO BE A POSITIVE SELL PRICE TO CALCULATE PROFIT");
           return -0.0;
       }
       return net;
    }
    
    //toString override for debugging
    @Override
    public String toString(){
        StringBuilder projectString = new StringBuilder();
        projectString.append("\n-----------------------\n");
        projectString.append("Project ID: ").append(this.id);
        projectString.append("\nProject Name: ").append(this.name);
        projectString.append("\nProject Status: ").append(this.status);
        projectString.append("\nInital Item Purchase Price: $").append(String.format("%.2f", this.intialItemCost));
        projectString.append("\nPotential Sell Price: $").append(String.format("%.2f", this.potentialItemSellPrice));
        
        
        projectString.append("\n---MATERIAL COST---\n\n");
        if(this.materialCosts.isEmpty()){
            projectString.append("\nNo Material Costs logged yet!\n");
        }
        else{
            for(MaterialCost material : this.materialCosts){
                projectString.append(material.toString());
            }
        }
        
        
        projectString.append("\n---LABOR LOGS---\n\n");
        if(this.laborLogs.isEmpty()){
            projectString.append("\nNo Labor Logged yet!\n");
        }
        else{
            for(LaborLog log : this.laborLogs){
                projectString.append(log.toString());
            }
        }
        
        return projectString.toString();
                
    }
}
