/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.views;

import com.ethanharainc.refurbishment_project_tracker.controllers.ProjectController;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
/**
 *
 * @author eman
 */
public class CreateProjectView {
    public static GridPane getView() {
        
        //Grid for UI organizaion and placement
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(30));
        
        //padding and spacing for the grid items
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        
        //adding the title to the page
        Label titleLabel = new Label("Create a New Project");
        titleLabel.setFont(new Font("Arial Bold", 20));
        formGrid.add(titleLabel, 0, 0, 2, 1);
        
        //creating text fields now for user input
        TextField txtName = new TextField();
        TextField txtStatus = new TextField();
        TextField txtInitialCost = new TextField();
        TextField txtSellPrice = new TextField();
        
        //labels for each of the text fields
        formGrid.add(new Label("Project Name:"), 0, 1);
        formGrid.add(txtName, 1, 1);
        
        formGrid.add(new Label("Status (e.g., Draft):"), 0, 2);
        formGrid.add(txtStatus, 1, 2);
        
        formGrid.add(new Label("Initial Cost ($):"), 0, 3);
        formGrid.add(txtInitialCost, 1, 3);
        
        formGrid.add(new Label("Potential Sell Price ($):"), 0, 4);
        formGrid.add(txtSellPrice, 1, 4);
        
        //save button
        Button btnSave = new Button("Save Project");
        Label lblMessage = new Label(); 
        lblMessage.setFont(new Font("Arial Bold", 14));
        
        //formatting on the grid for the save button
        formGrid.add(btnSave, 1, 5);
        formGrid.add(lblMessage, 0, 6, 2, 1);

        // Send form data to the Controller when clicked
        btnSave.setOnAction(event -> {
            String resultMessage = ProjectController.createNewProject(
                txtName.getText(), 
                txtStatus.getText(), 
                txtInitialCost.getText(), 
                txtSellPrice.getText()
            );
            
            //shows the returned message from the controllers
            lblMessage.setText(resultMessage);
            
            //if the message is a success message then it will clear the form and notify the user
            //if the message is not a sucess then it will keep the form filled out while notifying the user
            if (resultMessage.startsWith("SUCCESS")) {
                lblMessage.setTextFill(javafx.scene.paint.Color.GREEN);
                txtName.clear();
                txtStatus.clear();
                txtInitialCost.clear();
                txtSellPrice.clear();
            } else {
                lblMessage.setTextFill(javafx.scene.paint.Color.RED);
            }
        });

        return formGrid;
    }
}
