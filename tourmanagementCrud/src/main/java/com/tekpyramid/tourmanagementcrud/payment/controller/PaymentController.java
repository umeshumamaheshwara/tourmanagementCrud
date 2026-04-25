package com.tekpyramid.tourmanagementcrud.payment.controller;

import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto.PaymentRequestDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentverifydto.PaymentVerifyDto;
import com.tekpyramid.tourmanagementcrud.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/payment")
    public ResponseEntity<CommonResponse> makePayment(@Valid @RequestBody PaymentRequestDto requestDto) {

        log.info("API: Payment request received for bookingId: {}", requestDto.getBookingId());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CommonResponse(false,
                        "Payment order created successfully",
                        paymentService.makePayment(requestDto)));
    }

    @PostMapping("/payment/verify")
    public ResponseEntity<CommonResponse> verifyPayment(@RequestBody PaymentVerifyDto dto) {

        log.info("API: Payment verification for orderId: {}", dto.getOrderId());

        String result = paymentService.verifyPayment(dto);

        return ResponseEntity.ok(new CommonResponse(false,
                        result,
                        null));
    }

    @PostMapping("/payment/webhook")
    public ResponseEntity<String> handleWebhook(
            @RequestBody String payload,
            @RequestHeader("X-Razorpay-Signature") String signature) {

        log.info("Webhook received");

        paymentService.handleWebhook(payload, signature);

        return ResponseEntity.ok("Webhook processed");

    }



}
