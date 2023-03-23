package com.example.stockiu.model;

import jdk.jfr.Description;
import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static  org. junit. jupiter.api.Assertions.*;
import static org.hamcrest.CoreMatchers.instanceOf;

public class ItemTest {
    @Test
    @DisplayName("toString()")
    @Description("toString method returns a String with the Item attributes")
    void testItem() {
        Item item = new Item("kg", 3, "[{\"nombre\":\"Puro Rancho Humilde\"}]");
        MatcherAssert.assertThat(item.toString(), instanceOf(String.class));
        assertEquals( "Item [measure_unit=kg, amount=3, description=[{\"nombre\":\"Puro Rancho Humilde\"}]]", item.toString() );
    }
}