package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Equipment {
    private ArrayList<Item> items = new ArrayList<>();

    public Equipment(){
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

    public void setItems(ArrayList<Item> items){
        items.clear();
        this.items = items;
        for(int i = 0; i < 8; i++){
            System.out.println(items.get(i).getId());
        }
    }
}
