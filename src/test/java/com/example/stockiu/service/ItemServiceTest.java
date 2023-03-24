package com.example.stockiu.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.BDDMockito.given;

import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.impl.ItemServiceImpl;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;

@ExtendWith(MockitoExtension.class)
public class ItemServiceTest {
    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemServiceImpl itemService;

    private Item item;

    @BeforeEach
    void setup() {
        item = new Item("kg", 3, "Fierro");
    }

    @Test
    @DisplayName("ItemService.saveItem(Item) Test")
    @Description("Checks if the create services works")
    void testSaveItem() {

        given(itemRepository.save(item)).willReturn(item);

        Item savedItem = itemService.saveItem(item);

        assertNotNull(savedItem);
    }
}
