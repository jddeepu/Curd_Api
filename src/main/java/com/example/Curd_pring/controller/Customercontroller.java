package com.example.Curd_pring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Curd_pring.entity.Customer;
import com.example.Curd_pring.service.CustomerService;

@RestController
public class Customercontroller {

    private final CustomerService customerService;

    public Customercontroller(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/customers")
    public Customer postCustomer(@RequestBody Customer customer) {
        return customerService.postCustomer(customer);
    }

    @GetMapping("/allcustomer")
    public List<Customer> allcustomer() {
        return customerService.findAll();
    }
    @DeleteMapping("/delete/{id}")
    public boolean delletecustomer(@PathVariable long id){
        customerService.deleteCustomer(id);
        return true;
    }
    
    @PutMapping("/customers/{id}")
    public Customer updateCustomer(@PathVariable long id, @RequestBody Customer customer) {

        return customerService.updateCustomer(id, customer);
    }
}