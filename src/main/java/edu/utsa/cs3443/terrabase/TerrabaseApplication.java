package edu.utsa.cs3443.terrabase;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.sql.*;

import java.io.IOException;

import javafx.application.Application.*;

public class TerrabaseApplication extends Application {
    public static void main(String[] args) throws SQLException {
        launch(args);
    }


    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TerrabaseApplication.class.getResource("LoginScreen.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Terrabase");
        stage.setScene(scene);
        stage.show();
    }
}
