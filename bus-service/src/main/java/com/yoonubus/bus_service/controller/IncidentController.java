package com.yoonubus.bus_service.controller;

import com.yoonubus.bus_service.dto.IncidentDto;
import com.yoonubus.bus_service.enums.IncidentStatut;
import com.yoonubus.bus_service.services.IncidentService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@RequiredArgsConstructor
public class IncidentController {

    private final IncidentService incidentService;

    @GetMapping
    public List<IncidentDto> list(@RequestParam(required = false) IncidentStatut statut) {
        return incidentService.getAll(statut);
    }

    @PostMapping("/{id}/resolve")
    public ResponseEntity<IncidentDto> resolve(@PathVariable Long id,
                                               @RequestBody ResolveRequest request) {
        return ResponseEntity.ok(incidentService.setResolved(id, request.getReponseRegulateur()));
    }

    @Data
    public static class ResolveRequest {
        @NotBlank
        private String reponseRegulateur;
    }
}
