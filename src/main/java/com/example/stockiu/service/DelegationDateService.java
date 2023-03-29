package com.example.stockiu.service;

import com.example.stockiu.model.ArrivalDate;
import com.example.stockiu.model.DelegationDate;

import java.util.Optional;

public interface DelegationDateService {

    DelegationDate saveDelegationDate(DelegationDate delegationDate);

    Optional<DelegationDate> getDelegationDateByDate(DelegationDate delegationDate);
}
