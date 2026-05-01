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

    @FXML
    private void initialize() throws SQLException {
        userController = UserController.getInstance();
        dbController = DBController.getInstance();
    }

    @FXML
    private void handleNextPage(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("welcomeScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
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

    @FXML
    private void gotoRegistration(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("RegistrationScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
}
