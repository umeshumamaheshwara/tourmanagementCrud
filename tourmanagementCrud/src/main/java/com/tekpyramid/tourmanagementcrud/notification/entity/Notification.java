package com.tekpyramid.tourmanagementcrud.notification.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


import com.tekpyramid.tourmanagementcrud.common.constants.NotificationStatus;
import com.tekpyramid.tourmanagementcrud.common.constants.NotificationType;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔹 User Info (No relationship - loosely coupled)
    private Long userId;

    @Column(nullable = false)
    private String recipientEmail;

    // 🔹 Content
    @Column(nullable = false)
    private String subject;

    @Column(length = 2000, nullable = false)
    private String message;

    // 🔹 Type (BOOKING, PAYMENT, etc.)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;

    // 🔹 Status (PENDING, SENT, FAILED)
    @Enumerated(EnumType.STRING)
    private NotificationStatus status;

    // 🔹 Reference (Flexible linking)
    private Long referenceId;     // bookingId / paymentId
    private String referenceType; // BOOKING / PAYMENT

    // 🔹 Channel
    private String channel; // EMAIL / SMS

    // 🔹 Read tracking
    private Boolean isRead;

    // 🔹 Audit
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;

    private String failureReason;

    //  Lifecycle Hooks
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();

        if (this.isRead == null) {
            this.isRead = false;
        }

        if (this.status == null) {
            this.status = NotificationStatus.PENDING;
        }
    }
}