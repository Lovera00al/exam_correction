package com.example.exam_correction.dto;

import com.example.exam_correction.models.Customer;

public record AppointmentResponseDTO (
        Customer customer_id,
        String dataTime,
        String status
){}
