package com.carrental.CarRent.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.carrental.CarRent.model.CarStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cars")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Car {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String name;
private String model;


@Column(name = "number_plate", unique = true)
private String numberPlate;


@Column(name = "price_per_day", nullable = false)
private BigDecimal pricePerDay;


@Enumerated(EnumType.STRING)
private CarStatus status = CarStatus.AVAILABLE;


private LocalDateTime createdAt = LocalDateTime.now();
}
