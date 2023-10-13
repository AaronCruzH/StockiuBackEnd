package com.example.stockiu.service;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ArrivalDateRepository;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.impl.ArrivalDateServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
public class ArrivalDateServiceTest {

    @Mock
    private ArrivalDateRepository arrivalDateRepository;

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ArrivalDateServiceImpl arrivalDateService;

    private ArrivalDate arrivalDate;

    private Item item1;

    private Item item2;

    @BeforeEach
    void setup() {
        item1 = new Item();
        item1.setAmount(30F);
//        item1.setMeasureUnit("kilogramos");
//        item1.setDescription("{\"name\":\"Escoba\"}");

        item2 = new Item();
        item2.setAmount(60F);
//        item2.setMeasureUnit("kilogramos");
//        item2.setDescription("{\"name\":\"Fregona\"}");

        // Guardar los dos items en la base de datos
        given(itemRepository.save(item1)).willReturn(item1);
        given(itemRepository.save(item2)).willReturn(item2);

        // Configurar el ArrivalDate con los items guardados
        arrivalDate = new ArrivalDate();
        arrivalDate.setDate(LocalDateTime.now());
//        arrivalDate.setWarehouseManagerId("000001");
        arrivalDate.setItems("[{\"id\":1,\"amount\":30},{\"id\":2,\"amount\":60}]");
    }

    @Test
    @DisplayName("save(ArrivalDate) Test")
    void saveArrivalDateTest() {
        given(arrivalDateRepository.save(arrivalDate)).willReturn(arrivalDate);

        // Llamar al método saveArrivalDate del servicio para guardar el ArrivalDate
        ArrivalDate savedArrivalDate = arrivalDateService.saveArrivalDate(arrivalDate);

        // Verificar que el ArrivalDate se guardó correctamente en la base de datos
        assertNotNull(savedArrivalDate);
        //assertEquals(savedArrivalDate, arrivalDateRepository.findById((long )savedArrivalDate.getDate()).orElse(null));

        // Verificar que los items se actualizaron correctamente
        Optional<Item> optionalItem1 = itemRepository.findById(1L);
        Optional<Item> optionalItem2 = itemRepository.findById(2L);

        assertTrue(optionalItem1.isPresent());
        assertTrue(optionalItem2.isPresent());

        Item updatedItem1 = optionalItem1.get();
        Item updatedItem2 = optionalItem2.get();

        assertEquals(60F, updatedItem1.getAmount());
        assertEquals(120F, updatedItem2.getAmount());
    }

}
