package com.cts.service;

import com.cts.entity.Customer;
import com.cts.entity.Policy;
import com.cts.exception.ResourceNotFoundException;
import com.cts.repository.CustomerRepository;
import com.cts.repository.PolicyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PolicyServiceTest {

    @Mock
    private PolicyRepository policyRepository;

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private PolicyService policyService;

    @Test
    void shouldCreatePolicyWhenKycCompleted() {

        // Arrange
        Customer customer = new Customer();
        customer.setCustomerId(1L);
        customer.setKycStatus("COMPLETED");

        Policy policy = new Policy();
        policy.setPolicyType("HEALTH");

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        when(policyRepository.save(any(Policy.class)))
                .thenReturn(policy);

        // Act
        Policy result = policyService.createPolicy(1L, policy);

        // Assert
        assertNotNull(result);
        verify(policyRepository, times(1))
                .save(any(Policy.class));
    }

    @Test
    void shouldFailPolicyCreationWhenKycNotCompleted() {

        // Arrange
        Customer customer = new Customer();
        customer.setCustomerId(1L);
        customer.setKycStatus("PENDING");

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer));

        Policy policy = new Policy();

        // Act + Assert
        assertThrows(ResourceNotFoundException.class,
                () -> policyService.createPolicy(1L, policy));
    }

    @Test
    void shouldCancelPolicySuccessfully() {

        // Arrange
        Policy policy = new Policy();
        policy.setPolicyId(10L);
        policy.setStatus("ACTIVE");

        when(policyRepository.findById(10L))
                .thenReturn(Optional.of(policy));

        when(policyRepository.save(any(Policy.class)))
                .thenReturn(policy);

        // Act
        Policy cancelled =
                policyService.cancelPolicy(10L);

        // Assert
        assertEquals("CANCELLED", cancelled.getStatus());
    }
}
