package com.example.stockiu.service.impl;

import com.example.stockiu.model.BrandItems;
import com.example.stockiu.repository.BrandItemsRepository;
import com.example.stockiu.service.BrandItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BrandItemsServiceImpl implements BrandItemsService {

    @Autowired
    BrandItemsRepository brandItemsRepository;

    @Override
    public void saveBrandItems(String brand, String itemId, String itemPackage) {

        Optional<BrandItems> optionalBrandItems = brandItemsRepository.findByBrand(brand);
        if ( optionalBrandItems.isPresent() ) {
            BrandItems brandItems = optionalBrandItems.get();
            String itemIds = brandItems.getItemIds();
            if ( !itemIds.contains("\"itemId\":\"" + itemId + "\"") ) {
                itemIds = itemIds.substring(0, itemIds.length() -1);
                itemIds += ", {\"itemId\":\"" + itemId + "\",\"itemPackage\":\"" + itemPackage + "\"}]";
                brandItems.setItemIds(itemIds);
            }
        } else {
            brandItemsRepository.save(new BrandItems(brand, "[{\"itemId\":\"" + itemId + "\",\"itemPackage\":\"" + itemPackage + "\"}]"));
        }

    }

}
