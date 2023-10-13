package com.example.stockiu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "brands")
public class BrandItems {

    @Id
    private String brand;

    @Column(name = "item_ids", columnDefinition = "json")
    private String itemIds;

    public BrandItems(String brand, String itemIds) {
        this.brand = brand;
        this.itemIds = itemIds;
    }

    public BrandItems() {

    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getItemIds() {
        return itemIds;
    }

    public void setItemIds(String itemIds) {
        this.itemIds = itemIds;
    }
}
