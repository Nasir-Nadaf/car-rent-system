package com.carrental.CarRent.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.carrental.CarRent.model.PaymentMethod;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@OneToOne(optional = false)
private Booking booking;


private BigDecimal amount;


@Enumerated(EnumType.STRING)
private PaymentMethod method;


private LocalDateTime paymentDate = LocalDateTime.now();
}
