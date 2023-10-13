package com.example.stockiu.repository;

import com.example.stockiu.model.ArrivalDate;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class ArrivalDateRepositoryTest {
    @Autowired
    private ArrivalDateRepository arrivalDateRepository;

    private ArrivalDate arrivalDate;

    @Test
    @DisplayName("ArrivalDateRepository.save Test")
    @Description("Validates if the ArrivalDate is saved")
    void saveTest () throws JsonProcessingException {
        arrivalDate = new ArrivalDate();
        arrivalDate.setDate(LocalDateTime.now());
        arrivalDate.setItems("[{\"id\":3,\"amount\":3.333}]");
//        arrivalDate.setWarehouseManagerId("000001");
        ArrivalDate savedArrivalDate = arrivalDateRepository.save(arrivalDate);

        ObjectMapper objectMapper = new ObjectMapper();
        assertEquals("{\"date\":\""+arrivalDate.getDate()+"\",\"items\":[{\"id\":3,\"amount\":3.333}],\"warehouseManagerId\":\"000001\"}", savedArrivalDate.toJSONString());
    }
}
