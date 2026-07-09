package com.carrental.CarRent.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.carrental.CarRent.model.BookingStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@ManyToOne(optional = false)
private Car car;


@ManyToOne
private User user; // if booked by registered user


@ManyToOne
private Customer customer; // if offline customer


private LocalDate startDate;
private LocalDate endDate;
private LocalDate actualReturnDate;


private Integer days;


@Column(name = "rent_per_day")
private BigDecimal rentPerDay;


@Column(name = "total_rent")
private BigDecimal totalRent;


private BigDecimal fine = BigDecimal.ZERO;


@Enumerated(EnumType.STRING)
private BookingStatus status = BookingStatus.BOOKED;


private LocalDateTime createdAt = LocalDateTime.now();
}
