package com.carrental.CarRent.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.CarRent.entity.Customer;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
