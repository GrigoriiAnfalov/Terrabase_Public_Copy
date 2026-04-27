package model;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<Item, Integer> items = new HashMap<>();

    private Item currItem = new Item(0, "Empty", 0,0,0,0,0,0);
    private int currItemQuantity = 0;

    public void addItem(Item item, int quantity) {
        items.put(item,  quantity);
    }

    public void removeItem(Item item, int quantity) {
        if (items.containsKey(item)) {
            int current = items.get(item);
            items.remove(item);
        }
    }

    public int getQuantity(Item item) {
        return items.getOrDefault(item, 0);
    }

    public Map<Item, Integer> getItems() {
        return items;
    }

    public Item getCurrItem() {
        return currItem;
    }

    public void setCurrItem(Item currItem) {
        this.currItem = currItem;
        currItemQuantity = getQuantity(currItem);
    }

    public void clearInventory(){
        items.clear();
    }
}