package com.yoonubus.bus_service.mapper;

import com.yoonubus.bus_service.dto.IncidentDto;
import com.yoonubus.bus_service.entities.Incident;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IncidentMapper {
    IncidentDto toResponseDto(Incident incident);
//    @Mapping(target = "busId", source = "busId")
//    @Mapping(target = "busImmatriculation", source = "busImmatriculation")
//    @Mapping(target = "chauffeurId", source = "chauffeurId")
//    @Mapping(target = "chauffeurNomComplet",
//            expression = "java(incident.getChauffeur() != null ? incident.getChauffeur().getPrenom() + \" \" + incident.getChauffeur().getNom() : null)")
    Incident toIncident(IncidentDto incidentDto);
}
