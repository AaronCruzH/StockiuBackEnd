package com.example.stockiu.controller;

import com.example.stockiu.model.WarehouseManager;
import com.example.stockiu.service.WarehouseManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/WarehouseManager")
public class WarehouseManagerController {

    @Autowired
    private WarehouseManagerService warehouseManagerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WarehouseManager saveWarehouseManager(@RequestBody WarehouseManager warehouseManager){
        return warehouseManagerService.saveWarehouseManager(warehouseManager);
    }
}
