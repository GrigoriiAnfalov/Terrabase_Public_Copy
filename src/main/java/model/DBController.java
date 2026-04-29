package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;

public class DBController {
    private static DBController instance;
    private String dbUrl;
    private Connection conn = null;

    private DBController() {
        dbUrl = "jdbc:sqlite:" + System.getProperty("user.dir") + "/database/data.sqlite";
        try {
            conn = DriverManager.getConnection(dbUrl);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static DBController getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBController();
        }
        return instance;
    }

    public void getUsers(ArrayList<User> arr) throws SQLException {
        //ArrayList<User> arr = new ArrayList<>();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM user");
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            //System.out.println("ID: " + rs.getString("username") + ", Password: " + rs.getString("password"));
            arr.add(new User(rs.getString("username"), rs.getString("password")));
        }
    }

    public Item getItem(int id) throws SQLException {
        String statement = "SELECT * from item WHERE item_id = '" + id + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        Item item = null;
        while (rs.next()) {
            item = new Item(rs.getInt("item_id"), rs.getString("Name"), rs.getInt("item_rarity"), rs.getInt("droppable"), rs.getInt("craftable"), rs.getInt("lootbag"), rs.getInt("quest_reward"), rs.getInt("plunder"));
        }
        return item;
    }

    public void getCharacters(ArrayList<Character> arr, User user) throws SQLException {
        String statement;
        if(user.getUsername().equals("admin")){
            statement = "SELECT * FROM character";
        }else{
            statement = "SELECT * FROM character WHERE username = '" + user.getUsername() + "';";
        }

        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        arr.clear();
        while (rs.next()) {
            Character character = new Character(rs.getInt("character_id"), rs.getString("username"), rs.getString("character_name"), rs.getInt("character_difficulty"), rs.getInt("copper_coins"), rs.getInt("silver_coins"), rs.getInt("gold_coins"), rs.getInt("platinum_coins"));
            arr.add(character);
        }
    }


    public void getInventory(Character character) throws SQLException {
        String statement = "select ib.item_id, ib.item_quantity from inventory_bridge ib Join inventory i ON i.inventory_id = ib.inventory_id WHERE i.character_id='" + character.getCharacter_id() + "';";

        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        Inventory inventory = character.getInventory();
        inventory.clearInventory();
        while (rs.next()) {
            //System.out.println(rs.getInt("item_id") + ", " + rs.getInt("item_quantity"));
            inventory.addItem(getItem(rs.getInt("item_id")), rs.getInt("item_quantity"));
        }
        //System.out.println(inventory.getItems().size());
        int itemsLeft = inventory.getItems().size();
        for(int i = 0; i < 50 - itemsLeft; i++){
            inventory.addItem(getItem(0), 0);
        }
        //System.out.println(inventory.getItems().size());
    }

    private int getInventoryID(Character character) throws SQLException {
        String statement = "SELECT i.inventory_id from inventory i Join character c ON i.character_id = c.character_id WHERE c.character_id='" + character.getCharacter_id() + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        int inventoryID = -1;
        while (rs.next()) {
            inventoryID = rs.getInt("inventory_id");
        }
        return inventoryID;
    }

    public void addUser(String username, String password) throws SQLException {
        String statement = "INSERT INTO user VALUES ('" + username + "', '" + password + "');";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    public void deleteItem(Character character, int id) throws SQLException {
        int invID = getInventoryID(character);
        String statement = "DELETE from inventory_bridge WHERE inventory_id='" + invID + "' AND item_id='" + id + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    public void insertItem(Character character, int id, int quantity) throws SQLException {
        int invID = getInventoryID(character);
        String statement = "INSERT INTO inventory_bridge VALUES ('" + id + "', '" + invID + "', '" + quantity + "');";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    public void getEquipment(Character character) throws SQLException {
        String statement = "select * from equipment WHERE character_id='" + character.getCharacter_id() + "';";

        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        Equipment equipment = character.getEquipment();
        while (rs.next()) {
            equipment.addItems(getItem(rs.getInt("head_item_id")), getItem(rs.getInt("chest_item_id")), getItem(rs.getInt("legs_item_id")),getItem(rs.getInt("accessory1_id")),getItem(rs.getInt("accessory2_id")),getItem(rs.getInt("accessory3_id")),getItem(rs.getInt("accessory4_id")),getItem(rs.getInt("accessory5_id")));
        }
    }

    public void deleteEquipment(Character character) throws SQLException {
        String statement = "DELETE from equipment WHERE character_id='" + character.getCharacter_id() + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    public void updateEquipment(Character character) throws SQLException {
        ArrayList<Item> items = character.getEquipment().getItems();
        String idk = "";
        idk += "'";
        idk += character.getCharacter_id();
        idk += "',";
        idk += "'";
        idk += character.getCharacter_id();
        idk += "',";

        for(int i = 0; i < 7; i++){
            idk += "'";
            idk += items.get(i).getId();
            idk += "',";
        }

        idk += "'";
        idk += items.get(7).getId();
        idk += "'";
        //System.out.println(idk);
        String statement = "INSERT INTO equipment VALUES (" + idk + ");";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }
}
