package com.cts.controller;

import com.cts.dto.CustomerRequestDTO;
import com.cts.dto.CustomerResponseDTO;
import com.cts.entity.Customer;
import com.cts.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // ✅ 1. Create Customer (DTO + Validation)
    @PostMapping
    public CustomerResponseDTO createCustomer(
            @Valid @RequestBody CustomerRequestDTO requestDTO) {
        return customerService.createCustomer(requestDTO);
    }

    // ✅ 2. Get Customer by ID
    @GetMapping("/{id}")
    public CustomerResponseDTO getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    // ✅ 3. Get All Customers
    @GetMapping
    public List<CustomerResponseDTO> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // ✅ 4. Complete KYC
    @PutMapping("/{id}/kyc")
    public CustomerResponseDTO completeKyc(@PathVariable Long id) {
        return customerService.completeKyc(id);
    }
}