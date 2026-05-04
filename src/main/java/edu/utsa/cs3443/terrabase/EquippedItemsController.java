package edu.utsa.cs3443.terrabase;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import model.DBController;
import model.Item;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

/**
 * Controller class for displaying and managing equipped items.
 * Handles loading the player's equipped items and navigating to item actions.
 */
public class EquippedItemsController implements Initializable {

    @FXML
    ListView<Item> itemsList;

    private DBController dbController;
    private UserController userController;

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
     * Initializes the controller by loading equipped items and setting up the list view.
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

        ArrayList<Item> items = new ArrayList<>();

        try {
            dbController.getEquipment(userController.getCurrentUser().getCurrentCharacter());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        items = userController.getCurrentUser().getCurrentCharacter().getEquipment().getItems();

        itemsList.setItems(FXCollections.observableArrayList(items));

        itemsList.setCellFactory(param -> new ListCell<Item>() {
            private ImageView imageView = new ImageView();

            /**
             * Updates each cell in the list view with item information and image.
             *
             * @param item the item to display
             * @param empty whether the cell is empty
             */
            @Override
            protected void updateItem(Item item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {

                    try {
                        setText(item.getId() + " | " + item.getName() + " | " + dbController.getRarity(item.getRarity()) + item.getObtainment());
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }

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

        //itemsList.setItems(FXCollections.observableArrayList(items1));
    }

    /**
     * Handles item selection from the list view and navigates to item actions.
     */
    @FXML
    private void onListClick() {
        Item selected = itemsList.getSelectionModel().getSelectedItem();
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
     * Switches to the item action screen for the selected equipped item.
     *
     * @param selectedCharacter the selected item
     */
    private void switchToItemAction(Item selectedCharacter) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromEquipment.fxml"));
            Parent root = loader.load();

            // Pass data to next controller
            ItemActionScreenController controller = loader.getController();
            controller.setItem(selectedCharacter);
            // Get stage from ListView (no event needed)
            Stage stage = (Stage) itemsList.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}