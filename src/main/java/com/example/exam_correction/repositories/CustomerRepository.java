package com.example.exam_correction.repositories;

import com.example.exam_correction.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

}
