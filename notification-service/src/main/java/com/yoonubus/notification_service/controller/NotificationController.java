package com.yoonubus.notification_service.controller;

import com.yoonubus.notification_service.dto.NotificationCreateRequest;
import com.yoonubus.notification_service.dto.NotificationDto;
import com.yoonubus.notification_service.service.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // Créer/envoyer une notification
    @PostMapping
    public ResponseEntity<NotificationDto> envoyer(@Valid @RequestBody NotificationCreateRequest request) {
        return ResponseEntity.ok(notificationService.envoyer(request));
    }

    // Toutes les notifications d'un destinataire
    @GetMapping
    public ResponseEntity<List<NotificationDto>> getPourDestinataire(
            @RequestParam Long destinataireId,
            @RequestParam(required = false, defaultValue = "false") boolean seulementNonLues
    ) {
        List<NotificationDto> result = seulementNonLues
                ? notificationService.getNonLuesPourDestinataire(destinataireId)
                : notificationService.getNotificationsPourDestinataire(destinataireId);
        return ResponseEntity.ok(result);
    }

    // Marquer comme lue
    @PostMapping("/{id}/marquer-lue")
    public ResponseEntity<Void> marquerCommeLue(@PathVariable Long id) {
        notificationService.marquerCommeLue(id);
        return ResponseEntity.noContent().build();
    }
}
