package com.example.petie.services;

import com.example.petie.repositoryImpl.PetieRepositoryImp;
import com.example.petie.serviceImpl.getUsers;

import java.util.Collections;
import java.util.List;


public class getUsersImpl implements getUsers {
    PetieRepositoryImp petieRepositoryImp;


    @Override
    public List getAllUsers(Long Id) {

       return Collections.singletonList(Collections.singletonList(petieRepositoryImp.findById(Id)));

            }
}
