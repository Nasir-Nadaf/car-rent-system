package com.carrental.CarRent.serviceImpl;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.carrental.CarRent.entity.Car;
import com.carrental.CarRent.exception.ResourceNotFoundException;
import com.carrental.CarRent.model.CarStatus;
import com.carrental.CarRent.repository.CarRepository;
import com.carrental.CarRent.service.CarService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
private final CarRepository carRepository;


@Override
public Car createCar(Car car) {
car.setStatus(car.getStatus() == null ? CarStatus.AVAILABLE : car.getStatus());
return carRepository.save(car);
}


@Override
public Car updateCar(Long id, Car car) {
Car existing = carRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found: " + id));
existing.setName(car.getName());
existing.setModel(car.getModel());
existing.setNumberPlate(car.getNumberPlate());
existing.setPricePerDay(car.getPricePerDay());
existing.setStatus(car.getStatus());
return carRepository.save(existing);
}


@Override
public void deleteCar(Long id) {
carRepository.deleteById(id);
}


@Override
public Car getCar(Long id) {
return carRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Car not found: " + id));
}


@Override
public List<Car> getCarsByStatus(CarStatus status) {
return carRepository.findByStatus(status);
}


@Override
public Page<Car> search(String model, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
BigDecimal min = minPrice == null ? BigDecimal.ZERO : minPrice;
BigDecimal max = maxPrice == null ? new BigDecimal("9999999") : maxPrice;
String m = model == null ? "" : model;
return carRepository.findByModelContainingIgnoreCaseAndPricePerDayBetween(m, min, max, pageable);
}
}