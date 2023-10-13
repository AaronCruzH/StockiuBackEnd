package com.example.stockiu.model;

import jakarta.persistence.*;

@Entity
@Table(name = "brand_items")
public class BrandItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "brand")
    private String brand;

    @Column(name = "item_name")
    private String itemName;

    @Column(name = "item_info", columnDefinition = "json")
    private String itemInfo;

    public BrandItems(String brand, String itemName, String itemInfo) {
        this.brand = brand;
        this.itemName = itemName;
        this.itemInfo = itemInfo;
    }

    public BrandItems() {

    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemInfo() {
        return itemInfo;
    }

    public void setItemInfo(String itemIds) {
        this.itemInfo = itemIds;
    }
}
