package com.example.stockiu.service;

import com.example.stockiu.model.WarehouseManager;
import com.example.stockiu.repository.WarehouseManagerRepository;
import com.example.stockiu.service.impl.WarehouseManagerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
public class WarehouseServiceTest {
    @Mock
    WarehouseManagerRepository warehouseManagerRepository;
    @InjectMocks
    private WarehouseManagerServiceImpl warehouseManagerService;
    private WarehouseManager warehouseManager;
    @BeforeEach
    void setup() {
        warehouseManager = new WarehouseManager();
        warehouseManager.setId("000001");
        warehouseManager.setName("Alfonso Perez Cruz");
    }

    @Test
    @DisplayName("WarehouseManagerService.saveWarehouseManager Test")
    void saveWarehouseManagerTest() {
        given(warehouseManagerRepository.save(warehouseManager)).willReturn(warehouseManager);
        WarehouseManager savedWarehouseManager = warehouseManagerService.saveWarehouseManager(warehouseManager);
        assertNotNull(savedWarehouseManager);
        assertEquals(warehouseManager, savedWarehouseManager);
    }
}
