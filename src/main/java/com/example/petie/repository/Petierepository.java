
package com.example.petie.repository;


import com.example.petie.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Petierepository extends JpaRepository <Usuario,Long> {

}


