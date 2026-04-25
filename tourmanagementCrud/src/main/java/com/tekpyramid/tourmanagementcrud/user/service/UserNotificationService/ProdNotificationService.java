package com.tekpyramid.tourmanagementcrud.user.service.UserNotificationService;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class ProdNotificationService implements NotificationService {

    @Override
    public void sendNotification(String message) {
        System.out.println("Real Notification: " + message);
    }
}
