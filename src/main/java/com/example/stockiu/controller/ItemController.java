package com.example.stockiu.controller;

import com.example.stockiu.model.Item;
import com.example.stockiu.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Item")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Item saveItem(@RequestBody Item item){
        return itemService.saveItem(item);
    }

    @GetMapping("/{id}")
    public Item getItem(@PathVariable String id) { return itemService.fetchItem(id); }

    @GetMapping
    public List<Item> getItemByDescription(@RequestParam String description) { return itemService.fetchItemByDescription(description); }

    @PutMapping
    public Item updateItem(@RequestBody Item item) { return itemService.saveItem(item); }

    @DeleteMapping("/{id}")
    public Object deleteItem(@PathVariable Long id) { itemService.deleteItem(id); return "{\"message\":\"OK\"}"; }
}