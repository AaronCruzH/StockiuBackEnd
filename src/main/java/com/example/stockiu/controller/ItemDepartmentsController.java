package com.example.stockiu.controller;

import com.example.stockiu.model.ItemDepartments;
import com.example.stockiu.service.ItemDepartmentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/Departments")
public class ItemDepartmentsController {

    @Autowired
    ItemDepartmentsService itemDepartmentsService;

    @GetMapping
    public List<ItemDepartments> getItemDepartments() {
        return itemDepartmentsService.fetchItemDepartments();
    }
}
