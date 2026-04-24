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
import model.Item;

import java.io.IOException;

public class ItemActionScreenController {
    @FXML
    private Label itemNameText;

    @FXML
    private ImageView itemPicture;

    private Item selectedItem;

    public void setItem(Item item) {
        this.selectedItem = item;
        if (item != null) {
            itemNameText.setText(item.getName());
            try {
                String imagePath = "/images/" + item.getId() + ".png";
                Image img = new Image(getClass().getResourceAsStream(imagePath));
                itemPicture.setImage(img);
            } catch (Exception e) {
                System.out.println("Image not found for ID: " + item.getId());
            }
        }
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
    private void gotoEditItem(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("EditItemScreen.fxml"));
        Parent root = loader.load();
        EditItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    private void gotoRemoveItem(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RemoveItemScreen.fxml"));
        Parent root = loader.load();
        RemoveItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }
}
