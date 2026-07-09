package com.carrental.CarRent.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.carrental.CarRent.entity.Car;
import com.carrental.CarRent.model.CarStatus;
import com.carrental.CarRent.service.CarService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {
private final CarService carService;


@GetMapping
public ResponseEntity<Page<Car>> searchCars(
@RequestParam(required = false) String model,
@RequestParam(required = false) BigDecimal minPrice,
@RequestParam(required = false) BigDecimal maxPrice,
@RequestParam(defaultValue = "0") int page,
@RequestParam(defaultValue = "10") int size
) {
	Page<Car> result = carService.search(model, minPrice, maxPrice, PageRequest.of(page, size));
return ResponseEntity.ok(result);
}


@GetMapping("/status/{status}")
public ResponseEntity<List<Car>> byStatus(@PathVariable CarStatus status) {
return ResponseEntity.ok(carService.getCarsByStatus(status));
}


@GetMapping("/{id}")
public ResponseEntity<Car> getCar(@PathVariable Long id) {
return ResponseEntity.ok(carService.getCar(id));
}


@PreAuthorize("hasRole('ADMIN')")
@PostMapping
public ResponseEntity<Car> createCar(@RequestBody Car car) {
return ResponseEntity.ok(carService.createCar(car));
}


@PreAuthorize("hasRole('ADMIN')")
@PutMapping("/{id}")
public ResponseEntity<Car> updateCar(@PathVariable Long id, @RequestBody Car car) {
return ResponseEntity.ok(carService.updateCar(id, car));
}


@PreAuthorize("hasRole('ADMIN')")
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
carService.deleteCar(id);
return ResponseEntity.noContent().build();
}
}
