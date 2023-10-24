package com.example.stockiu.service.impl;

import com.example.stockiu.model.DelegationDate;
import com.example.stockiu.model.Item;
import com.example.stockiu.repository.DelegationDateRepository;
import com.example.stockiu.repository.ItemRepository;
import com.example.stockiu.service.DelegationDateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DelegationDateServiceImpl implements DelegationDateService {
    @Autowired
    DelegationDateRepository delegationDateRepository;

    @Autowired
    ItemRepository itemRepository;

    @Override
    public DelegationDate saveDelegationDate(DelegationDate delegationDate) {
//        Optional<DelegationDate> searchedDateArrival = delegationDateRepository.findByDate(delegationDate.getDate());
//        if (searchedDateArrival.isPresent()) return null;
//        List<ListItem> arrivalItemList = delegationDate.getItems();
//        arrivalItemList.forEach(listItem -> {
//            Optional<Item> searchedItem = itemRepository.findById((long) listItem.getId());
//            if (searchedItem.isPresent()){
//                Item item = searchedItem.get();
//                item.setAmount(item.getAmount() - listItem.getAmount());
//                itemRepository.save(item);
//            }
//        });
//        return delegationDateRepository.save(delegationDate);
        return delegationDate;
    }

    @Override
    public Optional<DelegationDate> getDelegationDateByDate(DelegationDate delegationDate) {
        return delegationDateRepository.findByDate(delegationDate.getDate());
    }
}
