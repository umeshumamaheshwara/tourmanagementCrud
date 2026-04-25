package com.tekpyramid.tourmanagementcrud.payment.service.paymentserviceimpl;

import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import com.tekpyramid.tourmanagementcrud.booking.repository.BookingRepository;
import com.tekpyramid.tourmanagementcrud.common.constants.BookingStatus;
import com.tekpyramid.tourmanagementcrud.common.constants.NotificationType;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentMethod;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import com.tekpyramid.tourmanagementcrud.notification.dto.notificationrequestdto.NotificationRequestDto;
import com.tekpyramid.tourmanagementcrud.notification.service.NotificationService;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentrequestdto.PaymentRequestDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentresponsetdto.PaymentResponseDto;
import com.tekpyramid.tourmanagementcrud.payment.dto.paymentverifydto.PaymentVerifyDto;
import com.tekpyramid.tourmanagementcrud.payment.entity.Payment;
import com.tekpyramid.tourmanagementcrud.payment.factory.PaymentFactory;
import com.tekpyramid.tourmanagementcrud.payment.processor.PaymentProcessor;
import com.tekpyramid.tourmanagementcrud.payment.repository.PaymentRepository;
import com.tekpyramid.tourmanagementcrud.payment.service.PaymentService;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentFactory paymentFactory;
    private final NotificationService notificationService;

    // ==============================
    // CREATE PAYMENT (ORDER)
    // ==============================
    @Override
    @Transactional
    public PaymentResponseDto makePayment(PaymentRequestDto dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Optional<Payment> existing = paymentRepository.findByBookingId(booking.getId());

        if (existing.isPresent() && existing.get().getStatus() == PaymentStatus.SUCCESS) {
            throw new RuntimeException("Payment already completed");
        }

        PaymentProcessor processor = paymentFactory.getProcessor(dto.getPaymentMethod());

        PaymentResponseDto response = processor.processPayment(dto, booking);

        PaymentMethod methodEnum = PaymentMethod.valueOf(response.getPaymentMethod());

        Payment payment = Payment.builder()
                .booking(booking)
                .amount(BigDecimal.valueOf(response.getAmount()))
                .status(PaymentStatus.PENDING)
                .paymentMethod(methodEnum)
                .orderId(response.getTransactionId())
                .build();

        paymentRepository.save(payment);

        booking.setPaymentStatus(PaymentStatus.PENDING);
        booking.setStatus(BookingStatus.PENDING);

        bookingRepository.save(booking);

        return response;
    }

    // ==============================
    // VERIFY PAYMENT (FRONTEND)
    // ==============================
    @Override
    @Transactional
    public String verifyPayment(PaymentVerifyDto dto) {

        Payment payment = paymentRepository.findByOrderId(dto.getOrderId())
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        // Prevent duplicate processing
        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return "Payment already processed";
        }

        payment.setPaymentId(dto.getPaymentId());
        payment.setSignature(dto.getSignature());

        if (dto.getPaymentId() != null && dto.getSignature() != null) {
            payment.setStatus(PaymentStatus.SUCCESS);
            payment.setCurrency("INR");
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.setFailureReason("Invalid payment verification");
        }

        paymentRepository.save(payment);

        Booking booking = payment.getBooking();

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            booking.setPaymentStatus(PaymentStatus.SUCCESS);
            booking.setStatus(BookingStatus.CONFIRMED);
            booking.setPaymentId(dto.getPaymentId());
        } else {
            booking.setPaymentStatus(PaymentStatus.FAILED);
            booking.setStatus(BookingStatus.CANCELLED);
        }

        bookingRepository.save(booking);

        return payment.getStatus() == PaymentStatus.SUCCESS
                ? "Payment Successful"
                : "Payment Failed";
    }

    // ==============================
    // WEBHOOK (FINAL TRUTH 🔥)
    // ==============================
    @Override
    @Transactional
    public void handleWebhook(String payload, String signature) {

        log.info("Processing webhook...");
        log.info("Payload: {}", payload);

        JSONObject json = new JSONObject(payload);

        String event = json.getString("event");

        JSONObject paymentEntity = json
                .getJSONObject("payload")
                .getJSONObject("payment")
                .getJSONObject("entity");

        String orderId = paymentEntity.getString("order_id");
        String paymentId = paymentEntity.getString("id");
        String status = paymentEntity.getString("status");

        log.info("Webhook Event: {}", event);
        log.info("OrderId: {}, Status: {}", orderId, status);

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        // ✅ FIX: Don't return — just track state
        boolean alreadyProcessed = payment.getStatus() == PaymentStatus.SUCCESS;

        if (!alreadyProcessed) {

            payment.setPaymentId(paymentId);

            if ("payment.captured".equals(event) || "captured".equals(status)) {
                payment.setStatus(PaymentStatus.SUCCESS);
                payment.setCurrency("INR");
            } else if ("payment.failed".equals(event)) {
                payment.setStatus(PaymentStatus.FAILED);
                payment.setFailureReason("Webhook payment failed");
            }

            paymentRepository.save(payment);
        }

        Booking booking = payment.getBooking();

        if (payment.getStatus() == PaymentStatus.SUCCESS) {

            booking.setPaymentStatus(PaymentStatus.SUCCESS);
            booking.setStatus(BookingStatus.CONFIRMED);
            booking.setPaymentId(paymentId);

            // 🔥 ALWAYS TRIGGER NOTIFICATION
            log.info("Triggering notification for booking {}", booking.getId());

            notificationService.sendNotification(
                    NotificationRequestDto.builder()
                            .userId(booking.getUser().getId())
                            .recipientEmail(booking.getUser().getEmail())
                            .subject("Booking Confirmed 🎉")
                            .message("Your booking is confirmed successfully!")
                            .type(NotificationType.BOOKING_CONFIRMATION)
                            .referenceId(booking.getId())
                            .referenceType("BOOKING")
                            .channel("EMAIL")
                            .build()
            );

        } else {
            booking.setPaymentStatus(PaymentStatus.FAILED);
            booking.setStatus(BookingStatus.CANCELLED);
        }

        bookingRepository.save(booking);
    }
}