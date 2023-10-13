package com.example.stockiu.repository;

import com.example.stockiu.model.BrandItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BrandItemsRepository extends JpaRepository<BrandItems, Long> {

    @Query("SELECT b FROM BrandItems b WHERE b.brand = ?1")
    Optional<BrandItems> findByBrand(String brand);
}
