package com.cts.service;

import com.cts.entity.Customer;
import com.cts.entity.Policy;
import com.cts.exception.ResourceNotFoundException;
import com.cts.repository.CustomerRepository;
import com.cts.repository.PolicyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {

    private static final Logger log =
            LoggerFactory.getLogger(PolicyService.class);

    private final PolicyRepository policyRepository;
    private final CustomerRepository customerRepository;

    public PolicyService(PolicyRepository policyRepository,
                         CustomerRepository customerRepository) {
        this.policyRepository = policyRepository;
        this.customerRepository = customerRepository;
    }

    // ✅ Create Policy
    public Policy createPolicy(Long customerId, Policy policy) {

        log.info("Creating policy for customerId={}", customerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with id " + customerId));

        if (!"COMPLETED".equals(customer.getKycStatus())) {
            log.warn("Policy creation failed. KYC not completed for customerId={}", customerId);
            throw new ResourceNotFoundException("KYC is not completed");
        }

        policy.setCustomer(customer);
        policy.setStatus("ACTIVE");

        Policy savedPolicy = policyRepository.save(policy);

        log.info("Policy created successfully with policyId={}", savedPolicy.getPolicyId());

        return savedPolicy;
    }

    // ✅ Get policies by customer
    public List<Policy> getPoliciesByCustomer(Long customerId) {

        log.info("Fetching policies for customerId={}", customerId);

        return policyRepository.findByCustomerCustomerId(customerId);
    }

    // ✅ Cancel policy
    public Policy cancelPolicy(Long policyId) {

        log.info("Cancelling policy with policyId={}", policyId);

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Policy not found with id " + policyId));

        policy.setStatus("CANCELLED");
        Policy cancelledPolicy = policyRepository.save(policy);

        log.info("Policy cancelled successfully, policyId={}", policyId);

        return cancelledPolicy;
    }
}
