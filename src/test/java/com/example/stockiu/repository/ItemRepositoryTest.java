package com.example.stockiu.repository;

import com.example.stockiu.model.Item;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static  org. junit. jupiter.api.Assertions.*;
import org.springframework.test.annotation.Rollback;

import java.util.Optional;

@DataJpaTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.AUTO_CONFIGURED)
public class ItemRepositoryTest {
    @Autowired
    private ItemRepository itemRepository;

    private Item item;

    @BeforeEach
    void setup() {
        item = new Item("kilogramos", 9, "[{\"nombre\":\"Puro Rancho Humilde\"}]");
    }

    @Test
    @DisplayName("Item.save()")
    @Description("Checks if the new Item is saved")
    //@Rollback(value = false)
    void saveItemTest() {
        //Item item1 = new Item("kg", 3, "[{\"nombre\":\"Puro Rancho Humilde\"}]");
        Item savedItem = itemRepository.save(item);
        assertNotNull(savedItem);
    }

    @Test
    @DisplayName("Item.getItemById()")
    @Description("Checks if the method returns the item with the id given")
    //@Rollback(value = false)
    void getItemByIdTest() {
        Item savedItem = itemRepository.save(item);
        Optional<Item> optionalItem = itemRepository.findById((long) savedItem.getId());
        Item foundItem = optionalItem.get();
        assertEquals(savedItem.getDescription(), foundItem.getDescription());
    }
}