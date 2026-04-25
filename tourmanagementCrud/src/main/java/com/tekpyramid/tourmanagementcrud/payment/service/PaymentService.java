package com.tekpyramid.tourmanagementcrud.payment.service;

import com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto.PaymentRequestDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentresponsetdto.PaymentResponseDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentverifydto.PaymentVerifyDto;
import jakarta.validation.Valid;

public interface PaymentService {

    PaymentResponseDto makePayment(@Valid PaymentRequestDto dto);

    String verifyPayment(PaymentVerifyDto dto);

    void handleWebhook(String payload, String signature);
}
