package com.telkom.customer.service;

import org.springframework.stereotype.Service;

import com.telkom.customer.dto.CustomerResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {
    public CustomerResponseDto getCustomer() {
        // Dummy response (can later connect to DB)
        return new CustomerResponseDto(
                "CUST-001",
                "John Doe",
                "john.doe@example.com"
        );
    }
}
