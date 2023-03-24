package com.example.stockiu.repository;

import com.example.stockiu.model.Item;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static  org. junit. jupiter.api.Assertions.*;
import org.hamcrest.MatcherAssert;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@DataJpaTest
//@SpringBootTest
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ItemRepositoryTest {
    @Autowired
    private ItemRepository itemRepository;

    @Test
    @DisplayName("Item.save()")
    @Description("Checks if the new Item is saved")
    @Rollback(value = false)
    void saveItemTest() {
        Item item1 = new Item("l", 3, "[{\"nombre\":\"Puro Rancho Humilde\"}]");
        Item savedItem = itemRepository.save(item1);
        assertNotNull(savedItem);
    }
}