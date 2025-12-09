package com.yoonubus.notification_service.service.impl;

import com.yoonubus.notification_service.dto.NotificationCreateRequest;
import com.yoonubus.notification_service.dto.NotificationDto;
import com.yoonubus.notification_service.entities.Notification;
import com.yoonubus.notification_service.repository.NotificationRepository;
import com.yoonubus.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    private NotificationDto toDto(Notification entity) {
        NotificationDto dto = new NotificationDto();
        dto.setId(entity.getId());
        dto.setTitre(entity.getTitre());
        dto.setMessage(entity.getMessage());
        dto.setType(entity.getType());
        dto.setRoleDestinataire(entity.getRoleDestinataire());
        dto.setDestinataireId(entity.getDestinataireId());
        dto.setCanal(entity.getCanal());
        dto.setReferenceId(entity.getReferenceId());
        dto.setReferenceType(entity.getReferenceType());
        dto.setDateEnvoi(entity.getDateEnvoi());
        dto.setDateLecture(entity.getDateLecture());
        dto.setLu(entity.isLu());
        return dto;
    }

    @Override
    public NotificationDto envoyer(NotificationCreateRequest request) {
        Notification notification = Notification.builder()
                .titre(request.getTitre())
                .message(request.getMessage())
                .type(request.getType())
                .roleDestinataire(request.getRoleDestinataire())
                .destinataireId(request.getDestinataireId())
                .canal(request.getCanal())
                .referenceId(request.getReferenceId())
                .referenceType(request.getReferenceType())
                .dateEnvoi(LocalDateTime.now())
                .lu(false)
                .build();

        Notification saved = notificationRepository.save(notification);
        return toDto(saved);
    }

    @Override
    public List<NotificationDto> getNotificationsPourDestinataire(Long destinataireId) {
        return notificationRepository.findByDestinataireIdOrderByDateEnvoiDesc(destinataireId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public List<NotificationDto> getNonLuesPourDestinataire(Long destinataireId) {
        return notificationRepository.findByDestinataireIdAndLuFalseOrderByDateEnvoiDesc(destinataireId)
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public void marquerCommeLue(Long notificationId) {
        Notification notif = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification introuvable"));
        notif.setLu(true);
        notif.setDateLecture(LocalDateTime.now());
        notificationRepository.save(notif);
    }
}
