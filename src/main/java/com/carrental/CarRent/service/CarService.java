package com.carrental.CarRent.service;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.carrental.CarRent.entity.Car;
import com.carrental.CarRent.model.CarStatus;

public interface CarService {
Car createCar(Car car);
Car updateCar(Long id, Car car);
void deleteCar(Long id);
Car getCar(Long id);
List<Car> getCarsByStatus(CarStatus status);
Page<Car> search(String model, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
}
