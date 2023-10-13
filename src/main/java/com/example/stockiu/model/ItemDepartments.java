package com.example.stockiu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "item_departments")
public class ItemDepartments {

    @Id
    private String departmentName;

    @Column(name = "item_names", columnDefinition = "json")
    private String itemNames;

    public ItemDepartments(String departmentName, String itemNames) {
        this.departmentName = departmentName;
        this.itemNames = itemNames;
    }

    public ItemDepartments() {

    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getItemNames() {
        return itemNames;
    }

    public void setItemNames(String itemNames) {
        this.itemNames = itemNames;
    }
}
