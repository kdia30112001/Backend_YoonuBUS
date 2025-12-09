package com.yoonubus.tracking_service.controller;

import com.yoonubus.tracking_service.dto.PositionCreateRequest;
import com.yoonubus.tracking_service.service.TrackingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tracking")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TrackingController {

    private final TrackingService trackingService;

    // Chauffeur ou app envoie la position actuelle du bus
    @PostMapping
    public ResponseEntity<?> addPosition(@RequestBody @Valid PositionCreateRequest req) {
        return ResponseEntity.ok(trackingService.savePosition(req));
    }

    // L’usager, ou le backoffice, récupère les dernières positions d’un bus
    @GetMapping("/{busId}")
    public ResponseEntity<?> recent(@PathVariable Long busId) {
        return ResponseEntity.ok(trackingService.getRecentPositions(busId));
    }
}
