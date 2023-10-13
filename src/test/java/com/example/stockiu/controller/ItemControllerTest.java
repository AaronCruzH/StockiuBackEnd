package com.example.stockiu.controller;

import static org.hamcrest.CoreMatchers.is;
import com.example.stockiu.model.Item;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private ItemService itemService;
    @MockBean
    private WarehouseManagerService warehouseManagerService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Create Item API Endpoint Test")
    @Description("Checks if the returned JSON has the sent parameters in a POST request")
    void saveItemTest() throws Exception {
            Item item = new Item();
            item.setAmount((float) 3);
//            item.setMeasureUnit("kilogramos");
//            item.setDescription("{\"name\":\"Rancho Humilde\",\"features\":\"Corridos Tumbados\"}");

            given(itemService.saveItem(any(Item.class)))
                    .willAnswer((invocation) -> invocation.getArgument(0));

            ResultActions response = mockMvc.perform(post("/api/Item")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(item)));

            response.andDo(print())
                    .andExpect(status().isCreated())
//                    .andExpect(jsonPath("$.measureUnit",is(item.getMeasureUnit())))
                    .andExpect(jsonPath("$.amount",is((double) item.getAmount())));
//                    .andExpect(jsonPath("$.description",is(item.getDescription())));

    }
}
