package com.example.petie.controller;

import com.example.petie.dto.WebServiceResponse;
import com.example.petie.model.Usuario;
import com.example.petie.services.getUsersImpl;
import io.swagger.annotations.ApiOperation;
import jakarta.persistence.Id;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.tokens.Token;

import java.util.Collections;
import java.util.List;

//@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class Controller {


    private getUsersImpl getUsersImpl;

    @ApiOperation(value = "Say Hi!!")

    @GetMapping("/sayHI")
    public String sayHello() {
        return "hello broo";
    }


    @ApiOperation(value= "get users")
    @GetMapping(value = "/usuario/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    public List gerAllUsers(@RequestParam(required = false) Long Id) {
        return (getUsersImpl.getAllUsers(Id));

    }
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> getUserById(@PathVariable("id") long id) {

        return null;
    }


}
