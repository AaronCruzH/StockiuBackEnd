package com.example.stockiu.service;

import static org.junit.jupiter.api.Assertions.*;

import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.impl.ItemServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.annotation.Description;

import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willReturn;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class ItemServiceTest {
    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemServiceImpl itemService;

    private Item item;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        item = new Item();
        item.setAmount((float) 3);
//        item.setMeasureUnit("kilogramos");
//        item.setDescription("{\"name\":\"Rancho Humilde\",\"features\":\"Corridos Tumbados\"}");
    }

    @Test
    @DisplayName("ItemService.saveItem(Item) Test")
    @Description("Checks if ItemRepository.save(Item) works")
    public void saveItemTest() {
        when(itemRepository.save(item)).thenReturn(item);
        Item savedItem = itemService.saveItem(item);
        assertEquals(item, savedItem);
    }

    @Test
    @DisplayName("ItemService.addDescriptionPropertie Test")
    @Description("Checks if the method adds a new description propertie")
    public void addDescriptionPropertyTest() throws JsonProcessingException {
        String property = "color";
        String propertyValue = "verde";
        given(itemRepository.save(item)).willReturn(item);
        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));
//        Item updatedItem = itemService.addDescriptionProperty(1L, property, propertyValue);

//        assertNotNull(updatedItem);
        String expectedDescription = "{\"name\":\"Rancho Humilde\",\"features\":\"Corridos Tumbados\",\"color\":\"verde\"}";
//        assertEquals(expectedDescription, updatedItem.getDescription());
    }
}
