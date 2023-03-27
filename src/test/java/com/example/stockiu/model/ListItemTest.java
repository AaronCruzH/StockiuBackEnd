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
        listItem.setAmount((float) .033);
        assertEquals(1, listItem.getId());
        assertEquals("0.033", String.valueOf(listItem.getAmount()));

        ListItem listItem1 = new ListItem();
        listItem1.setId(1);
        listItem1.setAmount((float) 1);
        assertEquals(1, listItem.getId());
        assertEquals("1.0", String.valueOf(listItem1.getAmount()));
    }
}