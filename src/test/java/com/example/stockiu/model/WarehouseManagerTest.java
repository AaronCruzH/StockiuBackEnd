package com.example.stockiu.model;

import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WarehouseManagerTest {
    @Test
    @DisplayName("WarehouseManager.toJSONString() Test")
    @Description("Validates if the method returns a String in JSON format with the WarehouseManager attributes.")
    void toJSONStringTest(){
        WarehouseManager warehouseManager = new WarehouseManager();
        warehouseManager.setId("000001");
        warehouseManager.setName("Alfonso Perez Cruz");
        String warehouseManagerJSONString = warehouseManager.toJSONString();
        assertEquals("{\"id\":000001,\"name\":\"Alfonso Perez Cruz\"}", warehouseManagerJSONString);
    }
}
