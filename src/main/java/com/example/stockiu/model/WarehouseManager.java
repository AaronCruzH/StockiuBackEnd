package com.example.stockiu.model;

import jakarta.persistence.*;

@Entity
@Table(name = "warehouse_manager")
public class WarehouseManager {
    @Id
    @Column(length = 6)
    private String id;

    @Column(name = "name", nullable = false)
    private String name;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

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
