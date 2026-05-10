/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.views;

import com.ethanharainc.refurbishment_project_tracker.controllers.LaborLogController;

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
public class AddLaborView {
    public static GridPane getView() {
        
        //creating a grid to make page layout easy
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(30));
        
        //formatting and spacing for the grid
        formGrid.setHgap(15);
        formGrid.setVgap(15);
        
        // Title
        Label titleLabel = new Label("Log Labor Hours");
        titleLabel.setFont(new Font("Arial Bold", 20));
        formGrid.add(titleLabel, 0, 0, 2, 1);

        //creating text fields for the form
        TextField txtProjectId = new TextField();
        TextField txtHours = new TextField();
        TextField txtRate = new TextField();

        //adding the labels and text fields to the grid
        formGrid.add(new Label("Project ID:"), 0, 1);
        formGrid.add(txtProjectId, 1, 1);
        
        formGrid.add(new Label("Hours Worked:"), 0, 2);
        formGrid.add(txtHours, 1, 2);
        
        formGrid.add(new Label("Hourly Rate ($):"), 0, 3);
        formGrid.add(txtRate, 1, 3);

        //save button
        Button btnSave = new Button("Save Labor Log");
        Label lblMessage = new Label(); 
        lblMessage.setFont(new Font("Arial Bold", 14));
        
        //adding the button to the grid
        formGrid.add(btnSave, 1, 4);
        formGrid.add(lblMessage, 0, 5, 2, 1);

        //save button logic
        btnSave.setOnAction(event -> {
            try {
                //convert the text box string to an int
                int projectId = Integer.parseInt(txtProjectId.getText());
                
                //sending the form data to the controller
                String resultMessage = LaborLogController.addLaborLog(
                    projectId, 
                    txtHours.getText(), 
                    txtRate.getText()
                );
                
                //label with the returned string from the controller
                lblMessage.setText(resultMessage);
                
                //if the string from the controller is a success string then it will display green and clear the form
                //if the string is not a success string then it will display red and the form will not clear
                if (resultMessage.startsWith("SUCCESS")) {
                    lblMessage.setTextFill(Color.GREEN);
                    txtHours.clear();
                    txtRate.clear();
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
