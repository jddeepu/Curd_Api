package com.example.Curd_pring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Curd_pring.entity.Customer;
import com.example.Curd_pring.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer postCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
    public List<Customer> findAll() {
        return customerRepository.findAll(); 
    }
    
    public void deleteCustomer(long id) {
    customerRepository.deleteById(id);
}

public Customer updateCustomer(long id, Customer customer) {

    Customer existingCustomer = customerRepository.findById(id).orElse(null);

    if (existingCustomer != null) {

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());

        return customerRepository.save(existingCustomer);
    }

    return null;
}


}