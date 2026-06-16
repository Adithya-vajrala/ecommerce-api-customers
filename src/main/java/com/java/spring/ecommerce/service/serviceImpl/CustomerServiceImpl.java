package com.java.spring.ecommerce.service.serviceImpl;

import com.java.spring.ecommerce.entity.Customer;
import com.java.spring.ecommerce.exception.CustomerAlreadyExistsException;
import com.java.spring.ecommerce.exception.CustomerNotFoundException;
import com.java.spring.ecommerce.respository.CustomerRepository;
import com.java.spring.ecommerce.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    @Override
    public Customer save(Customer customer) throws CustomerAlreadyExistsException {
        repository.findByEmail(customer.getEmail()).ifPresent(c -> {
            throw new CustomerAlreadyExistsException("Customer exists with email: " + customer.getEmail());
        });
        return repository.save(customer);
    }

    @Override
    public Customer getById(int id) throws CustomerNotFoundException {
        return repository.findById(id).orElseThrow(()->new CustomerNotFoundException("Customer not found with id: " + id));
    }

    @Override
    public Customer update(Customer customer) throws CustomerNotFoundException {
        repository.findById(customer.getId()).orElseThrow(()->
            new CustomerNotFoundException("Customer with this id: " + customer.getId() + " Not found")
        );
        return repository.save(customer);
    }

    @Override
    public List<Customer> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(int id) throws CustomerNotFoundException {
        repository.findById(id).orElseThrow(()-> new CustomerNotFoundException("customer with this id" + id +" not there"));
        repository.deleteById(id);
    }
}
