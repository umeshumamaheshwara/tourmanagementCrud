package com.tekpyramid.tourmanagementcrud.notification.service;

import com.tekpyramid.tourmanagementcrud.notification.dto.notificationrequestdto.NotificationRequestDto;
import com.tekpyramid.tourmanagementcrud.notification.entity.Notification;

import java.util.List;

public interface NotificationService {

    void sendNotification(NotificationRequestDto dto);

    List<Notification> getUserNotificationsByEmail(String email);

    void markAsRead(Long id);
}