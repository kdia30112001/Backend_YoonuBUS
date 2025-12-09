package com.yoonubus.notification_service.dto;

import com.yoonubus.notification_service.enums.CanalNotification;
import com.yoonubus.notification_service.enums.NotificationType;
import com.yoonubus.notification_service.enums.RoleDestinataire;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotificationCreateRequest {

    @NotBlank
    private String titre;

    @NotBlank
    private String message;

    @NotNull
    private NotificationType type;

    @NotNull
    private RoleDestinataire roleDestinataire;

    @NotNull
    private Long destinataireId;

    @NotNull
    private CanalNotification canal;

    private Long referenceId;
    private String referenceType;
}
