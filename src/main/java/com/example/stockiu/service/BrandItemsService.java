package com.example.stockiu.service;

import com.example.stockiu.model.BrandItems;

import java.util.List;

public interface BrandItemsService {
    void saveBrandItems(String brand, String itemId, String itemName, String itemPackage);

    List<BrandItems> fetchBrandItemsByItemName(String itemName);
}
