package edu.utsa.cs3443.terrabase;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.sql.*;

import java.io.IOException;

import javafx.application.Application.*;

/**
 * Main application class for the Terrabase program.
 * Launches the JavaFX application and loads the login screen on startup.
 */
public class TerrabaseApplication extends Application {

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments passed to the program
     * @throws SQLException if a database error occurs during launch
     */
    public static void main(String[] args) throws SQLException {
        launch(args);
    }

    /**
     * Initializes and displays the primary stage of the application.
     * Loads the LoginScreen FXML as the initial view.
     *
     * @param stage the primary stage for this application
     * @throws IOException if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TerrabaseApplication.class.getResource("LoginScreen.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Terrabase");
        stage.setScene(scene);
        stage.show();
    }
}