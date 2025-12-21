package com.booking.cruise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.cruise.entity.CruisePackage;


@Repository
public interface CruiseRepository extends JpaRepository<CruisePackage, Integer> {
}
