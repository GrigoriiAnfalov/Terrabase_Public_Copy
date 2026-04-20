package model;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<Item, Integer> items = new HashMap<>();

    public void addItem(Item item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    public void removeItem(Item item, int quantity) {
        if (items.containsKey(item)) {
            int current = items.get(item);
            if (current <= quantity) {
                items.remove(item);
            } else {
                items.put(item, current - quantity);
            }
        }
    }

    public int getQuantity(Item item) {
        return items.getOrDefault(item, 0);
    }

    
}