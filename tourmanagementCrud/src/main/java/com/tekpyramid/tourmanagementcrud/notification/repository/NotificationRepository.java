package com.tekpyramid.tourmanagementcrud.notification.repository;

import com.tekpyramid.tourmanagementcrud.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {


    List<Notification> findByRecipientEmailOrderByCreatedAtDesc(String email);
}
