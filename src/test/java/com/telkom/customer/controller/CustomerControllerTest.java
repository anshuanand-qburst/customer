package com.telkom.customer.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.telkom.customer.dto.CustomerResponseDto;
import com.telkom.customer.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
public class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getCustomer_returnsOkWithBody_whenServiceReturnsCustomer() throws Exception {
        CustomerResponseDto dto = new CustomerResponseDto("CUST-001", "John Doe", "john.doe@example.com");
        when(customerService.getCustomer()).thenReturn(dto);

        mockMvc.perform(get("/api/customers").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(dto)));
    }

    @Test
    void getCustomer_returnsNotFound_whenServiceReturnsNull() throws Exception {
        when(customerService.getCustomer()).thenReturn(null);

        mockMvc.perform(get("/api/customers").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void getCustomer_returnsServerError_whenServiceThrows() throws Exception {
        when(customerService.getCustomer()).thenThrow(new RuntimeException("db failure"));

        mockMvc.perform(get("/api/customers").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }
}
