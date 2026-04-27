package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
import java.sql.SQLException;

public class RemoveItemScreenController {
    @FXML
    private Label itemNameText;

    @FXML
    private ImageView itemPicture;

    private Item currentItem;

    private UserController userController;
    private DBController dbController;

    public void setItem(Item item) throws SQLException {
        userController = UserController.getInstance();
        dbController = DBController.getInstance();

        this.currentItem = item;
        if (item != null) {
            itemNameText.setText(item.getName());
            try {
                String imagePath = "/images/" + item.getId() + ".png";
                Image img = new Image(getClass().getResourceAsStream(imagePath));
                itemPicture.setImage(img);
            } catch (Exception e) {
                System.out.println("Image error: " + e.getMessage());
            }
        }
    }

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromInventory.fxml"));
        Parent root = loader.load();
        ItemActionScreenController controller = loader.getController();
        controller.setItem(currentItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    private void removeItem(ActionEvent event) throws IOException {
        Inventory inventory = userController.getCurrentUser().getCurrentCharacter().getInventory();
        inventory.getItems().remove(currentItem);
        System.out.println(inventory.getItems().size());
        dbController.updateInventory(userController.getCurrentUser().getCurrentCharacter(), currentItem);
        goBack(event);
    }
}
