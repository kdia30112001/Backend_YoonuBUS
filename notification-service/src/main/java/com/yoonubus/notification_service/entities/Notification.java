package com.yoonubus.notification_service.entities;

import com.yoonubus.notification_service.enums.CanalNotification;
import com.yoonubus.notification_service.enums.NotificationType;
import com.yoonubus.notification_service.enums.RoleDestinataire;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String titre;

    @Column(nullable = false, length = 500)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NotificationType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleDestinataire roleDestinataire;

    @Column(nullable = false)
    private Long destinataireId; // id de l'utilisateur ou chauffeur

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CanalNotification canal;

    private Long referenceId;      // ex: id d'incident, de trajet, etc
    private String referenceType;  // "INCIDENT", "TRAJET", etc

    @Column(nullable = false)
    private LocalDateTime dateEnvoi;

    private LocalDateTime dateLecture;

    @Column(nullable = false)
    private boolean lu;
}
