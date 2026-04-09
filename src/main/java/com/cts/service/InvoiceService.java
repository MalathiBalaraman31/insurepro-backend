package com.cts.service;

import java.util.List;
import com.cts.dto.request.InvoiceRequestDto;
import com.cts.dto.response.InvoiceResponseDto;

public interface InvoiceService {
    InvoiceResponseDto createInvoice(InvoiceRequestDto dto);
    List<InvoiceResponseDto> getAllInvoices();
}