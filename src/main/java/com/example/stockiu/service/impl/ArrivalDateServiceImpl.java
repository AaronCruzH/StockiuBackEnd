package com.example.stockiu.service.impl;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.model.BrandItems;
import com.example.stockiu.model.Item;
import com.example.stockiu.repository.ArrivalDateRepository;
import com.example.stockiu.service.ArrivalDateService;
import com.example.stockiu.service.BrandItemsService;
import com.example.stockiu.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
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
            String itemId = extractValue(jsonObject, "id");
            String brand = extractValue(jsonObject, "brand");
            String name = extractValue(jsonObject, "name");
            String strAmount = extractValue(jsonObject, "amount");

            if (
                itemId.isBlank()
                || brand.isBlank()
                || name.isBlank()
                || strAmount.isBlank()
            ) return null;

            Optional<BrandItems> optionalBrandItems = brandItemsService.fetchBrandItemsByBrandAndName(brand, name);
            if (optionalBrandItems.isPresent()) {
                Item item = itemService.fetchItem(itemId);
                int amount = item.getAmount() + Integer.parseInt(strAmount);
                BrandItems brandItems = optionalBrandItems.get();
                String itemIdSplitter = ", \"itemId\": \"" + itemId + "\"";
                String[] splittedString = brandItems.getItemInfo().split(itemIdSplitter);
                int spaceIndex = splittedString[0].length() - 1;
                while (spaceIndex >= 0 && splittedString[0].charAt(spaceIndex) != ' ') spaceIndex--;
                splittedString[0] = splittedString[0].substring(0, spaceIndex) + amount + itemIdSplitter;
                item.setAmount(amount);
                String finalString = "";
                for (String str: splittedString) {
                    finalString += str;
                }
                brandItems.setItemInfo(finalString);
            }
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

    @Override
    public List<ArrivalDate> fetchArrivalDates() {
        return arrivalDateRepository.findAll();
    }
}
