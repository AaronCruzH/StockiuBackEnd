package com.example.stockiu.controller;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.model.DelegationDate;
import com.example.stockiu.service.DelegationDateService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/DelegationDate")
public class DelegationDateController {
    @Autowired
    private DelegationDateService delegationDateService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Object saveArrivalDate(@RequestBody DelegationDate delegationDate) throws JsonProcessingException {
        return objectMapper.readValue(delegationDateService.saveArrivalDate(delegationDate).toJSONString(), new TypeReference<Object>(){});
    }
}
