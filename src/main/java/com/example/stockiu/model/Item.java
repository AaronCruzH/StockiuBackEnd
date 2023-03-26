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

    public void setMeasureUnit(String measureUnit) {
        this.measureUnit = measureUnit;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String toJSONString() {
        return "{\"id\":"+this.id+",\"measureUnit\":\""+this.measureUnit+"\", \"amount\":"+this.amount+", \"description\":"+this.description+"}";
    }
}