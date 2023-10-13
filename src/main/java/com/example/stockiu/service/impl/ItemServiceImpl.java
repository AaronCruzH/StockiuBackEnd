package com.example.stockiu.service.impl;

import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.BrandItemsService;
import com.example.stockiu.service.ItemDepartmentsService;
import com.example.stockiu.service.ItemBrandsService;
import com.example.stockiu.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {
    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ItemDepartmentsService itemDepartmentsService;

    @Autowired
    private ItemBrandsService itemBrandsService;

    @Autowired
    private BrandItemsService brandItemsService;

    @Override
    public Item saveItem(Item item) {

        List<String> itemFacts = item.extractFacts();
        List<String> itemDescriptions = item.extractDescriptions();

        String department = itemDescriptions.get(itemFacts.indexOf("Sección"));
        String itemName = itemDescriptions.get(itemFacts.indexOf("Nombre"));
        String brand = itemDescriptions.get(itemFacts.indexOf("Marca"));

        itemDepartmentsService.saveDepartmentBrand(department, itemName);
        itemBrandsService.saveItemBrand(itemName, brand);
        brandItemsService.saveBrandItems( brand, item.getId(), itemName, itemDescriptions.get(itemFacts.indexOf("Contenido")) + " " + itemDescriptions.get(itemFacts.indexOf("Presentación")) );

        return itemRepository.save(item);
    }

    @Override
    public Item fetchItem(Long id) {
        return (itemRepository.findById(id)).get();
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
