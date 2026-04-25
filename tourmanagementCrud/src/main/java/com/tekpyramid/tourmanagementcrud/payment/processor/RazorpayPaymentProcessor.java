package com.tekpyramid.tourmanagementcrud.payment.processor;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto.PaymentRequestDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentresponsetdto.PaymentResponseDto;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("RAZORPAY")
public class RazorpayPaymentProcessor implements PaymentProcessor {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    @Override
    public PaymentResponseDto processPayment(PaymentRequestDto request, Booking booking) {

        try {
            RazorpayClient client = new RazorpayClient(keyId, keySecret);

            JSONObject options = new JSONObject();
            options.put("amount", booking.getTotalAmount() * 100);
            options.put("currency", "INR");
            options.put("receipt", "txn_" + System.currentTimeMillis());

            Order order = client.orders.create(options);

            return PaymentResponseDto.builder()
                    .bookingId(booking.getId())
                    .amount(booking.getTotalAmount())
                    .status(PaymentStatus.PENDING)
                    .paymentMethod("RAZORPAY") //  STRING
                    .transactionId(order.get("id"))
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Razorpay error: " + e.getMessage());
        }
    }
}