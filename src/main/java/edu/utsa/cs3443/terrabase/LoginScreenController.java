package edu.utsa.cs3443.terrabase;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.DBController;
import model.User;
import model.UserController;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller class for handling user login and navigation to other screens.
 * Validates user credentials and initializes the current user session.
 */
public class LoginScreenController {

    @FXML
    TextField usernameTextField;

    @FXML
    TextField passwordTextField;

    @FXML
    Button loginButton;

    @FXML
    Text wrongLogin;

    private UserController userController;
    private DBController dbController;

    /**
     * Initializes the controller by loading the UserController and DBController instances.
     *
     * @throws SQLException if database controller initialization fails
     */
    @FXML
    private void initialize() throws SQLException {
        userController = UserController.getInstance();
        dbController = DBController.getInstance();
    }

    /**
     * Navigates to the welcome screen after a successful login.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void handleNextPage(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("welcomeScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    /**
     * Validates the user's login credentials and logs the user in if valid.
     * Loads the user's characters and assigns the current session user.
     *
     * @param event the action event triggered by the user
     * @throws IOException if navigation fails
     * @throws SQLException if a database error occurs
     */
    @FXML
    private void login(ActionEvent event) throws IOException, SQLException {
        String username = usernameTextField.getText();
        String password = passwordTextField.getText();
        if(userController.isUserExists(username, password)){
            User currentUser = userController.findUser(username, password);
            userController.assignCurrentUser(currentUser);

            dbController.getCharacters(currentUser.getCharacters(), currentUser);

            handleNextPage(event);
        }else{
            wrongLogin.setFont(Font.loadFont(getClass().getResourceAsStream("/font/Terraria.TTF"), 18));
            wrongLogin.setText("Wrong username and/or password");
        }
    }

    /**
     * Navigates to the registration screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void gotoRegistration(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("RegistrationScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
}