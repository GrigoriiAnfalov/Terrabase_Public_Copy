package edu.utsa.cs3443.terrabase;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Character;
import model.DBController;
import model.Item;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Map;
import java.util.ResourceBundle;

/**
 * Controller class for displaying and managing the player's inventory.
 * Handles loading inventory items, displaying quantities, and navigating to item actions.
 */
public class InventoryScreenController implements Initializable {

    @FXML
    ListView<Map.Entry<Item, Integer>> inventoryList;

    private UserController userController;
    private DBController dbController;

    /**
     * Navigates back to the character screen.
     *
     * @param event the action event triggered by the user
     * @throws IOException if the FXML file cannot be loaded
     */
    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("CharacterScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    /**
     * Initializes the controller by loading the current character's inventory
     * and setting up the list view with item images and quantities.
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

        Character currChar = userController.getCurrentUser().getCurrentCharacter();
        try {
            dbController.getInventory(currChar);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        inventoryList.setItems(FXCollections.observableArrayList(currChar.getInventory().getItems().entrySet()));

        inventoryList.setCellFactory(param -> new ListCell<Map.Entry<Item, Integer>>() {
            private ImageView imageView = new ImageView();

            /**
             * Updates each cell in the inventory list with item data, quantity, and image.
             *
             * @param entry the inventory entry (item and quantity)
             * @param empty whether the cell is empty
             */
            @Override
            protected void updateItem(Map.Entry<Item, Integer> entry, boolean empty) {
                super.updateItem(entry, empty);

                if (empty || entry == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    Item item = entry.getKey();
                    int quantity = entry.getValue();
                    setText(item.getId() + "| " + item.getName() + " | " + quantity);

                    try {
                        String imagePath = "/images/" + item.getId() + ".png";

                        URL imgUrl = getClass().getResource(imagePath);
                        if (imgUrl != null) {
                            Image img = new Image(imgUrl.toExternalForm());
                            imageView.setImage(img);
                            imageView.setFitHeight(32);
                            imageView.setFitWidth(32);
                            imageView.setPreserveRatio(true);

                            setGraphic(imageView);
                        } else {
                            setGraphic(null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        setGraphic(null);
                    }
                }
            }
        });
    }

    /**
     * Handles click events on the inventory list and opens item actions.
     */
    @FXML
    private void onListClick() {
        Item selected = inventoryList.getSelectionModel().getSelectedItem().getKey();
        if (selected != null) {
            handleSelection(selected);
            switchToItemAction(selected);
        }
    }

    /**
     * Prints the selected item to the console.
     *
     * @param item the selected item
     */
    private void handleSelection(Item item) {
        System.out.println("Selected: " + item);
    }

    /**
     * Switches to the item action screen for the selected inventory item.
     *
     * @param selectedItem the selected item
     */
    private void switchToItemAction(Item selectedItem) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromInventory.fxml"));
            Parent root = loader.load();
            ItemActionScreenController controller = loader.getController();
            controller.setItem(selectedItem);
            Stage stage = (Stage) inventoryList.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}