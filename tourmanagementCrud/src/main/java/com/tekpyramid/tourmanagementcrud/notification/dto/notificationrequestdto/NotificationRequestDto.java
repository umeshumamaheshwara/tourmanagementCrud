package com.tekpyramid.tourmanagementcrud.notification.dto.notificationrequestdto;


import com.tekpyramid.tourmanagementcrud.common.constants.NotificationType;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationRequestDto {

    private Long userId;
    private String recipientEmail;

    private String subject;
    private String message;

    private NotificationType type;

    private Long referenceId;
    private String referenceType; // BOOKING / PAYMENT

    private String channel; // EMAIL
}