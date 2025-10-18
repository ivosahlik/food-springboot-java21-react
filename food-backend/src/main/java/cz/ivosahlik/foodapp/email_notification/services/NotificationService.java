package cz.ivosahlik.foodapp.email_notification.services;

import cz.ivosahlik.foodapp.email_notification.dtos.NotificationDTO;

public interface NotificationService {
    void sendEmail(NotificationDTO notificationDTO);
}
