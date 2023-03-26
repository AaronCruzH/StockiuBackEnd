package com.example.stockiu.model;

import jakarta.persistence.*;

@Entity
@Table(name = "warehouse_manager")
public class WarehouseManager {
    @Id
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toJSONString(){
        return "{\"id\":"+this.id+",\"name\":\""+this.name+"\"}";
    }
}
