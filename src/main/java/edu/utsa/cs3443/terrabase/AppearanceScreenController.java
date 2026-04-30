package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.DBController;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AppearanceScreenController implements Initializable {

    @FXML
    Text appearanceText;

    DBController dbController;
    UserController userController;

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("CharacterScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            dbController = DBController.getInstance();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        try {
            userController = UserController.getInstance();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        ArrayList<String> look = new ArrayList<>();

        try {
            look = dbController.getAppearance(userController.getCurrentUser().getCurrentCharacter());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        String idk = "";
        idk += "Outfit ID: " + look.get(0) + "\n";
        idk += "Hair ID: " + look.get(1) + "\n";
        idk += "Hair Color: " + look.get(2) + "\n";
        idk += "Eye Color: " + look.get(3) + "\n";
        idk += "Shirt Color: " + look.get(4) + "\n";
        idk += "Undershirt Color: " + look.get(5) + "\n";
        idk += "Pants Color: " + look.get(6) + "\n";
        idk += "Boots ID: " + look.get(7) + "\n";

        appearanceText.setText(idk);
    }

/*
     : 0xFFFFFF&#10;Boots Color: 0xFFFFFF" textAlignment="CENTER" wrappingWidth="604">

 */

}
