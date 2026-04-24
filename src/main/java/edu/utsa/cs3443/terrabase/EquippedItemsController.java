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

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EquippedItemsController implements Initializable {
    @FXML
    ListView<String> itemsList;

    @FXML
    private void goBack(ActionEvent event) throws IOException {
        Parent newRoot = FXMLLoader.load(getClass().getResource("CharacterScreen.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(newRoot);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        String[] items = {"Head Slot", "Chest Slot", "Legs Slot", "Accessory 1", "Accessory 2", "Accessory 3", "Accessory 4", "Accessory 5"};
        itemsList.setItems(FXCollections.observableArrayList(items));
    }

    @FXML
    private void onListClick() {
        String selected = itemsList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            handleSelection(selected);
            switchToItemAction(selected);
        }
    }

    private void handleSelection(String item) {
        System.out.println("Selected: " + item);
    }

    private void switchToItemAction(String selectedCharacter) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ItemActionScreenFromEquipment.fxml"));
            Parent root = loader.load();

            // Pass data to next controller
            ItemActionScreenController controller = loader.getController();

            // Get stage from ListView (no event needed)
            Stage stage = (Stage) itemsList.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
