package com.example.stockiu.repository;

import com.example.stockiu.model.Item;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static  org. junit. jupiter.api.Assertions.*;
import org.springframework.test.annotation.Rollback;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ItemRepositoryTest {
    @Autowired
    private ItemRepository itemRepository;

    @Test
    @DisplayName("Item.save()")
    @Description("Checks if the new Item is saved")
    @Rollback(value = false)
    void saveItemTest() {
        Item item1 = new Item("kg", 3, "[{\"nombre\":\"Puro Rancho Humilde\"}]");
        Item savedItem = itemRepository.save(item1);
        assertNotNull(savedItem);
    }
}