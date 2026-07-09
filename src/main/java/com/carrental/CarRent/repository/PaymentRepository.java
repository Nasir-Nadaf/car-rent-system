package com.carrental.CarRent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.CarRent.entity.Payment;


public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
