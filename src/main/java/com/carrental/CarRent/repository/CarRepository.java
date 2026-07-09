package com.carrental.CarRent.repository;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.CarRent.entity.Car;
import com.carrental.CarRent.model.CarStatus;

public interface CarRepository extends JpaRepository<Car, Long> {
	List<Car> findByStatus(CarStatus status);


	Page<Car> findByModelContainingIgnoreCaseAndPricePerDayBetween(String model, BigDecimal min, BigDecimal max, Pageable pageable);


	Page<Car> findByStatus(CarStatus status, Pageable pageable);
}
