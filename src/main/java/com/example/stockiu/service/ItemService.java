package com.example.stockiu.service;

import com.example.stockiu.model.Item;

public interface ItemService {
    Item saveItem(Item item);

    Item fetchItem(Long id);

    void deleteItem(Long id);
}
