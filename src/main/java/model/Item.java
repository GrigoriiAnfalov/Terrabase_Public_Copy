package model;

/**
 * Represents an item in the game with its metadata and acquisition methods.
 */
public class Item {
    private int id;
    private String name;
    private int rarity;
    private int droppable;
    private int craftable;
    private int lootbag;
    private int quest;
    private int plunder;

    /**
     * Constructs an Item with all properties defined.
     *
     * @param id item identifier
     * @param name item name
     * @param rarity item rarity level
     * @param droppable whether the item can be dropped (1 = yes, 0 = no)
     * @param craftable whether the item is craftable (1 = yes, 0 = no)
     * @param lootbag whether the item comes from loot bags (1 = yes, 0 = no)
     * @param quest whether the item is obtained from quests (1 = yes, 0 = no)
     * @param plunder whether the item is obtained from world plunder (1 = yes, 0 = no)
     */
    public Item (int id, String name, int rarity, int droppable, int craftable, int lootbag, int quest, int plunder){
        this.id = id;
        this.name = name;
        this.rarity = rarity;
        this.droppable = droppable;
        this.craftable = craftable;
        this.lootbag = lootbag;
        this.quest = quest;
        this. plunder = plunder;
    }

    /**
     * Returns the item ID.
     *
     * @return item id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the item name.
     *
     * @return item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the rarity level of the item.
     *
     * @return rarity value
     */
    public int getRarity() {
        return rarity;
    }

    /**
     * Returns whether the item is droppable.
     *
     * @return 1 if droppable, otherwise 0
     */
    public int getDroppable() {
        return droppable;
    }

    /**
     * Returns whether the item is craftable.
     *
     * @return 1 if craftable, otherwise 0
     */
    public int getCraftable() {
        return craftable;
    }

    /**
     * Returns whether the item can be obtained from loot bags.
     *
     * @return 1 if from loot bags, otherwise 0
     */
    public int getLootbag() {
        return lootbag;
    }

    /**
     * Returns whether the item is obtained from quests.
     *
     * @return 1 if from quests, otherwise 0
     */
    public int getQuest() {
        return quest;
    }

    /**
     * Returns whether the item is obtained from world plunder.
     *
     * @return 1 if from plunder, otherwise 0
     */
    public int getPlunder() {
        return plunder;
    }

    /**
     * Builds a formatted string describing how the item can be obtained.
     *
     * @return formatted obtainment description
     */
    public String getObtainment(){
        String idk = " |";
        if(droppable == 1){
            idk += " Droppable |";
        }
        if(craftable == 1){
            idk += " Craftable |";
        }
        if(lootbag == 1){
            idk += " From Lootbags |";
        }
        if(quest == 1){
            idk += " From Quests |";
        }
        if(plunder == 1){
            idk += " From World |";
        }

        return idk;
    }

}