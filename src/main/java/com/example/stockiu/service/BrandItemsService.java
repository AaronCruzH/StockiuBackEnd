package com.example.stockiu.service;

import com.example.stockiu.model.BrandItems;

import java.util.List;

public interface BrandItemsService {
    void saveBrandItems(String brand, String itemId, String itemName, String itemPackage, Integer amount);

    List<BrandItems> fetchBrandItemsByItemName(String itemName);

    String increaseItemAmount(String itemBrand, String itemName, String itemId, Integer amount);
}
