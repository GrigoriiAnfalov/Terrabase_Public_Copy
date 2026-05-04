package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a character's equipped items.
 * Stores a fixed set of equipment slots such as armor and accessories.
 */
public class Equipment {

    private ArrayList<Item> items = new ArrayList<>();

    /**
     * Constructs an empty Equipment object.
     */
    public Equipment(){
    }

    /**
     * Sets all equipment slots at once and replaces existing items.
     * Order: head, chest, legs, accessory1, accessory2, accessory3, accessory4, accessory5.
     *
     * @param h head item
     * @param c chest item
     * @param l legs item
     * @param a1 accessory slot 1
     * @param a2 accessory slot 2
     * @param a3 accessory slot 3
     * @param a4 accessory slot 4
     * @param a5 accessory slot 5
     */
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

    /**
     * Returns the list of equipped items.
     *
     * @return list of items in equipment slots
     */
    public ArrayList<Item> getItems(){
        return items;
    }
}