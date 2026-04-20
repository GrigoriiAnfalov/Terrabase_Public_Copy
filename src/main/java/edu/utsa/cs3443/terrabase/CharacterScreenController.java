package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class CharacterScreenController {

    @FXML
    private void gotoAppearance(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("AppearanceScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void gotoInventory(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("InventoryScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void gotoEquipped(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("EquippedItems.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("welcomeScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

}
