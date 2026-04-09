package com.cts.mapper;

import java.time.LocalDate;

import com.cts.dto.request.InvoiceRequestDto;
import com.cts.dto.response.InvoiceResponseDto;
import com.cts.entity.Invoice;

public final class InvoiceMapper {

    private InvoiceMapper() {
    }

    public static Invoice toEntity(InvoiceRequestDto dto) {
        Invoice invoice = new Invoice();
        invoice.setPolicyId(dto.getPolicyId());
        invoice.setCustomerId(dto.getCustomerId());

        // ✅ FIX: Use Double
        invoice.setAmount(dto.getPremium().doubleValue());

        invoice.setInvoiceDate(LocalDate.now());
        invoice.setStatus("CREATED");
        return invoice;
    }

    public static InvoiceResponseDto toDto(Invoice invoice) {
        InvoiceResponseDto dto = new InvoiceResponseDto();
        dto.setInvoiceId(invoice.getInvoiceId());
        dto.setAmount(invoice.getAmount());
        dto.setInvoiceDate(invoice.getInvoiceDate());
        dto.setStatus(invoice.getStatus());
        return dto;
    }
}
