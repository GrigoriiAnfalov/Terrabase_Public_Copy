package model;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a character's inventory using a map of items and their quantities.
 */
public class Inventory {
    private Map<Item, Integer> items = new HashMap<>();

    private Item currItem = new Item(0, "Empty", 0,0,0,0,0,0);
    private int currItemQuantity = 0;

    /**
     * Adds an item to the inventory with a specified quantity.
     *
     * @param item the item to add
     * @param quantity the quantity of the item
     */
    public void addItem(Item item, int quantity) {
        items.put(item,  quantity);
    }

    /**
     * Returns the quantity of a specific item in the inventory.
     *
     * @param item the item to check
     * @return the quantity of the item, or 0 if not present
     */
    public int getQuantity(Item item) {
        return items.getOrDefault(item, 0);
    }

    /**
     * Returns the full map of items and their quantities.
     *
     * @return map of items to quantities
     */
    public Map<Item, Integer> getItems() {
        return items;
    }

    /**
     * Sets the currently selected item in the inventory and updates its quantity.
     *
     * @param currItem the item to set as currently selected
     */
    public void setCurrItem(Item currItem) {
        this.currItem = currItem;
        currItemQuantity = getQuantity(currItem);
    }

    /**
     * Clears all items from the inventory.
     */
    public void clearInventory(){
        items.clear();
    }
}