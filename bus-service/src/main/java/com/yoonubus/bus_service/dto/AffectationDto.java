package com.yoonubus.bus_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AffectationDto {
    private Long id;
    private Long busId;
    private String busImmatriculation;
    private Long chauffeurId;
    private String chauffeurNomComplet;
    private String receveurNom;
    private String ligne;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private boolean active;
}
