package com.tekpyramid.tourmanagementcrud.notification.controller;

import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import com.tekpyramid.tourmanagementcrud.notification.entity.Notification;
import com.tekpyramid.tourmanagementcrud.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;


    //  Get Notifications
    @GetMapping
    public ResponseEntity<CommonResponse> getUserNotifications(
            @AuthenticationPrincipal String username) {

        log.info("API: NotificationController.getUserNotifications(username={})", username);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommonResponse(
                        false,
                        "Notifications fetched successfully",
                        notificationService.getUserNotificationsByEmail(username)));
    }
}
