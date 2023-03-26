package com.example.stockiu.service.impl;

import com.example.stockiu.model.WarehouseManager;
import com.example.stockiu.repository.WarehouseManagerRepository;
import com.example.stockiu.service.WarehouseManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WarehouseManagerServiceImpl implements WarehouseManagerService {
    @Autowired
    WarehouseManagerRepository warehouseManagerRepository;

    @Override
    public WarehouseManager saveWarehouseManager(WarehouseManager warehouseManager) {
        return warehouseManagerRepository.save(warehouseManager);
    }
}
