package model;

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

    public int getCharacter_id() {
        return character_id;
    }

    public void setCharacter_id(int character_id) {
        this.character_id = character_id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public int getCopper_coins() {
        return copper_coins;
    }

    public void setCopper_coins(int copper_coins) {
        this.copper_coins = copper_coins;
    }

    public int getSilver_coins() {
        return silver_coins;
    }

    public void setSilver_coins(int silver_coins) {
        this.silver_coins = silver_coins;
    }

    public int getGold_coins() {
        return gold_coins;
    }

    public void setGold_coins(int gold_coins) {
        this.gold_coins = gold_coins;
    }

    public int getPlatinum_coins() {
        return platinum_coins;
    }

    public void setPlatinum_coins(int platinum_coins) {
        this.platinum_coins = platinum_coins;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public void setEquipment(Equipment equipment){
        this.equipment = equipment;
    }

    public Equipment getEquipment(){
        return equipment;
    }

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
