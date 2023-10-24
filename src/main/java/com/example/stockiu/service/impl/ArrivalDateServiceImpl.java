package com.example.stockiu.service.impl;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.repository.ArrivalDateRepository;
import com.example.stockiu.service.ArrivalDateService;
import com.example.stockiu.service.BrandItemsService;
import com.example.stockiu.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ArrivalDateServiceImpl implements ArrivalDateService {
    @Autowired
    ArrivalDateRepository arrivalDateRepository;

    @Autowired
    BrandItemsService brandItemsService;

    @Autowired
    ItemService itemService;

    @Override
    public ArrivalDate saveArrivalDate(ArrivalDate arrivalDate) {
        String jsonString = arrivalDate.getItems();

        String regex = "\\{[^\\{\\}]*\\}";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(jsonString);

        while (matcher.find()) {
            String jsonObject = matcher.group();
            String id = extractValue(jsonObject, "id");
            String brand = extractValue(jsonObject, "brand");
            String name = extractValue(jsonObject, "name");
            String strAmount = extractValue(jsonObject, "amount");

            if (
                Objects.equals(id, "")
                || Objects.equals(brand, "")
                || Objects.equals(name, "")
                || Objects.equals(strAmount, "")
            ) return null;

            Integer amount = itemService.udpateAmount( id, Integer.parseInt(strAmount));
            brandItemsService.increaseItemAmount(brand, name, id, amount);
//            String[] values = {id, brand, name, amount};
//            jsonArray.add(values);
        }

        return arrivalDateRepository.save(arrivalDate);
    }

    private static String extractValue(String jsonObject, String key) {
        Pattern pattern = Pattern.compile("\"" + key + "\":\"(.*?)\"");
        Matcher matcher = pattern.matcher(jsonObject);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

    @Override
    public Optional<ArrivalDate> getArrivalDateByDate(ArrivalDate arrivalDate) {
        return arrivalDateRepository.findByDate(arrivalDate.getDate());
    }
}
