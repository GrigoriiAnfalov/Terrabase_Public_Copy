package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.DBController;
import model.Inventory;
import model.Item;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ItemActionScreenController implements Initializable {
    @FXML
    private Label itemNameText;

    @FXML
    private ImageView itemPicture;

    private Item selectedItem;

    private DBController dbController;
    private UserController userController;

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
    }

    public void setItem(Item item) {
        this.selectedItem = item;
        if (item != null) {
            itemNameText.setText(item.getId() + ", " + item.getName());
            try {
                String imagePath = "/images/" + item.getId() + ".png";
                Image img = new Image(getClass().getResourceAsStream(imagePath));
                itemPicture.setImage(img);
            } catch (Exception e) {
                System.out.println("Image not found for ID: " + item.getId());
            }
        }

        Inventory inventory = userController.getCurrentUser().getCurrentCharacter().getInventory();
        inventory.setCurrItem(item);
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("InventoryScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void goBackEquip(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("EquippedItems.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @FXML
    private void gotoEditItem(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("EditItemScreen.fxml"));
        Parent root = loader.load();
        EditItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    private void gotoRemoveItem(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RemoveItemScreen.fxml"));
        Parent root = loader.load();
        RemoveItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    private void gotoEditItemEquip(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("EditItemScreenFromEquipment.fxml"));
        Parent root = loader.load();
        EditItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    private void gotoRemoveItemEquip(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RemoveItemScreenFromEquipment.fxml"));
        Parent root = loader.load();
        RemoveItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }
}
