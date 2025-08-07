package com.example.groceryapp.service;

import com.example.groceryapp.entity.GroceryItem;
import com.example.groceryapp.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GroceryItemService {

    @Autowired
    private GroceryItemRepository repository;

    // Get all items
    public List<GroceryItem> getAllItems() {
        return repository.findAll();
    }

    // Get item by ID
    public Optional<GroceryItem> getItemById(Long id) {
        return repository.findById(id);
    }

    // Save item
    public GroceryItem saveItem(GroceryItem item) {
        return repository.save(item);
    }

    // Delete item
    public void deleteItem(Long id) {
        repository.deleteById(id);
    }
}