package com.tekpyramid.tourmanagementcrud.payment.processor;

import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto.PaymentRequestDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentresponsetdto.PaymentResponseDto;


public interface PaymentProcessor {

    PaymentResponseDto processPayment(PaymentRequestDto request, Booking booking);
}
