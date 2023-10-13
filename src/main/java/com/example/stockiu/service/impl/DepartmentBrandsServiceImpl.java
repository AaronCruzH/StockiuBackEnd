package com.example.stockiu.service.impl;

import com.example.stockiu.model.DepartmentBrands;
import com.example.stockiu.repository.DepartmentBrandsRepository;
import com.example.stockiu.service.DepartmentBrandsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DepartmentBrandsServiceImpl implements DepartmentBrandsService {

    @Autowired
    DepartmentBrandsRepository departmentBrandsRepository;

    @Override
    public void saveDepartmentBrand(String department, String itemName) {

        Optional<DepartmentBrands> optionalDepartmentBrands = departmentBrandsRepository.findByDepartmentName(department);
        if ( optionalDepartmentBrands.isPresent() ) {
            DepartmentBrands departmentBrands = optionalDepartmentBrands.get();
            String itemNames = departmentBrands.getItemNames();
            if ( !itemNames.contains("\"" + itemName + "\"") ) {
                itemNames = itemNames.substring(0, itemNames.length() -1);
                itemNames += ", \"" + itemName + "\"]";
                departmentBrands.setItemNames(itemNames);
            }
        } else {
            departmentBrandsRepository.save(new DepartmentBrands(department, "[\"" + itemName + "\"]"));
        }

    }

}
