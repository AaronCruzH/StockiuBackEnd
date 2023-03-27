package com.example.stockiu.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArrivalDateTest {
    @Test
    @DisplayName("Setup ArrivalDate Test")
    @Description("Validates that the setItems method converts from List to String, and that this String is concatenated in the toJSONString method")
    public void testSerializationDeserialization() throws JsonProcessingException {
        ListItem item1 = new ListItem();
        item1.setId(1);
        item1.setAmount((float) 3);

        ListItem item2 = new ListItem();
        item2.setId(2);
        item2.setAmount((float) 3);

        List<ListItem> items = Arrays.asList(item1, item2);

        LocalDateTime localDateTime = LocalDateTime.now();

        ArrivalDate arrivalDate = new ArrivalDate();
        arrivalDate.setDate(localDateTime);
        arrivalDate.setWarehouseManagerId("000001");
        arrivalDate.setItems(items);

        ObjectMapper objectMapper = new ObjectMapper();

        String expectedJSONString = "{\"date\":\"" + localDateTime + "\",\"items\":" + objectMapper.writeValueAsString(items) + ",\"warehouseManagerId\":\"000001\"}";

        assertEquals(expectedJSONString, arrivalDate.toJSONString());
    }
}
