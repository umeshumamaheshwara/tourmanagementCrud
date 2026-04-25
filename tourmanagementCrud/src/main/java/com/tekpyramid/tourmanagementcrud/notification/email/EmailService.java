package com.tekpyramid.tourmanagementcrud.notification.email;

public interface EmailService {
    void sendEmail(String to, String subject, String message);
}