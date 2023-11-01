package com.example.stockiu.repository;

import com.example.stockiu.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    @Query("SELECT i FROM Item i WHERE i.id = ?1")
    Optional<Item> getItemById(String id);

    @Query("SELECT i FROM Item i WHERE JSON_EXTRACT(i.data, '$[*].description') LIKE %:description%")
    List<Item> findItemsByDescription(@Param("description") String description);
}
