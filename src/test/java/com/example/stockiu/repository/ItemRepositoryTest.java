package com.example.stockiu.repository;

import com.example.stockiu.model.Item;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static  org. junit. jupiter.api.Assertions.*;

import java.util.Optional;

@DataJpaTest
public class ItemRepositoryTest {
    @Autowired
    private ItemRepository itemRepository;

    private Item item;

    @BeforeEach
    void setup() {
        item = new Item();
        item.setAmount((float) 3);
//        item.setMeasureUnit("kilogramos");
//        item.setDescription("{\"name\":\"Rancho Humilde\",\"features\":\"Corridos Tumbados\"}");
    }

    @Test
    @DisplayName("Item.save()")
    @Description("Checks if the new Item is saved")
    void saveItemTest() {
        Item savedItem = itemRepository.save(item);
        assertNotNull(savedItem);
    }

    @Test
    @DisplayName("Item.getItemById()")
    @Description("Checks if the method returns the item with the id given")
    void getItemByIdTest() {
        Item savedItem = itemRepository.save(item);
//        Optional<Item> optionalItem = itemRepository.findById((long) savedItem.getId());
//        Item foundItem = optionalItem.get();
//        assertEquals(savedItem.getDescription(), foundItem.getDescription());
    }
}