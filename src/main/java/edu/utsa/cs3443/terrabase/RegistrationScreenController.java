package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.DBController;
import model.User;
import model.UserController;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller class for handling user registration.
 * Manages creation of new user accounts and navigation between login and registration screens.
 */
public class RegistrationScreenController {

    private UserController userController;
    private DBController dbController;

    @FXML
    private TextField usernameTextField;

    @FXML
    private TextField passwordTextField;

    @FXML
    private Text wrongLogin;

    /**
     * Registers a new user if the username does not already exist.
     * Adds the user to the database and returns to the login screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     * @throws SQLException if a database error occurs
     */
    @FXML
    private void register(ActionEvent event) throws IOException, SQLException {

        userController = UserController.getInstance();
        dbController = DBController.getInstance();

        String username = usernameTextField.getText();
        String password = passwordTextField.getText();

        if(!userController.ifUserExists(username)){
            dbController.addUser(username, password);
            userController.loadUsers();

            Parent newRoot = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(newRoot);
        }else{
            wrongLogin.setText("A user with this username already exists.");
        }
    }

    /**
     * Navigates back to the login screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void gotoLogin(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
}