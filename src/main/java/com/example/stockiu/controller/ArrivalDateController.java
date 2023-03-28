package com.example.stockiu.controller;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.service.ArrivalDateService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ArrivalDate")
public class ArrivalDateController {
    @Autowired
    private ArrivalDateService arrivalDateService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Object saveArrivalDate(@RequestBody ArrivalDate arrivalDate) throws JsonProcessingException {
        return objectMapper.readValue(arrivalDateService.saveArrivalDate(arrivalDate).toJSONString(), new TypeReference<Object>(){});
    }
}
