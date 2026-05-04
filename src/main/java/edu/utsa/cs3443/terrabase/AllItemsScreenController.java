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
import model.Character;
import model.DBController;
import model.Item;
import model.UserController;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;
import java.util.ResourceBundle;

/**
 * Controller class for displaying and navigating through all items.
 * Handles loading items from the database and displaying them in a list view with images.
 */
public class AllItemsScreenController implements Initializable {

    @FXML
    ListView<Item> itemsList;

    private UserController userController;
    private DBController dbController;
    private int offset = 0;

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
     * Initializes the controller by setting up controllers, loading items,
     * and configuring the list view cell factory.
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

        loadItems(offset);

        itemsList.setCellFactory(param -> new ListCell<Item>() {
            private ImageView imageView = new ImageView();

            /**
             * Updates each cell in the list view with item data and an optional image.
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
    }

    /**
     * Loads a subset of items from the database based on the current offset.
     *
     * @param offset the starting index for loading items
     */
    private void loadItems(int offset) {
        ArrayList<Item> items = new ArrayList<>();

        try {
            dbController.getXItems(items, 100, offset);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        itemsList.setItems(FXCollections.observableArrayList(items));
    }

    /**
     * Loads the next page of items.
     */
    @FXML
    private void nextPage() {
        offset += 100;
        loadItems(offset);
    }

    /**
     * Loads the previous page of items.
     */
    @FXML
    private void prevPage() {
        offset = Math.max(0, offset - 100);
        loadItems(offset);
    }
}