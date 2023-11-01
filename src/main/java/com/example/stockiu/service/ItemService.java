package com.example.stockiu.service;

import com.example.stockiu.model.Item;

import java.util.List;

public interface ItemService {
    Item saveItem(Item item);

    Item fetchItem(String id);

    List<Item> fetchItemByDescription(String description);

    void deleteItem(Long id);
}
