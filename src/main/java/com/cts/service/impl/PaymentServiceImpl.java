package com.cts.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cts.dto.request.PaymentRequestDto;
import com.cts.dto.response.PaymentResponseDto;
import com.cts.entity.Payment;
import com.cts.mapper.PaymentMapper;
import com.cts.repository.PaymentRepository;
import com.cts.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;

    public PaymentServiceImpl(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public PaymentResponseDto makePayment(PaymentRequestDto dto) {

        Payment payment = new Payment();
        payment.setInvoiceId(dto.getInvoiceId());
        payment.setAmount(dto.getAmount());
        payment.setPaymentDate(LocalDate.now());
        payment.setMethod(dto.getMethod());
        payment.setStatus("SUCCESS");

        return PaymentMapper.toDto(repository.save(payment));
    }


    @Override
    public List<PaymentResponseDto> getAllPayments() {
        return repository.findAll()
                .stream()
                .map(PaymentMapper::toDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public PaymentResponseDto refundPayment(Long paymentId) {

        Payment payment = repository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("REFUNDED");

        return PaymentMapper.toDto(repository.save(payment));
    }
    
    @Override
    public List<PaymentResponseDto> getPaymentHistory(Long invoiceId) {

        return repository.findByInvoiceId(invoiceId)
                .stream()
                .map(PaymentMapper::toDto)
                .collect(Collectors.toList());
    }


}