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

public class RemoveItemScreenController {
    @FXML
    private Label itemNameText;

    @FXML
    private ImageView itemPicture;

    private Item currentItem;

    public void setItem(Item item) {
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
}
