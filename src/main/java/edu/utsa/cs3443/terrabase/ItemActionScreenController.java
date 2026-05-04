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

/**
 * Controller class for handling item actions.
 * Displays selected item details and navigates to edit or remove screens
 * for both inventory and equipped items.
 */
public class ItemActionScreenController implements Initializable {

    @FXML
    private Label itemNameText;

    @FXML
    private ImageView itemPicture;

    private Item selectedItem;

    private DBController dbController;
    private UserController userController;

    /**
     * Initializes the controller by loading database and user controllers.
     *
     * @param location the location used to resolve relative paths
     * @param resources the resources used for localization
     */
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

    /**
     * Sets the currently selected item and updates the UI with its details.
     * Also updates the current inventory selection reference.
     *
     * @param item the selected item
     */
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

    /**
     * Navigates back to the inventory screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("InventoryScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    /**
     * Navigates back to the equipped items screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void goBackEquip(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("EquippedItems.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    /**
     * Navigates to the edit item screen (inventory version).
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     * @throws SQLException if a database error occurs
     */
    @FXML
    private void gotoEditItem(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("EditItemScreen.fxml"));
        Parent root = loader.load();
        EditItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    /**
     * Navigates to the remove item screen (inventory version).
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     * @throws SQLException if a database error occurs
     */
    @FXML
    private void gotoRemoveItem(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("RemoveItemScreen.fxml"));
        Parent root = loader.load();
        RemoveItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    /**
     * Navigates to the edit item screen (equipment version).
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     * @throws SQLException if a database error occurs
     */
    @FXML
    private void gotoEditItemEquip(ActionEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("EditItemScreenFromEquipment.fxml"));
        Parent root = loader.load();
        EditItemScreenController controller = loader.getController();
        controller.setItem(selectedItem);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    /**
     * Navigates to the remove item screen (equipment version).
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     * @throws SQLException if a database error occurs
     */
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