package com.tekpyramid.tourmanagementcrud.payment.entity;

import com.tekpyramid.tourmanagementcrud.booking.entity.Booking;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentMethod;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ Changed to ManyToOne (IMPORTANT FIX)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    // ✅ Better: Enum instead of String
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    // ✅ Payment Gateway Info
    private String gateway; // RAZORPAY, STRIPE

    @Column(unique = true)
    private String orderId;

    @Column(unique = true)
    private String paymentId;

    private String signature;

    // ✅ Extra fields
    private String currency; // INR
    private String failureReason;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.status = PaymentStatus.PENDING;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}