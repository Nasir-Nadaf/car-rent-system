package com.carrental.CarRent.service;
import com.carrental.CarRent.entity.Customer;
import java.util.List;
public interface CustomerService {
    Customer create(Customer c);
    Customer update(Long id, Customer c);
    void delete(Long id);
    Customer get(Long id);
    List<Customer> listAll();
}
