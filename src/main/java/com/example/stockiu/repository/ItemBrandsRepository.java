package com.example.stockiu.repository;

import com.example.stockiu.model.ItemBrands;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ItemBrandsRepository extends JpaRepository<ItemBrands, Long> {

    @Query("SELECT i FROM ItemBrands i WHERE i.itemName = ?1")
    Optional<ItemBrands> findByItemName(String itemName);

}
