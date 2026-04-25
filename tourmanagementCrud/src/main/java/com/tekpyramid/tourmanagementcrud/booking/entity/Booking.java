package com.tekpyramid.tourmanagementcrud.booking.entity;

import com.tekpyramid.tourmanagementcrud.common.constants.BookingStatus;
import com.tekpyramid.tourmanagementcrud.common.constants.PaymentStatus;
import com.tekpyramid.tourmanagementcrud.tourpackage.entity.TourPackage;
import com.tekpyramid.tourmanagementcrud.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //  Relationship with User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    //  Relationship with Package
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id", nullable = false)
    private TourPackage tourPackage;

    //  Booking Details
    @Column(nullable = false)
    private Integer numberOfPersons;

    @Column(nullable = false)
    private Double pricePerPerson;

    @Column(nullable = false)
    private Double totalAmount;

    //  Dates
    @Column(nullable = false)
    private LocalDate bookingDate;

    @Column(nullable = false)
    private LocalDate travelDate;

    // Status
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    // Payment
    private String paymentId;

    //  Extra
    private String specialRequests;

    // ⏱ Audit
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    //  Lifecycle Hooks
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.bookingDate = LocalDate.now();
        this.status = BookingStatus.PENDING;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }


}
