package com.cts.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cts.dto.request.InvoiceRequestDto;
import com.cts.dto.response.InvoiceResponseDto;
import com.cts.entity.Invoice;
import com.cts.mapper.InvoiceMapper;
import com.cts.repository.InvoiceRepository;
import com.cts.service.InvoiceService;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository repository;

    // ✅ Constructor Injection
    public InvoiceServiceImpl(InvoiceRepository repository) {
        this.repository = repository;
    }

    // ✅ Create Invoice
    @Override
    public InvoiceResponseDto createInvoice(InvoiceRequestDto dto) {

        Double premium = calculatePremium(
                dto.getPolicyType(),
                dto.getCoverageAmount()
        );

        Invoice invoice = new Invoice();
        invoice.setPolicyId(dto.getPolicyId());
        invoice.setCustomerId(dto.getCustomerId());
        invoice.setAmount(premium);
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setStatus("CREATED");
        

        return InvoiceMapper.toDto(repository.save(invoice));
    }
  

    // ✅ Fetch All Invoices
    @Override
    public List<InvoiceResponseDto> getAllInvoices() {
        return repository.findAll()
                .stream()
                .map(InvoiceMapper::toDto)
                .collect(Collectors.toList());
    }
    
    private Double calculatePremium(String policyType, Double coverageAmount) {

        return switch (policyType.toUpperCase()) {
            case "HEALTH" -> coverageAmount * 0.05;
            case "LIFE" -> coverageAmount * 0.03;
            case "VEHICLE" -> coverageAmount * 0.07;
            case "HOME" -> coverageAmount * 0.04;
            default -> throw new IllegalArgumentException("Invalid Policy Type");
        };
    }
}
