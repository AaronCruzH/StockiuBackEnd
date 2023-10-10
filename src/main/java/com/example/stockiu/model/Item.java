package com.example.stockiu.model;

import jakarta.persistence.*;

@Entity
@Table(name = "item")
public class Item {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(name = "item_package")
    private String itemPackage;

    @Column(name = "measure_unit", nullable = false, length = 10)
    private String measureUnit;

    @Column(name = "amount", nullable = false)
    private Float amount;

    @Column(name = "data", columnDefinition = "json", nullable = false, length = 99)
    private String data;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getItemPackage() {
        return itemPackage;
    }

    public void setItemPackage(String itemPackage) {
        this.itemPackage = itemPackage;
    }

    public String getMeasureUnit() {
        return measureUnit;
    }

    public void setMeasureUnit(String measureUnit) {
        this.measureUnit = measureUnit;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String toJSONString() {
        return "{\"id\":"+this.id+",\"itemPackage\":"+this.itemPackage+",\"measureUnit\":\""+this.measureUnit+"\",\"amount\":"+this.amount+",\"data\":"+this.data+"}";
    }
}