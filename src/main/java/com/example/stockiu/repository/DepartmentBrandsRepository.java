package com.example.stockiu.repository;

import com.example.stockiu.model.DepartmentBrands;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface DepartmentBrandsRepository extends JpaRepository<DepartmentBrands, Long> {

    @Query("SELECT d FROM DepartmentBrands d WHERE d.departmentName = ?1")
    Optional<DepartmentBrands> findByDepartmentName(String departmentName);

}
