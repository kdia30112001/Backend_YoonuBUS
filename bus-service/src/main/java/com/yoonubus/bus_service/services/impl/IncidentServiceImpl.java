package com.yoonubus.bus_service.services.impl;

import com.yoonubus.bus_service.dto.IncidentDto;
import com.yoonubus.bus_service.entities.Incident;
import com.yoonubus.bus_service.enums.IncidentStatut;
import com.yoonubus.bus_service.exceptions.ResourceNotFoundException;
import com.yoonubus.bus_service.mapper.IncidentMapper;
import com.yoonubus.bus_service.repositories.IncidentRepository;
import com.yoonubus.bus_service.services.IncidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IncidentServiceImpl implements IncidentService {

    private final IncidentRepository incidentRepository;
    private final IncidentMapper incidentMapper;

    @Override
    public List<IncidentDto> getAll(IncidentStatut statut) {
        List<Incident> incidents = (statut == null)
                ? incidentRepository.findAll()
                : incidentRepository.findByStatut(statut);

        return incidents.stream()
                .map(incidentMapper::toResponseDto)
                .toList();
    }

    @Override
    public IncidentDto setResolved(Long id, String reponseRegulateur) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incident introuvable"));
        incident.setStatut(IncidentStatut.RESOLU);
        incident.setDateResolution(LocalDateTime.now());
        incident.setReponseRegulateur(reponseRegulateur);

        return incidentMapper.toResponseDto(incidentRepository.save(incident));
    }
}
