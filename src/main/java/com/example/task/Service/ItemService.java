package com.example.task.Service;

import com.example.task.Model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class ItemService {

    private final List<Item> items = new ArrayList<>();

    public Item addItem(Item item) {
        items.add(item);
        return item;
    }

    public Item getItemById(int id) {
        return items.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElse(null);
    }


    public List<Item> getAllItems() {
        return items;
    }



    public boolean deleteById(int id) {
        return items.removeIf(item -> item.getId() == id);
    }

    public Item updateItem(int id, Item updatedItem) {
        for (Item item : items) {
            if (item.getId() == id) {
                item.setName(updatedItem.getName());
                item.setDescription(updatedItem.getDescription());
                item.setPrice(updatedItem.getPrice());
                return item;
            }
        }
        return null;
    }
}
