package com.example.task.Controller;

import com.example.task.Model.Item;
import com.example.task.Service.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody Item item) {

        if (item.getName() == null || item.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Item name is required");
        }

        if (item.getPrice() <= 0) {
            return ResponseEntity.badRequest().body("Price must be greater than 0");
        }

        return ResponseEntity.ok(service.addItem(item));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getItem(@PathVariable int id) {
        Item item = service.getItemById(id);

        if (item == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(item);
    }
    @GetMapping
    public List<Item> getAllItems() {
        return service.getAllItems();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItemById(@PathVariable int id) {
        boolean deleted = service.deleteById(id);

        if (!deleted) {
            return ResponseEntity.ok("Item Does not Exist");
        }

        return ResponseEntity.ok("Item deleted successfully");
    }


    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable int id, @RequestBody Item updatedItem) {

        if (updatedItem.getName() == null || updatedItem.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Item item = service.updateItem(id, updatedItem);

        if (item == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(item);
    }
}

