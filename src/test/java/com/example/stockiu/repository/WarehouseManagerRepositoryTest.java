package com.example.stockiu.repository;

import com.example.stockiu.model.WarehouseManager;
import jdk.jfr.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class WarehouseManagerRepositoryTest {
    @Autowired
    private WarehouseManagerRepository warehouseManagerRepository;

    private WarehouseManager warehouseManager;

    @BeforeEach
    void setup() {
        warehouseManager = new WarehouseManager();
        warehouseManager.setId("000001");
        warehouseManager.setName("Alfonso Perez Cruz");
    }

    @Test
    @DisplayName("WarehouseManagerRepository.save(WarehouseManager) Test")
    @Description("Validates if the repository saves a warehouse manager")
    void saveTest() {
        WarehouseManager savedWarehouseManager = warehouseManagerRepository.save(warehouseManager);
        assertNotNull(savedWarehouseManager);
        assertEquals(warehouseManager.getId(), savedWarehouseManager.getId());
        assertEquals(warehouseManager.getName(), savedWarehouseManager.getName());
    }
}
