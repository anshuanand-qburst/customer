package za.co.telkom.isp.provisioning.customer.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import za.co.telkom.isp.provisioning.customer.dto.CustomerResponseDto;
import za.co.telkom.isp.provisioning.customer.service.CustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

	@GetMapping
	public ResponseEntity<CustomerResponseDto> getCustomer() {
		logger.info("Received request for customer data");
		try {
			CustomerResponseDto response = customerService.getCustomer();
			if (response == null) {
				logger.warn("Customer not found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
			logger.info("Returning customer response");
			return ResponseEntity.ok(response);
		} catch (Exception ex) {
			logger.error("Failed to fetch customer data", ex);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
}
