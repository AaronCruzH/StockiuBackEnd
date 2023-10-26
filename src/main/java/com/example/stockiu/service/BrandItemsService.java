package com.example.stockiu.service;

import com.example.stockiu.model.BrandItems;

import java.util.List;
import java.util.Optional;

public interface BrandItemsService {
    void saveBrandItems(String brand, String itemId, String itemName, String itemPackage);

    List<BrandItems> fetchBrandItemsByItemName(String itemName);

    Optional<BrandItems> fetchBrandItemsByBrandAndName(String itemBrand, String itemName);
}
