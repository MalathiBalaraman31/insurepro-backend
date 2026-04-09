package com.cts.controller;

import com.cts.entity.Policy;
import com.cts.service.PolicyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PostMapping("/customer/{customerId}")
    public Policy createPolicy(@PathVariable Long customerId,
                               @RequestBody Policy policy) {
        return service.createPolicy(customerId, policy);
    }

    @GetMapping("/customer/{customerId}")
    public List<Policy> getPolicies(@PathVariable Long customerId) {
        return service.getPoliciesByCustomer(customerId);
    }

    @PutMapping("/{policyId}/cancel")
    public Policy cancelPolicy(@PathVariable Long policyId) {
        return service.cancelPolicy(policyId);
    }
}
