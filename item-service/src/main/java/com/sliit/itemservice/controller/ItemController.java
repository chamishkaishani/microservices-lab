package com.sliit.itemservice.controller;

import com.sliit.itemservice.model.Item;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();
    private int idCounter = 1;

    // Initialize with some sample data
    public ItemController() {
        items.add(new Item(idCounter++, "Book"));
        items.add(new Item(idCounter++, "Laptop"));
        items.add(new Item(idCounter++, "Phone"));
    }

    @GetMapping
    public List<Item> getItems() {
        return items;
    }

    @PostMapping
    public ResponseEntity<Item> addItem(@RequestBody Item item) {
        item.setId(idCounter++);
        items.add(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItem(@PathVariable int id) {
        return items.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
