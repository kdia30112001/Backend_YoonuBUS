package com.yoonubus.notification_service.dto;

import com.yoonubus.notification_service.enums.CanalNotification;
import com.yoonubus.notification_service.enums.NotificationType;
import com.yoonubus.notification_service.enums.RoleDestinataire;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationDto {
    private Long id;
    private String titre;
    private String message;
    private NotificationType type;
    private RoleDestinataire roleDestinataire;
    private Long destinataireId;
    private CanalNotification canal;
    private Long referenceId;
    private String referenceType;
    private LocalDateTime dateEnvoi;
    private LocalDateTime dateLecture;
    private boolean lu;
}
