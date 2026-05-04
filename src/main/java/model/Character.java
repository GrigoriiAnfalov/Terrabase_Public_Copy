package model;

/**
 * Represents a game character belonging to a user.
 * Stores character identity, progression data, currency, inventory, and equipment.
 */
public class Character {

    private int character_id;
    private String username;
    private String name;
    private int difficulty;
    private int copper_coins;
    private int silver_coins;
    private int gold_coins;
    private int platinum_coins;

    private Inventory inventory = null;
    private Equipment equipment = null;

    /**
     * Constructs a Character with the specified attributes and initializes
     * inventory and equipment objects.
     *
     * @param character_id the unique character ID
     * @param username the owner of the character
     * @param name the character name
     * @param difficulty the selected difficulty level
     * @param copper_coins amount of copper coins
     * @param silver_coins amount of silver coins
     * @param gold_coins amount of gold coins
     * @param platinum_coins amount of platinum coins
     */
    public Character(int character_id, String username, String name, int difficulty, int copper_coins, int silver_coins, int gold_coins, int platinum_coins) {
        this.character_id = character_id;
        this.username = username;
        this.name = name;
        this.difficulty = difficulty;
        this.copper_coins = copper_coins;
        this.silver_coins = silver_coins;
        this.gold_coins = gold_coins;
        this.platinum_coins = platinum_coins;
        inventory = new Inventory();
        equipment = new Equipment();
    }

    /**
     * Returns the character ID.
     *
     * @return the character ID
     */
    public int getCharacter_id() {
        return character_id;
    }

    /**
     * Sets the character ID.
     *
     * @param character_id the character ID to set
     */
    public void setCharacter_id(int character_id) {
        this.character_id = character_id;
    }

    /**
     * Returns the username associated with this character.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username associated with this character.
     *
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Returns the character name.
     *
     * @return the character name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the character name.
     *
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the difficulty level of the character.
     *
     * @return the difficulty level
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the difficulty level of the character.
     *
     * @param difficulty the difficulty level to set
     */
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Returns the number of copper coins.
     *
     * @return copper coins
     */
    public int getCopper_coins() {
        return copper_coins;
    }

    /**
     * Sets the number of copper coins.
     *
     * @param copper_coins the copper coins value to set
     */
    public void setCopper_coins(int copper_coins) {
        this.copper_coins = copper_coins;
    }

    /**
     * Returns the number of silver coins.
     *
     * @return silver coins
     */
    public int getSilver_coins() {
        return silver_coins;
    }

    /**
     * Sets the number of silver coins.
     *
     * @param silver_coins the silver coins value to set
     */
    public void setSilver_coins(int silver_coins) {
        this.silver_coins = silver_coins;
    }

    /**
     * Returns the number of gold coins.
     *
     * @return gold coins
     */
    public int getGold_coins() {
        return gold_coins;
    }

    /**
     * Sets the number of gold coins.
     *
     * @param gold_coins the gold coins value to set
     */
    public void setGold_coins(int gold_coins) {
        this.gold_coins = gold_coins;
    }

    /**
     * Returns the number of platinum coins.
     *
     * @return platinum coins
     */
    public int getPlatinum_coins() {
        return platinum_coins;
    }

    /**
     * Sets the number of platinum coins.
     *
     * @param platinum_coins the platinum coins value to set
     */
    public void setPlatinum_coins(int platinum_coins) {
        this.platinum_coins = platinum_coins;
    }

    /**
     * Returns the character's inventory.
     *
     * @return the inventory object
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Sets the character's inventory.
     *
     * @param inventory the inventory to assign
     */
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    /**
     * Sets the character's equipment.
     *
     * @param equipment the equipment to assign
     */
    public void setEquipment(Equipment equipment){
        this.equipment = equipment;
    }

    /**
     * Returns the character's equipment.
     *
     * @return the equipment object
     */
    public Equipment getEquipment(){
        return equipment;
    }

    /**
     * Returns a formatted string summary of the character.
     *
     * @return a string representation of the character
     */
    @Override
    public String toString(){
        String summary = "";
        summary += username;
        summary += " | ";
        summary += character_id;
        summary += " | ";
        summary += name;
        summary += " | ";
        summary += "difficulty";
        summary += ": ";
        summary += difficulty;
        summary += " | ";
        return summary;
    }
}