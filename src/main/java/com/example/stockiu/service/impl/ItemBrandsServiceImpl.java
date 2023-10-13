package com.example.stockiu.service.impl;

import com.example.stockiu.model.ItemBrands;
import com.example.stockiu.repository.ItemBrandsRepository;
import com.example.stockiu.service.ItemBrandsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ItemBrandsServiceImpl implements ItemBrandsService {

    @Autowired
    ItemBrandsRepository itemBrandsRepository;

    @Override
    public void saveItemBrand(String itemName, String brand) {

        Optional<ItemBrands> optionalItemBrands = itemBrandsRepository.findByItemName(itemName);
        if ( optionalItemBrands.isPresent() ) {
            ItemBrands itemBrands = optionalItemBrands.get();
            String itemIds = itemBrands.getBrands();
            if ( !itemIds.contains("\"" + brand + "\"") ) {
                itemIds = itemIds.substring(0, itemIds.length() -1);
                itemIds += ", \"" + brand + "\"]";
                itemBrands.setBrands(itemIds);
            }
        } else {
            itemBrandsRepository.save(new ItemBrands(itemName, "[\"" + brand + "\"]"));
        }

    }

}
