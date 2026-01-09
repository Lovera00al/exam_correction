package com.example.exam_correction.repositories;

import com.example.exam_correction.models.Appointment;
import com.example.exam_correction.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRespository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByCustomerId(Long customerId);

    boolean existsByDataTime(String dataTime);

    long countByStatus(String status);
}
