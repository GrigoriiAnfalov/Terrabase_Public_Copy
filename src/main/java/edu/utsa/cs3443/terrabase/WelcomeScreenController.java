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
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import model.DBController;
import model.UserController;
import model.Character;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class WelcomeScreenController implements Initializable {

    @FXML
    private ListView<Character> characterList;

    @FXML
    private Label welcomeText;

    private UserController userController;
    private DBController dbController;

    @FXML
    private void logout(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void createCharacter(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("CreateCharacterScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    private void switchToCharacterScene(Character selectedCharacter) {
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
        welcomeText.setText("Welcome, " + userController.getCurrentUser().getUsername() + "!");
        
        characterList.setItems(FXCollections.observableArrayList(userController.getCurrentUser().getCharacters()));
        characterList.setCellFactory(lv -> new javafx.scene.control.ListCell<model.Character>() {
            private Button deleteButton = new Button("Delete");
            private Label label = new Label();
            private HBox hbox = new HBox();

            {
                hbox.setSpacing(10);
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                hbox.getChildren().addAll(label, spacer, deleteButton);

                deleteButton.setOnAction(e -> {
                    Character item = getItem();
                    if (item != null) {
                        characterList.getItems().remove(item);
                        try {
                            dbController.deleteCharacter(item);
                        } catch (SQLException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                });
            }

            protected void updateItem(Character p, boolean empty) {
                super.updateItem(p, empty);
                if (empty || p == null) {
                    setText(null);
                } else {
                    label.setText(p.toString());
                    setGraphic(hbox);
                }
            }
        });
    }

    @FXML
    private void onListClick() throws SQLException {
        Character selected = characterList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            handleSelection(selected);
            userController.getCurrentUser().setCurrentCharacter(selected);
            switchToCharacterScene(selected);
        }
    }

    private void handleSelection(Character item) throws SQLException {
        //dbController.getEquipment(item);
        //dbController.updateEquipment(item);
        //System.out.println(dbController.getNextCharacterId());
        System.out.println("Selected: " + item);
    }
}
