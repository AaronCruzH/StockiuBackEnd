package com.example.petie.controller;


import com.example.petie.model.Pet;
import com.example.petie.repository.PetieRepository;
import com.example.petie.services.UsersService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class firstController {
   @Autowired
    PetieRepository petieRepository;

    @ApiOperation(value = "Say Hi!!")

    @GetMapping("/sayHI")
    public String sayHello() {
        return "hello broo";
    }

    @GetMapping("/pet/{id}")
    public ResponseEntity<Pet> getPetById(@PathVariable("id") long id) {
        Optional<Pet> usuarioData = petieRepository.findById((Long) id);

        if (usuarioData.isPresent()) {
            return new ResponseEntity<>(usuarioData.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }



    @GetMapping("/allPets")
    public ResponseEntity<List<Pet>> getAllPets(@RequestParam(required = false) String name) {
        try {
            List<Pet> pets = new ArrayList<Pet>();

            if (name == null)
                petieRepository.findAll().forEach(pets::add);
            else
                petieRepository.findByName(name).forEach(pets::add);

            if (pets.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(pets, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
