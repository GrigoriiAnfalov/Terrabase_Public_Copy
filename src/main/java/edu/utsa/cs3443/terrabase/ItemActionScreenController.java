package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;

public class ItemActionScreenController {

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("CharacterScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void gotoEditItem(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("EditItemScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void gotoRemoveItem(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("RemoveItemScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
}
