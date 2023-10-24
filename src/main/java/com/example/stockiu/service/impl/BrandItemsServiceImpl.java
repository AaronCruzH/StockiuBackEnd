package com.example.stockiu.service.impl;

import com.example.stockiu.model.BrandItems;
import com.example.stockiu.repository.BrandItemsRepository;
import com.example.stockiu.service.BrandItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BrandItemsServiceImpl implements BrandItemsService {

    @Autowired
    BrandItemsRepository brandItemsRepository;

    @Override
    public void saveBrandItems(String brand, String itemId, String itemName, String itemPackage, Integer amount) {
        Optional<BrandItems> optionalBrandItems = brandItemsRepository.findByBrandAndItemName(brand, itemName);
        if ( optionalBrandItems.isPresent() ) {
            BrandItems brandItems = optionalBrandItems.get();
            String itemIds = brandItems.getItemInfo();
            if ( !itemIds.contains("\"itemId\": \"" + itemId + "\"") ) {
                itemIds = itemIds.substring(0, itemIds.length() -1);
                itemIds += ", {\"itemId\":\"" + itemId + "\",\"amount\":" + amount + ",\"itemPackage\":\"" + itemPackage + "\"}]";
                brandItems.setItemInfo(itemIds);
            }
        } else {
            brandItemsRepository.save(new BrandItems(brand, itemName, "[{\"itemId\":\"" + itemId + "\",\"amount\":" + amount + ",\"itemPackage\":\"" + itemPackage + "\"}]"));
        }
    }

    @Override
    public List<BrandItems> fetchBrandItemsByItemName(String itemName) {
        return brandItemsRepository.findAllByItemName(itemName);
    }

    @Override
    public String increaseItemAmount(String itemBrand, String itemName, String itemId, Integer amount) {
        Optional<BrandItems> optionalBrandItems = brandItemsRepository.findByBrandAndItemName(itemBrand, itemName);
        if (optionalBrandItems.isPresent()) {
            BrandItems brandItems = optionalBrandItems.get();
            String[] splittedString = brandItems.getItemInfo().split((", \"itemId\": \"1\""));
            String finalString = "";
            for (String str: splittedString) {
                finalString += str;
                System.out.println(str);
            }
            return finalString;
        }
        return "";
    }

}
