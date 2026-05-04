package edu.utsa.cs3443.terrabase;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Character;
import model.DBController;
import model.Item;
import model.UserController;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Controller class for editing an item.
 * Allows updating item details in both inventory and equipped items.
 */
public class EditItemScreenController {

    @FXML
    private Label itemNameText;

    @FXML
    private ImageView itemPicture;

    @FXML
    private TextField newItemId;

    @FXML
    private TextField itemQuantity;

    @FXML
    private Text failText;

    private Item currentItem;

    private UserController userController;
    private DBController dbController;

    /**
     * Sets the current item and updates UI elements with its details.
     *
     * @param item the item to be edited
     * @throws SQLException if a database error occurs
     */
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

    /**
     * Navigates back to the inventory item action screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void goBack(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromInventory.fxml"));
        Parent root = loader.load();
        ItemActionScreenController controller = loader.getController();
        controller.setItem(currentItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    /**
     * Navigates back to the equipped item action screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void goBackEquip(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromEquipment.fxml"));
        Parent root = loader.load();
        ItemActionScreenController controller = loader.getController();
        controller.setItem(currentItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    /**
     * Updates an item in the inventory with a new item ID and quantity.
     *
     * @param event the action event triggered by the user
     * @throws SQLException if a database error occurs
     * @throws IOException if navigation fails
     */
    @FXML
    private void updateItem(ActionEvent event) throws SQLException, IOException {
        if(currentItem.getId() != 0){
            dbController.deleteItem(userController.getCurrentUser().getCurrentCharacter(), currentItem.getId());
        }
        if(Integer.parseInt(newItemId.getText()) >= 0 && Integer.parseInt(newItemId.getText()) <= 6146){
            currentItem = dbController.getItem(Integer.parseInt(newItemId.getText()));
            dbController.insertItem(userController.getCurrentUser().getCurrentCharacter(), Integer.parseInt(newItemId.getText()), Integer.parseInt(itemQuantity.getText()));
            goBack(event);
        }else{
            failText.setFont(Font.loadFont(getClass().getResourceAsStream("/font/Terraria.TTF"), 18));
            failText.setText("This item does not exist. Enter a value between 0 and 6146");
        }
    }

    /**
     * Updates an equipped item with a new item ID.
     *
     * @param event the action event triggered by the user
     * @throws SQLException if a database error occurs
     * @throws IOException if navigation fails
     */
    @FXML
    private void updateItemEquip(ActionEvent event) throws SQLException, IOException {
        if(Integer.parseInt(newItemId.getText()) >= 0 && Integer.parseInt(newItemId.getText()) <= 6146){

            ArrayList<Item> equipment = userController.getCurrentUser().getCurrentCharacter().getEquipment().getItems();
            for(int i = 0 ; i < equipment.size(); i++){
                if(equipment.get(i).getId() == currentItem.getId()) {
                    equipment.set(i, dbController.getItem(Integer.parseInt(newItemId.getText())));
                    i = 8;
                }
            }

            currentItem = dbController.getItem(Integer.parseInt(newItemId.getText()));
            dbController.deleteEquipment(userController.getCurrentUser().getCurrentCharacter());
            dbController.updateEquipment(userController.getCurrentUser().getCurrentCharacter());
            goBackEquip(event);
        }else{
            failText.setFont(Font.loadFont(getClass().getResourceAsStream("/font/Terraria.TTF"), 18));
            failText.setText("This item does not exist. Enter a value between 0 and 6146");
        }
    }
}