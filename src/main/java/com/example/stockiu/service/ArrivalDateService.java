package com.example.stockiu.service;

import com.example.stockiu.model.ArrivalDate;

import java.util.List;
import java.util.Optional;

public interface ArrivalDateService {
    ArrivalDate saveArrivalDate(ArrivalDate arrivalDate);

    Optional<ArrivalDate> getArrivalDateByDate(ArrivalDate arrivalDate);

    List<ArrivalDate> fetchArrivalDates();
}
