package com.example.stockiu.service;

import com.example.stockiu.model.Item;
import com.fasterxml.jackson.core.JsonProcessingException;

public interface ItemService {
    Item saveItem(Item item);

    Item addDescriptionProperty(long id, String property, Object propertyValue) throws JsonProcessingException;
}
