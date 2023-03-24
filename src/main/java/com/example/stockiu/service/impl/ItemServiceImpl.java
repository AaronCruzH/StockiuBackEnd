package com.example.stockiu.service.impl;

import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public Item saveItem(Item item) {;
        return itemRepository.save(item);
    }
}
