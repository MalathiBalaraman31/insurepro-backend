package com.cts.service;

import com.cts.dto.CustomerRequestDTO;
import com.cts.dto.CustomerResponseDTO;
import com.cts.entity.Customer;
import com.cts.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // ✅ 1. Create Customer
    public CustomerResponseDTO createCustomer(CustomerRequestDTO dto) {

        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setDob(dto.getDob());
        customer.setContactInfo(dto.getContactInfo());
        customer.setKycStatus("PENDING");

        Customer savedCustomer = customerRepository.save(customer);

        return mapToResponseDTO(savedCustomer);
    }

    // ✅ 2. Get Customer by ID
    public CustomerResponseDTO getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id " + id));

        return mapToResponseDTO(customer);
    }

    // ✅ 3. Get All Customers
    public List<CustomerResponseDTO> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // ✅ 4. Complete KYC
    public CustomerResponseDTO completeKyc(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id " + id));

        customer.setKycStatus("COMPLETED");

        Customer updatedCustomer = customerRepository.save(customer);

        return mapToResponseDTO(updatedCustomer);
    }

    // ✅ Private Mapper Method (Entity → DTO)
    private CustomerResponseDTO mapToResponseDTO(Customer customer) {

        CustomerResponseDTO responseDTO = new CustomerResponseDTO();
        responseDTO.setCustomerId(customer.getCustomerId());
        responseDTO.setName(customer.getName());
        responseDTO.setContactInfo(customer.getContactInfo());
        responseDTO.setKycStatus(customer.getKycStatus());

        return responseDTO;
    }
}
