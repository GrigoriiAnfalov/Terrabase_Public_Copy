package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Equipment {
    private ArrayList<String> itemNames = new ArrayList<>();
    private ArrayList<Item> items = new ArrayList<>();

    public Equipment(){
        itemNames.add("Head Slot");
        itemNames.add("Chest Slot");
        itemNames.add("Legs Slot");
        itemNames.add("Accessory 1");
        itemNames.add("Accessory 2");
        itemNames.add("Accessory 3");
        itemNames.add("Accessory 4");
        itemNames.add("Accessory 5");
    }

    public void addItems(Item h, Item c, Item l, Item a1, Item a2, Item a3, Item a4, Item a5){
        items.clear();
        items.add(h);
        items.add(c);
        items.add(l);
        items.add(a1);
        items.add(a2);
        items.add(a3);
        items.add(a4);
        items.add(a5);
    }

    public ArrayList<Item> getItems(){
        return items;
    }

    public ArrayList<String> getItemNames(){
        return itemNames;
    }

    public void setItems(ArrayList<Item> items){
        items.clear();
        this.items = items;
        for(int i = 0; i < 8; i++){
            System.out.println(items.get(i).getId());
        }
    }
}
