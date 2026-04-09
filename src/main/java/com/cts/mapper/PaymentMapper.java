package com.cts.mapper;

import java.time.LocalDate;
import com.cts.dto.request.PaymentRequestDto;
import com.cts.dto.response.PaymentResponseDto;
import com.cts.entity.Payment;

public class PaymentMapper {

    public static Payment toEntity(PaymentRequestDto dto) {
        Payment payment = new Payment();
        payment.setInvoiceId(dto.getInvoiceId());
        payment.setAmount(dto.getAmount());
        payment.setMethod(dto.getMethod());
        payment.setPaymentDate(LocalDate.now());
        payment.setStatus("SUCCESS");
        return payment;
    }

    public static PaymentResponseDto toDto(Payment payment) {
        PaymentResponseDto dto = new PaymentResponseDto();
        dto.setPaymentId(payment.getPaymentId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setStatus(payment.getStatus());
        return dto;
    }
}