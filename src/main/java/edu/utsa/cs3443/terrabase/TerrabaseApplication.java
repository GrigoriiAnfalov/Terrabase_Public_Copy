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

        /*
        String dbUrl = "jdbc:sqlite:" + System.getProperty("user.dir") + "/database/data.sqlite";
        Connection conn = null;
        conn = DriverManager.getConnection(dbUrl);

        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM user;");
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            System.out.println("ID: " + rs.getString("username") + ", Password: " + rs.getString("password"));

        }
        */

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
