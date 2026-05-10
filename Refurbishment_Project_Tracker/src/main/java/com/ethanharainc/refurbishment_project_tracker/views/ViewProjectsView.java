/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.views;

import com.ethanharainc.refurbishment_project_tracker.controllers.ProjectController;
import com.ethanharainc.refurbishment_project_tracker.models.Project;

import java.util.List;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
/**
 *
 * @author eman
 */
public class ViewProjectsView {
    public static GridPane getView() {
        
        //makes a grid and sets the spacing for it
        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(30));
        formGrid.setHgap(15);
        formGrid.setVgap(15);

        // Title
        Label titleLabel = new Label("Project Database");
        titleLabel.setFont(new Font("Arial Bold", 20));
        formGrid.add(titleLabel, 0, 0);

        //makes a new listview for the UI to list out the projects
        ListView<String> projectListView = new ListView<>();
        projectListView.setPrefSize(600, 400); // Make it nice and big

        // gets all of the projects from the database
        List<Project> projects = ProjectController.getAllProjects();

        // Check if the database is empty
        if (projects.isEmpty()) {
            projectListView.getItems().add("No projects found in the database.");
        } else {
            // Loop through each project and format it into a readable string
            for (Project p : projects) {
                //formats a string with the project information using the getters
                String formattedProject = String.format(
                    "ID: %d | Name: %s | Status: %s | Cost: $%.2f | Sell Price: $%.2f",
                    p.getID(),
                    p.getName(),
                    p.getStatus(),
                    p.getInitialPrice(),
                    p.getPotentialSellPrice()
                );
                projectListView.getItems().add(formattedProject);
            }
        }

        formGrid.add(projectListView, 0, 1);
        
        //return the grid with the formatted data
        return formGrid;
    }
}
