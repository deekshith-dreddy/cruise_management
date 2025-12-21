package com.booking.cruise.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.booking.cruise.entity.CruisePackage;
import com.booking.cruise.service.*;
import com.booking.cruise.repository.CruiseRepository;


@Service
public class CruiseServiceImpl implements CruiseService {

    @Autowired
    private CruiseRepository cruiseRepository;

    @Override
    public void addCruisePackage(CruisePackage cruisePackage) {
        cruiseRepository.save(cruisePackage);
    }

    @Override
    public void updateCruisePackage(CruisePackage cruisePackage) {
        cruiseRepository.save(cruisePackage);
    }

    @Override
    public CruisePackage getCruiseById(int id) {
        return cruiseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cruise not found"));
    }

    @Override
    public List<CruisePackage> getAllCruises() {
        return cruiseRepository.findAll();
    }
}
