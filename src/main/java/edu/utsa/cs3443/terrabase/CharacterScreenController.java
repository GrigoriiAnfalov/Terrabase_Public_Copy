package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.DBController;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class CharacterScreenController implements Initializable {

    private DBController dbController;
    private UserController userController;

    @FXML
    Label welcomeText = new Label();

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

    @Override
    public void initialize(URL location, ResourceBundle resources){
        try {
            userController = UserController.getInstance();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        try {
            dbController = DBController.getInstance();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        String characterName = userController.getCurrentUser().getCurrentCharacter().getName();
        welcomeText.setText(characterName);
    }

    public void gotoAllItems(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("AllItemsScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
}
