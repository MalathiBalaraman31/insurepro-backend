package com.cts.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cts.dto.request.PaymentRequestDto;
import com.cts.dto.response.PaymentResponseDto;
import com.cts.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PaymentResponseDto> makePayment(
            @Valid @RequestBody PaymentRequestDto dto) {
        return ResponseEntity.ok(service.makePayment(dto));
    }

    @GetMapping
    public ResponseEntity<List<PaymentResponseDto>> getAllPayments() {
        return ResponseEntity.ok(service.getAllPayments());
    }
    
    @PutMapping("/refund/{paymentId}")
    public ResponseEntity<PaymentResponseDto> refund(@PathVariable Long paymentId) {
        return ResponseEntity.ok(service.refundPayment(paymentId));
    }
    
    @GetMapping("/history/{invoiceId}")
    public ResponseEntity<List<PaymentResponseDto>> getHistory(
            @PathVariable Long invoiceId) {
        return ResponseEntity.ok(service.getPaymentHistory(invoiceId));
    }
}
