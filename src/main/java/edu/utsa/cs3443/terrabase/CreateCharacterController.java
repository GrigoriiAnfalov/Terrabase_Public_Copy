package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.DBController;
import model.User;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.ResourceBundle;

/**
 * Controller class for creating a new character.
 * Handles user input, validation, and character creation through the database.
 */
public class CreateCharacterController implements Initializable {

    @FXML
    TextField usernameField;
    @FXML
    TextField characterNameField;
    @FXML
    TextField hairIdField;
    @FXML
    TextField hairColorField;
    @FXML
    TextField eyeColorField;
    @FXML
    TextField outfitIdField;
    @FXML
    TextField shirtColorField;
    @FXML
    TextField underColorField;
    @FXML
    TextField pantsColorField;
    @FXML
    TextField bootsColorField;
    @FXML
    ChoiceBox<String> difficultyChoice;
    @FXML
    Text failText;

    DBController dbController;
    UserController userController;

    private String username;
    private String name = "fillerCharacter";
    private int hairdId = 0;
    private String hairColor = "0x000000";
    private String eyeColor = "0x000000";
    private int outfitId = 0;
    private String shirtColor = "0x000000";
    private String underColor = "0x000000";
    private String pantsColor = "0x000000";
    private String bootsColor = "0x000000";

    /**
     * Navigates back to the welcome screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("welcomeScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    /**
     * Initializes the controller by setting up controllers,
     * configuring UI elements, and populating default values.
     *
     * @param location the location used to resolve relative paths
     * @param resources the resources used for localization
     */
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

        if(!userController.getCurrentUser().getUsername().equals("admin")){
            usernameField.setText(userController.getCurrentUser().getUsername());
            usernameField.setEditable(false);
            //usernameField.setDisable(true);
        }

        difficultyChoice.getItems().addAll("Journey", "Classic", "Expert", "Master");
        difficultyChoice.setValue("Journey");
        //System.out.println(difficultyChoice.getSelectionModel().getSelectedIndex());
    }

    /**
     * Creates a new character using user input and stores it in the database.
     * Performs validation and updates the current user's character list.
     *
     * @param event the action event triggered by the user
     * @throws SQLException if a database error occurs
     * @throws IOException if navigation fails
     */
    @FXML
    public void createCharacter(ActionEvent event) throws SQLException, IOException {
        if (!usernameField.getText().isEmpty()) username = usernameField.getText();
        if(!userController.ifUserExists(username)){
            failText.setText("User with that username does not exist.");
        }else{
            if (!characterNameField.getText().isEmpty()) name = characterNameField.getText();
            if (!hairIdField.getText().isEmpty()) hairdId = Integer.parseInt(hairIdField.getText());
            if (!hairColorField.getText().isEmpty()) hairColor = hairColorField.getText();
            if (!eyeColorField.getText().isEmpty()) eyeColor = eyeColorField.getText();
            if (!outfitIdField.getText().isEmpty()) outfitId = Integer.parseInt(outfitIdField.getText());
            if (!shirtColorField.getText().isEmpty()) shirtColor = shirtColorField.getText();
            if (!underColorField.getText().isEmpty()) underColor = underColorField.getText();
            if (!pantsColorField.getText().isEmpty()) pantsColor = pantsColorField.getText();
            if (!bootsColorField.getText().isEmpty()) bootsColor = bootsColorField.getText();

            dbController.createNewCharacter(username, name, difficultyChoice.getSelectionModel().getSelectedIndex(), hairdId, hairColor, eyeColor, outfitId, shirtColor, underColor, pantsColor, bootsColor);
            User currentUser = userController.getCurrentUser();
            dbController.getCharacters(currentUser.getCharacters(), currentUser);
            goBack(event);
        }
    }
}