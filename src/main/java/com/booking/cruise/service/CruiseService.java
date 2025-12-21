package com.booking.cruise.service;

import java.util.List;

import com.booking.cruise.entity.CruisePackage;

public interface CruiseService {

    void addCruisePackage(CruisePackage cruisePackage);

    void updateCruisePackage(CruisePackage cruisePackage);

    CruisePackage getCruiseById(int id);

    List<CruisePackage> getAllCruises();
}
