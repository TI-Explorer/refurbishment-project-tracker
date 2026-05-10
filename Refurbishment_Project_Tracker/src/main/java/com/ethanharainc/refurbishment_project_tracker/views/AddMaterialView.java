/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.views;

import com.ethanharainc.refurbishment_project_tracker.controllers.MaterialCostController;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.paint.Color;
/**
 *
 * @author eman
 */
public class AddMaterialView {
    public static GridPane getView() {
        
        //setting up a grid for the page
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(30));
        
        //formatting for the grid
        formGrid.setHgap(15);
        formGrid.setVgap(15);

        // Title
        Label titleLabel = new Label("Log a Material Cost");
        titleLabel.setFont(new Font("Arial Bold", 20));
        formGrid.add(titleLabel, 0, 0, 2, 1);

        //creating text fields
        TextField txtProjectId = new TextField();
        TextField txtDescription = new TextField();
        TextField txtCost = new TextField();

        //adding the forms and the text fields to the grid
        formGrid.add(new Label("Project ID:"), 0, 1);
        formGrid.add(txtProjectId, 1, 1);
        
        formGrid.add(new Label("Material Description:"), 0, 2);
        formGrid.add(txtDescription, 1, 2);
        
        formGrid.add(new Label("Cost ($):"), 0, 3);
        formGrid.add(txtCost, 1, 3);

        //save button
        Button btnSave = new Button("Save Material");
        Label lblMessage = new Label(); 
        lblMessage.setFont(new Font("Arial Bold", 14));
        
        //adding the button to the grid
        formGrid.add(btnSave, 1, 4);
        formGrid.add(lblMessage, 0, 5, 2, 1);

        // save button logic
        btnSave.setOnAction(event -> {
            try {
                
                //set the string text from the text box to a int
                int projectId = Integer.parseInt(txtProjectId.getText());
                
                //sends the form information to the controller
                String resultMessage = MaterialCostController.addMaterialCost(
                    projectId, 
                    txtDescription.getText(), 
                    txtCost.getText()
                );
                
                //display the returned string from the controller for the user
                lblMessage.setText(resultMessage);
                
                //if the string the controller sent back is a success string then it will clear the form and the message will display in green
                //if the string is not a sucess string then the message is displayed in red and the form does not clear
                if (resultMessage.startsWith("SUCCESS")) {
                    lblMessage.setTextFill(Color.GREEN);
                    txtDescription.clear();
                    txtCost.clear();
                } else {
                    lblMessage.setTextFill(Color.RED);
                }
                
            } catch (NumberFormatException e) {
                //data validation
                lblMessage.setTextFill(Color.RED);
                lblMessage.setText("ERROR: Project ID must be a valid whole number.");
            }
        });

        return formGrid;
    }
}
