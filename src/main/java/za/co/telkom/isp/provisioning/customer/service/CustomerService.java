package za.co.telkom.isp.provisioning.customer.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import za.co.telkom.isp.provisioning.customer.dto.CustomerResponseDto;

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
