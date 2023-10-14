package com.example.stockiu.service.impl;

import com.example.stockiu.model.ItemDepartments;
import com.example.stockiu.repository.ItemDepartmentsRepository;
import com.example.stockiu.service.ItemDepartmentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemDepartmentsServiceImpl implements ItemDepartmentsService {

    @Autowired
    ItemDepartmentsRepository itemDepartmentsRepository;

    @Override
    public void saveDepartmentBrand(String department, String itemName) {

        Optional<ItemDepartments> optionalDepartmentBrands = itemDepartmentsRepository.findByDepartmentName(department);
        if ( optionalDepartmentBrands.isPresent() ) {
            ItemDepartments itemDepartments = optionalDepartmentBrands.get();
            String itemNames = itemDepartments.getItemNames();
            if ( !itemNames.contains("\"" + itemName + "\"") ) {
                itemNames = itemNames.substring(0, itemNames.length() -1);
                itemNames += ", \"" + itemName + "\"]";
                itemDepartments.setItemNames(itemNames);
            }
        } else {
            itemDepartmentsRepository.save(new ItemDepartments(department, "[\"" + itemName + "\"]"));
        }

    }

    @Override
    public List<ItemDepartments> fetchItemDepartments() {
        return itemDepartmentsRepository.findAll();
    }

}
