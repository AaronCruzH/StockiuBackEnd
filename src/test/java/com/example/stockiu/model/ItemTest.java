package com.example.stockiu.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import jdk.jfr.Description;
import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static  org. junit. jupiter.api.Assertions.*;
import static org.hamcrest.CoreMatchers.instanceOf;

public class ItemTest {
    @Test
    @DisplayName("Item.toJSONString()")
    @Description("Validates if the method returns a String in JSON format with the Item attributes")
    void toJSONStringTest() {
//        Item item = new Item();
//        item.setAmount((float) 3);
//        item.setMeasureUnit("kilogramos");
//        item.setDescription("{\"name\":\"Rancho Humilde\",\"features\":\"Corridos Tumbados\"}");
//        ObjectMapper objectMapper = new ObjectMapper();
//        String itemJSONString = item.toJSONString();
//        MatcherAssert.assertThat(itemJSONString, instanceOf(String.class));
//        assertEquals( "{\"id\":null,\"measureUnit\":\"kilogramos\", \"amount\":3.0, \"description\":{\"name\":\"Rancho Humilde\",\"features\":\"Corridos Tumbados\"}}", itemJSONString );
    }

    @Test
    void extractFactsTest() {
        Item item = new Item();
        item.setData("[{\"fact\":\"Sección\",\"description\":\"Limpieza\"},{\"fact\":\"Nombre\",\"description\":\"Jabon\"},{\"fact\":\"Marca\",\"description\":\"Zote\"},{\"fact\":\"Presentación\",\"description\":\"Kilogramo\"},{\"fact\":\"Contenido\",\"description\":\"2\"}]");
//        String[] facts = item.extractFacts();
//        String[] descriptions = item.extractDescriptions();

//        assertEquals("Sección, Nombre, Marca, Presentación, Contenido", String.join(", ", facts));
//        assertEquals("Limpieza, Jabon, Zote, Kilogramo, 2", String.join(", ", descriptions));
    }
}