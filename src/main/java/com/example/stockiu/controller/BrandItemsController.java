package com.example.stockiu.controller;

import com.example.stockiu.model.BrandItems;
import com.example.stockiu.service.BrandItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
    
import java.util.List;

@RestController
@RequestMapping("/api/Brands")
public class BrandItemsController {

    @Autowired
    BrandItemsService brandItemsService;

    @GetMapping("/{itemName}")
    public List<BrandItems> getBrandItems(@PathVariable String itemName) {
        return brandItemsService.fetchBrandItemsByItemName(itemName);
    }
}
