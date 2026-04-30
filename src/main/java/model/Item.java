package model;

public class Item {
    private int id;
    private String name;
    private int rarity;
    private int droppable;
    private int craftable;
    private int lootbag;
    private int quest;
    private int plunder;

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

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRarity() {
        return rarity;
    }

    public int getDroppable() {
        return droppable;
    }

    public int getCraftable() {
        return craftable;
    }

    public int getLootbag() {
        return lootbag;
    }

    public int getQuest() {
        return quest;
    }

    public int getPlunder() {
        return plunder;
    }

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
