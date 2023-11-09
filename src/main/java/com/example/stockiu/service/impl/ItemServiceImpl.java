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
import java.util.Optional;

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
        item.setAmount(0);
        Optional<Item> optionalItem = itemRepository.getItemById(item.getId());
        if (optionalItem.isPresent()) return new Item();

        List<String> itemFacts = item.extractFacts();
        List<String> itemDescriptions = item.extractDescriptions();

        String department = itemDescriptions.get(itemFacts.indexOf("department"));
        String itemName = itemDescriptions.get(itemFacts.indexOf("name"));
        String brand = itemDescriptions.get(itemFacts.indexOf("brand"));

        itemDepartmentsService.saveDepartmentBrand(department, itemName);
        itemBrandsService.saveItemBrand(itemName, brand);
        brandItemsService.saveBrandItems( brand, itemName, item.getId(), itemDescriptions.get(itemFacts.indexOf("packageAmount")) + " " + itemDescriptions.get(itemFacts.indexOf("packageUnit")) );

        return itemRepository.save(item);
    }

    @Override
    public Item fetchItem(String id) {
        Optional<Item> optionalItem = itemRepository.getItemById(id);
        if (optionalItem.isEmpty()) return null;
        return optionalItem.get();
    }

    @Override
    public List<Item> fetchItemByDescription(String description) {
        return itemRepository.findItemsByDescription(description);
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
