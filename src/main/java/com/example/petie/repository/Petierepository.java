
package com.example.petie.repository;


import com.example.petie.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface Petierepository extends JpaRepository <Usuario,Long> {


}


