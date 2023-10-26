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
    public void saveBrandItems(String brand, String itemName, String itemId, String itemPackage) {
        Optional<BrandItems> optionalBrandItems = brandItemsRepository.findByBrandAndItemName(brand, itemName);
        if ( optionalBrandItems.isPresent() ) {
//            Optional<Item> optionalItem = itemS
            BrandItems brandItems = optionalBrandItems.get();
            String itemInfo = brandItems.getItemInfo();
            brandItems.setItemInfo(itemInfoSerializer(itemInfo, itemId, itemPackage));
        } else {
            brandItemsRepository.save(new BrandItems(brand, itemName, "[{\"itemId\":\"" + itemId + "\",\"amount\":0" + ",\"itemPackage\":\"" + itemPackage + "\"}]"));
        }
    }

    @Override
    public List<BrandItems> fetchBrandItemsByItemName(String itemName) {
        return brandItemsRepository.findAllByItemName(itemName);
    }

    @Override
    public Optional<BrandItems> fetchBrandItemsByBrandAndName(String itemBrand, String itemName) {
        return brandItemsRepository.findByBrandAndItemName(itemBrand, itemName);
    }

    private String itemInfoSerializer(String itemInfo, String itemId, String itemPackage) {
        if (itemInfo.equals("[]")) return "[{\"itemId\":\"" + itemId + "\",\"amount\":0" + ",\"itemPackage\":\"" + itemPackage + "\"}]";
        if ( itemInfo.contains("\"itemId\": \"" + itemId + "\"") ) return itemInfo;
        itemInfo = itemInfo.substring(0, itemInfo.length() -1);
        itemInfo += ", {\"itemId\":\"" + itemId + "\",\"amount\":0" + ",\"itemPackage\":\"" + itemPackage + "\"}]";
        return itemInfo;
    }
}
