package com.example.exam_correction.services;

import com.example.exam_correction.models.Customer;
import com.example.exam_correction.repositories.CustomerRepository;
import org.springframework.stereotype.Service;

@Service

public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).
                orElseThrow(()-> new RuntimeException());
    }

    public void deleteCustomer(Long id){
        if(!customerRepository.existsById(id)){
            throw new RuntimeException();
        }
        customerRepository.deleteById(id);
    }

    public long countCustomer(){
        return customerRepository.count();
    }
}
