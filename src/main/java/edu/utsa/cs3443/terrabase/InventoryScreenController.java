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

public class InventoryScreenController implements Initializable {

    @FXML
    //ListView<Item> inventoryList;
    ListView<Map.Entry<Item, Integer>> inventoryList;

    private UserController userController;
    private DBController dbController;

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("CharacterScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        //Item item1 = new Item(2, "Dirt Block", 0, 0, 0, 0, 0, 0);
        //Item item2 = new Item(1, "Iron Pickaxe", 1, 0, 0, 0, 0, 0);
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
/*
        inventoryList.setCellFactory(lv -> new ListCell<Map.Entry<Item, Integer>>() {

            private HBox content;
            private Label keyLabel;
            private Label valueLabel;

            {
                keyLabel = new Label();
                valueLabel = new Label();
                content = new HBox(10, keyLabel, valueLabel);
            }
*/
        inventoryList.setItems(FXCollections.observableArrayList(currChar.getInventory().getItems().entrySet()));

        inventoryList.setCellFactory(param -> new ListCell<Map.Entry<Item, Integer>>() {
            private ImageView imageView = new ImageView();

            @Override
            protected void updateItem(Map.Entry<Item, Integer> entry, boolean empty) {
                super.updateItem(entry, empty);

                if (empty || entry == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    Item item = entry.getKey();
                    int quantity = entry.getValue();
                    setText(item.getName() + " - " + quantity);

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

    @FXML
    private void onListClick() {
        Item selected = inventoryList.getSelectionModel().getSelectedItem().getKey();
        if (selected != null) {
            handleSelection(selected);
            switchToItemAction(selected);
        }
    }

    private void handleSelection(Item item) {
        System.out.println("Selected: " + item);
    }

    private void switchToItemAction(Item selectedItem) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromInventory.fxml"));
            Parent root = loader.load();

            // Pass data to next controller
            ItemActionScreenController controller = loader.getController();

            // Use the method above to pass the data
            controller.setItem(selectedItem);

            // Get stage from ListView (no event needed)
            Stage stage = (Stage) inventoryList.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
