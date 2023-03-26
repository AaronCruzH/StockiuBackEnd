package com.example.stockiu.model;

import jakarta.persistence.*;

@Entity
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "measure_unit", nullable = false, length = 10)
    private String measureUnit;

    @Column(name = "amount", nullable = false)
    private Integer amount;

    @Column(name = "description", columnDefinition = "json", nullable = false, length = 99)
    private String description;

    public Item(String measureUnit, Integer amount, String description) {
        this.measureUnit = measureUnit;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Item [measure_unit=" + measureUnit
                + ", amount=" + amount + ", description=" + description + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMeasureUnit() {
        return measureUnit;
    }

    public Integer getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}