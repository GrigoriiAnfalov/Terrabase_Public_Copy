package edu.utsa.cs3443.terrabase;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.User;
import model.UserController;

//import java.awt.*;
//import java.awt.event.ActionEvent;
import java.io.IOException;
import java.sql.SQLOutput;

public class LoginScreenController {

    @FXML
    TextField usernameTextField;

    @FXML
    TextField passwordTextField;

    @FXML
    Button loginButton;

    @FXML
    Text wrongLogin;

    private UserController userController = UserController.getInstance();

    //userController = UserController.getInstance();

    @FXML
    private void handleNextPage(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("welcomeScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }
    @FXML
    private void login(ActionEvent event) throws IOException {
        if(userController.isUserExists(usernameTextField.getText(), passwordTextField.getText())){
            handleNextPage(event);
        }else{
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
