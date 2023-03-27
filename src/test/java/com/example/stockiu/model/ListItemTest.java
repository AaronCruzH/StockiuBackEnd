package com.example.stockiu.model;

import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListItemTest {
    @Test
    @DisplayName("Setup ListItem Test")
    @Description("Validates that ListItem attributes are the same")
    void setupListTest() {
        ListItem listItem = new ListItem();
        listItem.setId(1);
        listItem.setAmount(.033);
        assertEquals(1, listItem.getId());
        assertEquals(.033, listItem.getAmount());
    }
}