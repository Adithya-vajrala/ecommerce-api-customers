package com.java.spring.ecommerce.service;

import com.java.spring.ecommerce.entity.Customer;
import com.java.spring.ecommerce.exception.CustomerAlreadyExistsException;
import com.java.spring.ecommerce.exception.CustomerNotFoundException;

import java.util.List;

public interface CustomerService {
    Customer save(Customer customer) throws CustomerAlreadyExistsException;
    Customer getById(int id) throws CustomerNotFoundException;
    Customer update(Customer customer) throws CustomerNotFoundException;
    List<Customer> getAll();
    void delete(int id) throws CustomerNotFoundException;

}
