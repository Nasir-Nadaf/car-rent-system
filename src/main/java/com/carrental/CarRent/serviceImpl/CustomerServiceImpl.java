package com.carrental.CarRent.serviceImpl;

import com.carrental.CarRent.entity.Customer;
import com.carrental.CarRent.repository.CustomerRepository;
import com.carrental.CarRent.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import jakarta.persistence.EntityNotFoundException;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repo;

    @Override
    public Customer create(Customer c) { return repo.save(c); }

    @Override
    public Customer update(Long id, Customer c) {
        Customer ex = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Customer not found"));
        ex.setName(c.getName()); ex.setEmail(c.getEmail()); ex.setPhone(c.getPhone()); ex.setAddress(c.getAddress());
        return repo.save(ex);
    }

    @Override
    public void delete(Long id) { repo.deleteById(id); }

    @Override
    public Customer get(Long id) { return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Customer not found")); }

    @Override
    public List<Customer> listAll() { return repo.findAll(); }
}
