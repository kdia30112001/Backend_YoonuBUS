package com.yoonubus.notification_service.service;

import com.yoonubus.notification_service.dto.NotificationCreateRequest;
import com.yoonubus.notification_service.dto.NotificationDto;

import java.util.List;

public interface NotificationService {

    NotificationDto envoyer(NotificationCreateRequest request);

    List<NotificationDto> getNotificationsPourDestinataire(Long destinataireId);

    List<NotificationDto> getNonLuesPourDestinataire(Long destinataireId);

    void marquerCommeLue(Long notificationId);
}
