package com.example.stockiu.controller;

import com.example.stockiu.model.WarehouseManager;
import com.example.stockiu.service.ItemService;
import com.example.stockiu.service.WarehouseManagerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jdk.jfr.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class WarehouseManagerControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private WarehouseManagerService warehouseManagerService;
    @MockBean
    private ItemService itemService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Create WarehouseManager API Endpoint Test")
    @Description("Validates whether a new warehouse manager is created")
    void saveWarehouseManagerTest() throws Exception {
        WarehouseManager warehouseManager = new WarehouseManager();
        warehouseManager.setId("000001");
        warehouseManager.setName("Alfonso Perez Cruz");

        given(warehouseManagerService.saveWarehouseManager(any(WarehouseManager.class)))
                .willAnswer((invocation) -> invocation.getArgument(0));

        ResultActions response = mockMvc.perform(post("/api/WarehouseManager")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(warehouseManager)));

        response.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id",is(warehouseManager.getId())))
                .andExpect(jsonPath("$.name",is(warehouseManager.getName())));
    }
}
