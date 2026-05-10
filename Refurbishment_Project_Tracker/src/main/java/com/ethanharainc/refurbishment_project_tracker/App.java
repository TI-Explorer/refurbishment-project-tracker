package com.ethanharainc.refurbishment_project_tracker;

import com.ethanharainc.refurbishment_project_tracker.views.CreateProjectView;
import com.ethanharainc.refurbishment_project_tracker.views.AddMaterialView;
import com.ethanharainc.refurbishment_project_tracker.views.AddLaborView;
import com.ethanharainc.refurbishment_project_tracker.views.ViewProjectsView;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        
        //border pane object because it is a desktop application
        BorderPane root = new BorderPane();
        
        // vbox for the sidebar with 15px between items
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #2c3e50;");
        
        //label for the sidebar
        Label menuLabel = new Label("MENU");
        menuLabel.setTextFill(javafx.scene.paint.Color.WHITE);
        menuLabel.setFont(new Font("Arial Bold", 16));
        
        //button objects
        Button btnNewProject = new Button("Create New Project");
        Button btnAddMaterial = new Button("Add Material Cost");
        Button btnAddLabor = new Button("Add Labor Log");
        Button btnViewProjects = new Button("View All Projects");
        
        //button styling to fit the sidebar
        btnNewProject.setMaxWidth(Double.MAX_VALUE);
        btnAddMaterial.setMaxWidth(Double.MAX_VALUE);
        btnAddLabor.setMaxWidth(Double.MAX_VALUE);
        btnViewProjects.setMaxWidth(Double.MAX_VALUE);
        
        //button actions for when pressed. When any are pressed they will open the respective view pages
        btnNewProject.setOnAction(event -> root.setCenter(CreateProjectView.getView()));
        btnAddMaterial.setOnAction(event -> root.setCenter(AddMaterialView.getView()));
        btnAddLabor.setOnAction(event -> root.setCenter(AddLaborView.getView()));
        btnViewProjects.setOnAction(event -> root.setCenter(ViewProjectsView.getView()));
        
        
        sidebar.getChildren().addAll(menuLabel, btnNewProject, btnAddMaterial, btnAddLabor, btnViewProjects);
        root.setLeft(sidebar);
        
        //box for displaying placeholder text so the area is not blank initally
        //this is the same space the different forms will later be populated when buttons are pressed
        VBox centerDisplay = new VBox(20);
        centerDisplay.setPadding(new Insets(30));
        Label welcomeLabel = new Label("Refurbishment Project Tracker");
        welcomeLabel.setFont(new Font("Arial Bold", 24));
        Label instructions = new Label("Select an option from the menu to begin.");
        
        centerDisplay.getChildren().addAll(welcomeLabel, instructions);
        
        //put the welcome screen in the center
        root.setCenter(centerDisplay);
        
        // sets the window size, title, and loads all of the stuff into a scene
        //shows the scene once all of the items are loaded into it
        //makes window default 800x600
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Ethan Hara Inc. - Refurb Tracker");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}