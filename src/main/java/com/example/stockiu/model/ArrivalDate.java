package com.example.stockiu.model;

import com.example.stockiu.model.Item;
import com.example.stockiu.model.WarehouseManager;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.persistence.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

@Entity
@Table(name = "arrival_date")
public class ArrivalDate {

    @Id
    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "items", columnDefinition = "json", nullable = false)
    private String items;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_manager_id", referencedColumnName = "id")
    private WarehouseManager warehouseManager;

    @Column(name = "warehouse_manager_id", insertable = false, updatable = false)
    private String warehouseManagerId;

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public List<ListItem> getItems() {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(this.items, new TypeReference<List<ListItem>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Unable to deserialize items", e);
        }
    }

    public void setItems(List<ListItem> items) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            this.items = objectMapper.writeValueAsString(items);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Unable to serialize items", e);
        }
    }

    public String getWarehouseManagerId() {
        return warehouseManagerId;
    }

    public void setWarehouseManagerId(String warehouseManagerId) {
        this.warehouseManagerId = warehouseManagerId;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public String toJSONString() {
        return "{\"date\":\"" + this.date + "\",\"items\":" + this.items + ",\"warehouseManagerId\":\""+this.warehouseManagerId+"\"}";
    }
}