package com.cts.service;

import java.util.List;

import com.cts.dto.request.PaymentRequestDto;
import com.cts.dto.response.PaymentResponseDto;

public interface PaymentService {

    PaymentResponseDto makePayment(PaymentRequestDto dto);

    List<PaymentResponseDto> getAllPayments();

	PaymentResponseDto refundPayment(Long paymentId);

	List<PaymentResponseDto> getPaymentHistory(Long invoiceId);
}