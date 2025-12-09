package com.yoonubus.bus_service.services;

import com.yoonubus.bus_service.dto.IncidentDto;
import com.yoonubus.bus_service.enums.IncidentStatut;

import java.util.List;

public interface IncidentService {
    List<IncidentDto> getAll(IncidentStatut statut);
    IncidentDto setResolved(Long id, String reponseRegulateur);
}
