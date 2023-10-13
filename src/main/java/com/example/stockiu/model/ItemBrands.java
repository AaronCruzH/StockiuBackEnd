package com.example.stockiu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "item_brands")
public class ItemBrands {

    @Id
    private String itemName;

    @Column(name = "brands", columnDefinition = "json")
    private String brands;

    public ItemBrands(String itemName, String brands) {
        this.itemName = itemName;
        this.brands = brands;
    }

    public ItemBrands() {

    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getBrands() {
        return brands;
    }

    public void setBrands(String brands) {
        this.brands = brands;
    }
}
