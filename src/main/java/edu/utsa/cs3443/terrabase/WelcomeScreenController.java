package edu.utsa.cs3443.terrabase;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class WelcomeScreenController implements Initializable {

    @FXML
    private ListView<String> characterList;

    @FXML
    private Label welcomeText;

    private UserController userController;

    @FXML
    private void logout(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    private void switchToCharacterScene(String selectedCharacter) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("CharacterScreen.fxml"));
            Parent root = loader.load();

            // Pass data to next controller
            CharacterScreenController controller = loader.getController();

            // Get stage from ListView (no event needed)
            Stage stage = (Stage) characterList.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // initializes and populates the listView.
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        userController = UserController.getInstance();
        welcomeText.setText("Welcome, " + userController.getCurrentUser().getUsername());

        
        String[] characters = {"Character 1", "Character 2", "Character 3", "Character 4"};
        characterList.setItems(FXCollections.observableArrayList(characters));
    }

    @FXML
    private void onListClick() {
        String selected = characterList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            handleSelection(selected);
            switchToCharacterScene(selected);
        }
    }

    private void handleSelection(String item) {
        System.out.println("Selected: " + item);

    }
}
