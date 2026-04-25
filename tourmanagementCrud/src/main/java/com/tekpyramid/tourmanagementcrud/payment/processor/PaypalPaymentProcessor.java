package com.tekpyramid.tourmanagementcrud.payment.processor;

import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto.PaymentRequestDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentresponsetdto.PaymentResponseDto;
import org.springframework.stereotype.Service;

@Service("PAYPAL")
public class PaypalPaymentProcessor implements PaymentProcessor {

    @Override
    public PaymentResponseDto processPayment(PaymentRequestDto request, Booking booking) {

        String txnId = "PAYPAL_" + System.currentTimeMillis();

        return PaymentResponseDto.builder()
                .bookingId(booking.getId())
                .amount(booking.getTotalAmount())
                .status(PaymentStatus.SUCCESS)
                .paymentMethod("PAYPAL") // ✅ STRING
                .transactionId(txnId)
                .build();
    }
}