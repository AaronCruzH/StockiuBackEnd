package com.example.stockiu.repository;

import com.example.stockiu.model.ItemDepartments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ItemDepartmentsRepository extends JpaRepository<ItemDepartments, Long> {

    @Query("SELECT d FROM ItemDepartments d WHERE d.departmentName = ?1")
    Optional<ItemDepartments> findByDepartmentName(String departmentName);

}
