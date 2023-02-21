package com.example.petie.controller;

import com.example.petie.model.Usuario;
import com.example.petie.services.getUsersImpl;
import io.swagger.annotations.ApiOperation;
import jakarta.persistence.Id;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.tokens.Token;

import java.util.Collections;
import java.util.List;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class Controller {

    private getUsersImpl getUsersImpl;

    @ApiOperation(value = "Saves or Update applications to the systems")

    @GetMapping("/sayHI")
    public String sayHello() {
        return "hello bro";
    }


    //@ApiOperation(Value= "get users")
   /* @GetMapping("/usuario" / {ID})
    public WebServiceResponse gerAllUsers(@RequestParam(required = false) Long Id) {
        return (getUsersImpl.getAllUsers(Id));

    }
*/
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> getUserById(@PathVariable("id") long id) {

        return null;
    }


}
