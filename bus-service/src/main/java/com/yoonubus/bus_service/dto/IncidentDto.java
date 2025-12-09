package com.yoonubus.bus_service.dto;

import com.yoonubus.bus_service.enums.IncidentPriorite;
import com.yoonubus.bus_service.enums.IncidentStatut;
import com.yoonubus.bus_service.enums.TypeIncident;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IncidentDto {
    private Long id;
    private Long busId;
    private String busImmatriculation;
    private Long chauffeurId;
    private String chauffeurNomComplet;
    private TypeIncident type;
    private IncidentPriorite priorite;
    private IncidentStatut statut;
    private String description;
    private LocalDateTime dateCreation;
    private LocalDateTime dateResolution;
    private String reponseRegulateur;
}
