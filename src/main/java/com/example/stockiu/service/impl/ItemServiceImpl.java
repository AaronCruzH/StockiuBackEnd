package com.example.stockiu.service.impl;

import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.ItemService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ItemServiceImpl implements ItemService {
    @Autowired
    private ItemRepository itemRepository;

    @Override
    public Item saveItem(Item item) {;
        return itemRepository.save(item);
    }

    @Override
    public Item addDescriptionProperty(long id, String property, Object propertyValue) throws JsonProcessingException {
        Optional<Item> targetItem = itemRepository.findById(id);

        if (targetItem.isPresent()) {
            Item item = targetItem.get();
            JsonNode json = new ObjectMapper().readTree(item.getDescription());

            if (propertyValue instanceof Integer) {
                ((ObjectNode) json).set(property, JsonNodeFactory.instance.numberNode((Integer) propertyValue));
            } else if (propertyValue instanceof String) {
                ((ObjectNode) json).put(property, (String) propertyValue);
            } else {
                throw new IllegalArgumentException("Tipo de dato no válido");
            }

            item.setDescription(json.toString());
            return itemRepository.save(item);
        } else {
            throw new EntityNotFoundException("No se encontró la entidad con el ID especificado");
        }
    }
}
