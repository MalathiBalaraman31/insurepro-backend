package com.cts.service;

import com.cts.dto.CustomerRequestDTO;
import com.cts.dto.CustomerResponseDTO;
import com.cts.entity.Customer;
import com.cts.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void shouldCreateCustomerSuccessfully() {

        // Arrange
        CustomerRequestDTO dto = new CustomerRequestDTO();
        dto.setName("Anita");
        dto.setDob(LocalDate.of(1995, 1, 10));
        dto.setContactInfo("anita@gmail.com");

        Customer savedCustomer = new Customer();
        savedCustomer.setCustomerId(1L);
        savedCustomer.setName("Anita");
        savedCustomer.setContactInfo("anita@gmail.com");
        savedCustomer.setKycStatus("PENDING");

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(savedCustomer);

        // Act
        CustomerResponseDTO response =
                customerService.createCustomer(dto);

        // Assert
        assertNotNull(response);
        assertEquals("Anita", response.getName());
        assertEquals("PENDING", response.getKycStatus());

        verify(customerRepository, times(1))
                .save(any(Customer.class));
    }

    @Test
    void shouldCompleteKycSuccessfully() {

        // Arrange
        Customer customer = new Customer();
        customer.setCustomerId(1L);
        customer.setKycStatus("PENDING");

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(customer);

        // Act
        CustomerResponseDTO response =
                customerService.completeKyc(1L);

        // Assert
        assertEquals("COMPLETED", response.getKycStatus());
    }
}
