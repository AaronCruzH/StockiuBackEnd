package com.example.petie.controller;

import com.example.petie.model.Usuario;
import com.example.petie.services.UsersService;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/api")
public class firstController {


    private final UsersService usersService;

    public firstController(UsersService usersService) {
        this.usersService = usersService;
    }


    @ApiOperation(value = "Say Hi!!")

    @GetMapping("/sayHI")
    public String sayHello() {
        return "hello broo";
    }


    @ApiOperation(value = "get users")
    @GetMapping(value = "/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
    public List gerAllUsers() {
//        return (usersService.getAllUsers());
        return null;

    }

    @GetMapping("/usuario/{id}")
    public Usuario getUserById(
            @PathVariable("id") long id
    ) {
//       return usersService.getUserById(id);
        return null;
    }


}
