package com.tekpyramid.tourmanagementcrud.notification.service.serviceimpl;

import com.tekpyramid.tourmanagementcrud.common.constants.NotificationStatus;
import com.tekpyramid.tourmanagementcrud.notification.dto.notificationrequestdto.NotificationRequestDto;
import com.tekpyramid.tourmanagementcrud.notification.email.EmailService;
import com.tekpyramid.tourmanagementcrud.notification.entity.Notification;
import com.tekpyramid.tourmanagementcrud.notification.repository.NotificationRepository;
import com.tekpyramid.tourmanagementcrud.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailService emailService; //

    @Override
    public void sendNotification(NotificationRequestDto dto) {

        Notification notification = Notification.builder()
                .userId(dto.getUserId())
                .recipientEmail(dto.getRecipientEmail())
                .subject(dto.getSubject())
                .message(dto.getMessage())
                .type(dto.getType())
                .referenceId(dto.getReferenceId())
                .referenceType(dto.getReferenceType())
                .channel(dto.getChannel() != null ? dto.getChannel() : "EMAIL")
                .build();

        try {
            //
            emailService.sendEmail(
                    dto.getRecipientEmail(),
                    dto.getSubject(),
                    dto.getMessage()
            );

            notification.setStatus(NotificationStatus.SENT);
            notification.setSentAt(LocalDateTime.now());

        } catch (Exception e) {
            log.error("Failed to send email to {}: {}", dto.getRecipientEmail(), e.getMessage(), e);

            notification.setStatus(NotificationStatus.FAILED);
            notification.setFailureReason(e.getMessage());
        }

        notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getUserNotificationsByEmail(String email) {
        return notificationRepository.findByRecipientEmailOrderByCreatedAtDesc(email);
    }

    @Override
    public void markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));

        notification.setIsRead(true);
        notificationRepository.save(notification);
    }
}