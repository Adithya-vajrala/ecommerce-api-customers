package com.java.spring.ecommerce.controller;

import com.java.spring.ecommerce.entity.Customer;
import com.java.spring.ecommerce.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    @PostMapping()
    public ResponseEntity<Customer> save(@RequestBody Customer customer){
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.save(customer));
    }
    @GetMapping
    public ResponseEntity<List<Customer>> getAll(){
        return ResponseEntity.ok(customerService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable int id){
        return ResponseEntity.ok(customerService.getById(id));
    }
    @PutMapping
    public ResponseEntity<Customer> update(@RequestBody Customer customer){
        return ResponseEntity.ok(customerService.update(customer));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable int id){
        customerService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
