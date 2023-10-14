package com.example.stockiu.service;

import com.example.stockiu.model.ItemDepartments;

import java.util.List;

public interface ItemDepartmentsService {
    void saveDepartmentBrand(String department, String itemName);

    List<ItemDepartments> fetchItemDepartments();
}
