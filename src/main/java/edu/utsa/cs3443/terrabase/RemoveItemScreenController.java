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
import model.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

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
            itemNameText.setText(item.getId() + ", " + item.getName());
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
    private void goBackEquip(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromEquipment.fxml"));
        Parent root = loader.load();
        ItemActionScreenController controller = loader.getController();
        controller.setItem(currentItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    @FXML
    private void removeItem(ActionEvent event) throws IOException, SQLException {
        dbController.deleteItem(userController.getCurrentUser().getCurrentCharacter(), currentItem.getId());
        currentItem = dbController.getItem(0);
        goBack(event);
    }

    @FXML
    private void removeItemEquip(ActionEvent event) throws IOException, SQLException {
        ArrayList<Item> equipment = userController.getCurrentUser().getCurrentCharacter().getEquipment().getItems();
        for(int i = 0 ; i < equipment.size(); i++){
            if(equipment.get(i).getId() == currentItem.getId()) {
                equipment.set(i, dbController.getItem(0));
                i = 8;
            }
        }
        //userController.getCurrentUser().getCurrentCharacter().getEquipment().setItems(equipment);

        dbController.deleteEquipment(userController.getCurrentUser().getCurrentCharacter());
        currentItem = dbController.getItem(0);
        dbController.updateEquipment(userController.getCurrentUser().getCurrentCharacter());
        goBackEquip(event);
    }
}
