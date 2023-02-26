
package com.example.petie.repository;


import com.example.petie.model.Pet;
import com.example.petie.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetieRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByName(String name);
}


