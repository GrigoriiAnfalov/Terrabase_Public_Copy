package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;

/**
 * Controller class responsible for all database operations in the Terrabase application.
 * Handles user management, character data, inventory, equipment, items, and appearance data
 * using an SQLite database connection.
 */
public class DBController {

    private static DBController instance;
    private String dbUrl;
    private Connection conn = null;

    /**
     * Private constructor that initializes the database connection.
     * Establishes a connection to the SQLite database file.
     */
    private DBController() {
        dbUrl = "jdbc:sqlite:" + System.getProperty("user.dir") + "/database/data.sqlite";
        try {
            conn = DriverManager.getConnection(dbUrl);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Returns the singleton instance of DBController.
     *
     * @return the DBController instance
     * @throws SQLException if the database connection cannot be established
     */
    public static DBController getInstance() throws SQLException {
        if (instance == null) {
            instance = new DBController();
        }
        return instance;
    }

    /**
     * Retrieves all users from the database and stores them in the provided list.
     *
     * @param arr the list to populate with User objects
     * @throws SQLException if a database error occurs
     */
    public void getUsers(ArrayList<User> arr) throws SQLException {
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM user");
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            arr.add(new User(rs.getString("username"), rs.getString("password")));
        }
    }

    /**
     * Retrieves a single item from the database by its ID.
     *
     * @param id the item ID
     * @return the Item object, or null if not found
     * @throws SQLException if a database error occurs
     */
    public Item getItem(int id) throws SQLException {
        String statement = "SELECT * from item WHERE item_id = '" + id + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        Item item = null;
        while (rs.next()) {
            item = new Item(rs.getInt("item_id"), rs.getString("Name"), rs.getInt("item_rarity"),
                    rs.getInt("droppable"), rs.getInt("craftable"), rs.getInt("lootbag"),
                    rs.getInt("quest_reward"), rs.getInt("plunder"));
        }
        return item;
    }

    /**
     * Retrieves all characters belonging to a user (or all characters for admin).
     *
     * @param arr the list to populate with Character objects
     * @param user the user whose characters are being retrieved
     * @throws SQLException if a database error occurs
     */
    public void getCharacters(ArrayList<Character> arr, User user) throws SQLException {
        String statement;
        if(user.getUsername().equals("admin")){
            statement = "SELECT * FROM character";
        } else {
            statement = "SELECT * FROM character WHERE username = '" + user.getUsername() + "';";
        }

        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        arr.clear();
        while (rs.next()) {
            Character character = new Character(rs.getInt("character_id"), rs.getString("username"),
                    rs.getString("character_name"), rs.getInt("character_difficulty"),
                    rs.getInt("copper_coins"), rs.getInt("silver_coins"),
                    rs.getInt("gold_coins"), rs.getInt("platinum_coins"));
            arr.add(character);
        }
    }

    /**
     * Loads a character's inventory from the database into the Character object.
     *
     * @param character the character whose inventory is being loaded
     * @throws SQLException if a database error occurs
     */
    public void getInventory(Character character) throws SQLException {
        String statement = "select ib.item_id, ib.item_quantity from inventory_bridge ib Join inventory i ON i.inventory_id = ib.inventory_id WHERE i.character_id='" + character.getCharacter_id() + "';";

        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        Inventory inventory = character.getInventory();
        inventory.clearInventory();

        while (rs.next()) {
            inventory.addItem(getItem(rs.getInt("item_id")), rs.getInt("item_quantity"));
        }

        int itemsLeft = inventory.getItems().size();
        for(int i = 0; i < 50 - itemsLeft; i++){
            inventory.addItem(getItem(0), 0);
        }
    }

    /**
     * Retrieves the inventory ID for a given character.
     *
     * @param character the character
     * @return the inventory ID
     * @throws SQLException if a database error occurs
     */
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

    /**
     * Adds a new user to the database.
     *
     * @param username the username
     * @param password the password
     * @throws SQLException if a database error occurs
     */
    public void addUser(String username, String password) throws SQLException {
        String statement = "INSERT INTO user VALUES ('" + username + "', '" + password + "');";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Deletes an item from a character's inventory.
     *
     * @param character the character
     * @param id the item ID
     * @throws SQLException if a database error occurs
     */
    public void deleteItem(Character character, int id) throws SQLException {
        int invID = getInventoryID(character);
        String statement = "DELETE from inventory_bridge WHERE inventory_id='" + invID + "' AND item_id='" + id + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Inserts an item into a character's inventory.
     *
     * @param character the character
     * @param id the item ID
     * @param quantity the quantity of the item
     * @throws SQLException if a database error occurs
     */
    public void insertItem(Character character, int id, int quantity) throws SQLException {
        int invID = getInventoryID(character);
        String statement = "INSERT INTO inventory_bridge VALUES ('" + id + "', '" + invID + "', '" + quantity + "');";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Loads a character's equipment from the database.
     *
     * @param character the character
     * @throws SQLException if a database error occurs
     */
    public void getEquipment(Character character) throws SQLException {
        String statement = "select * from equipment WHERE character_id='" + character.getCharacter_id() + "';";

        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        Equipment equipment = character.getEquipment();
        while (rs.next()) {
            equipment.addItems(getItem(rs.getInt("head_item_id")), getItem(rs.getInt("chest_item_id")),
                    getItem(rs.getInt("legs_item_id")), getItem(rs.getInt("accessory1_id")),
                    getItem(rs.getInt("accessory2_id")), getItem(rs.getInt("accessory3_id")),
                    getItem(rs.getInt("accessory4_id")), getItem(rs.getInt("accessory5_id")));
        }
    }

    /**
     * Deletes a character's equipment record from the database.
     *
     * @param character the character
     * @throws SQLException if a database error occurs
     */
    public void deleteEquipment(Character character) throws SQLException {
        String statement = "DELETE from equipment WHERE character_id='" + character.getCharacter_id() + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Updates a character's equipment in the database.
     *
     * @param character the character
     * @throws SQLException if a database error occurs
     */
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
        String statement = "INSERT INTO equipment VALUES (" + idk + ");";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Returns the next available character ID.
     *
     * @return the next character ID
     * @throws SQLException if a database error occurs
     */
    public int getNextCharacterId() throws SQLException {
        String statement = "select character_id from character ORDER BY CAST(character_id AS INTEGER) DESC Limit 1;";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        int inventoryID = -1;
        while (rs.next()) {
            inventoryID = rs.getInt("character_id");
        }
        return inventoryID + 1;
    }

    /**
     * Creates a new character and associated inventory, appearance, and equipment records.
     *
     * @throws SQLException if a database error occurs
     */
    public void createNewCharacter(String username, String name, int difficulty, int hairId, String hairHex,
                                   String eyeHex, int outfitId, String shirtHex, String underHex,
                                   String pantsHex, String bootsHex) throws SQLException {
        int nextId = getNextCharacterId();
        String statement = "INSERT INTO character VALUES ('" + nextId + "', '" + username + "', '" + name + "', '" + difficulty + "', '0', '0', '0', '0');";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
        createNewInventory(nextId);
        createNewAppearance(nextId, hairId, hairHex, eyeHex, outfitId, shirtHex, underHex, pantsHex, bootsHex);
        createNewEquipment(nextId);
    }

    /**
     * Creates a new inventory record for a character.
     *
     * @param id the character ID
     * @throws SQLException if a database error occurs
     */
    public void createNewInventory(int id) throws SQLException {
        String statement = "INSERT INTO inventory VALUES('" + id + "', '" + id + "')";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Creates a new appearance record for a character.
     *
     * @param id the character ID
     * @throws SQLException if a database error occurs
     */
    public void createNewAppearance(int id, int hairId, String hairHex, String eyeHex, int outfitId,
                                    String shirtHex, String underHex, String pantsHex, String bootsHex) throws SQLException {
        String statement = String.format("INSERT INTO appearance VALUES('%d', '%d', '%d', '%s', '%s', '%d', '%s', '%s', '%s', '%s')",
                id, id, hairId, hairHex, eyeHex, outfitId, shirtHex, underHex, pantsHex, bootsHex);
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Creates a new equipment record for a character.
     *
     * @param id the character ID
     * @throws SQLException if a database error occurs
     */
    public void createNewEquipment(int id) throws SQLException {
        String statement = String.format("INSERT INTO equipment VALUES('%d', '%d', '0', '0', '0', '0', '0', '0', '0', '0')", id, id);
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Deletes a character and all related database records.
     *
     * @param character the character to delete
     * @throws SQLException if a database error occurs
     */
    public void deleteCharacter(Character character) throws SQLException {
        String statement = "delete from appearance WHERE character_id='" + character.getCharacter_id() + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();

        statement = "delete from equipment WHERE character_id='" + character.getCharacter_id() + "';";
        pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();

        statement = "delete from inventory_bridge WHERE inventory_id='" + getInventoryID(character) + "';";
        pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();

        statement = "delete from character WHERE character_id='" + character.getCharacter_id() + "';";
        pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();

        statement = "delete from inventory WHERE character_id='" + character.getCharacter_id() + "';";
        pstmt = conn.prepareStatement(statement);
        pstmt.executeUpdate();
    }

    /**
     * Retrieves appearance data for a character.
     *
     * @param character the character
     * @return list of appearance attributes
     * @throws SQLException if a database error occurs
     */
    public ArrayList<String> getAppearance(Character character) throws SQLException {
        String statement = "select * from appearance WHERE character_id='" + character.getCharacter_id() + "';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        ArrayList<String> look = new ArrayList<>();

        while(rs.next()) {
            look.add(rs.getString("outfit_id"));
            look.add(rs.getString("hair_id"));
            look.add(rs.getString("hair_color_hex"));
            look.add(rs.getString("eye_color_hex"));
            look.add(rs.getString("shirt_color_hex"));
            look.add(rs.getString("undershirt_color_hex"));
            look.add(rs.getString("pants_color_hex"));
            look.add(rs.getString("boots_color_hex"));
        }

        return look;
    }

    /**
     * Retrieves the rarity name for an item rarity ID.
     *
     * @param rar the rarity ID
     * @return the rarity name
     * @throws SQLException if a database error occurs
     */
    public String getRarity(int rar) throws SQLException {
        String statement = "select item_rarity_name from item_rarity WHERE iditem_rarity='" + rar + "' LIMIT 1;";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();

        String rarity = "";
        while(rs.next()){
            rarity = rs.getString("item_rarity_name");
        }
        return rarity;
    }

    /**
     * Retrieves a paginated list of items from the database.
     *
     * @param arr list to populate with items
     * @param size number of items to retrieve
     * @param offset starting index
     * @throws SQLException if a database error occurs
     */
    public void getXItems(ArrayList<Item> arr, int size, int offset) throws SQLException {
        String statement = "SELECT * from item limit '"+size+"' OFFSET '"+offset+"';";
        PreparedStatement pstmt = conn.prepareStatement(statement);
        ResultSet rs = pstmt.executeQuery();
        arr.clear();
        while (rs.next()) {
            arr.add(new Item(rs.getInt("item_id"), rs.getString("Name"), rs.getInt("item_rarity"),
                    rs.getInt("droppable"), rs.getInt("craftable"),
                    rs.getInt("lootbag"), rs.getInt("quest_reward"), rs.getInt("plunder")));
        }
    }
}