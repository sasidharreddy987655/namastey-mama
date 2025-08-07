package com.example.groceryapp.controller;

import com.example.groceryapp.entity.GroceryItem;
import com.example.groceryapp.service.GroceryItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/items")
public class GroceryItemController {

    @Autowired
    private GroceryItemService service;

    // Get all items
    @GetMapping
    public List<GroceryItem> getAllItems() {
        return service.getAllItems();
    }

    // Get item by ID
    @GetMapping("/{id}")
    public ResponseEntity<GroceryItem> getItemById(@PathVariable Long id) {
        Optional<GroceryItem> item = service.getItemById(id);
        return item.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // Save new item
    @PostMapping
    public GroceryItem addItem(@RequestBody GroceryItem item) {
        return service.saveItem(item);
    }

    // Update existing item
    @PutMapping("/{id}")
    public ResponseEntity<GroceryItem> updateItem(@PathVariable Long id, @RequestBody GroceryItem updatedItem) {
        Optional<GroceryItem> existing = service.getItemById(id);
        if (existing.isPresent()) {
            GroceryItem item = existing.get();
            item.setName(updatedItem.getName());
            item.setQuantity(updatedItem.getQuantity());
            item.setPrice(updatedItem.getPrice());
            return ResponseEntity.ok(service.saveItem(item));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}