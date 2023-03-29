package com.example.stockiu.service.impl;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.model.Item;
import com.example.stockiu.model.ListItem;
import com.example.stockiu.repository.ArrivalDateRepository;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.ArrivalDateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArrivalDateServiceImpl implements ArrivalDateService {
    @Autowired
    ArrivalDateRepository arrivalDateRepository;

    @Autowired
    ItemRepository itemRepository;

    @Override
    public ArrivalDate saveArrivalDate(ArrivalDate arrivalDate) {
        Optional<ArrivalDate> searchedDateArrival = arrivalDateRepository.findByDate(arrivalDate.getDate());
        if (searchedDateArrival.isPresent()) return null;
        List<ListItem> arrivalItemList = arrivalDate.getItems();
        arrivalItemList.forEach(listItem -> {
            Optional<Item> searchedItem = itemRepository.findById((long) listItem.getId());
            if (searchedItem.isPresent()){
                Item item = searchedItem.get();
                item.setAmount(item.getAmount() + listItem.getAmount());
                itemRepository.save(item);
            }
        });
        return arrivalDateRepository.save(arrivalDate);
    }

    @Override
    public Optional<ArrivalDate> getArrivalDateByDate(ArrivalDate arrivalDate) {
        return arrivalDateRepository.findByDate(arrivalDate.getDate());
    }
}
