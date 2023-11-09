package com.example.stockiu.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.persistence.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

@Entity
@Table(name = "arrival_date")
public class ArrivalDate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @CreatedDate
    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "items", columnDefinition = "json", nullable = false)
    private String items;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "warehouse_manager_id", referencedColumnName = "id")
    private WarehouseManager warehouseManager;

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getItems() {
        return this.items;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public WarehouseManager getWarehouseManager() {
        return warehouseManager;
    }

    public void setWarehouseManager(WarehouseManager warehouseManager) {
        this.warehouseManager = warehouseManager;
    }

    public String toJSONString() {
        return "{\"date\":\"" + this.date + "\",\"items\":" + this.items + ",\"warehouseManagerId\":\""+warehouseManager.getId()+"\"}";
    }
}