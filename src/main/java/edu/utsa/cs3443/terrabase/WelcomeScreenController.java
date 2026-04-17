package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeScreenController {
    @FXML
    Button logoutButton;

    @FXML
    private void handleNextPage(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
    @FXML
    private void logout(ActionEvent event) throws IOException {
        handleNextPage(event);
    }
}
