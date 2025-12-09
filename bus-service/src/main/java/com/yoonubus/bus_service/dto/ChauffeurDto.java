package com.yoonubus.bus_service.dto;

import com.yoonubus.bus_service.enums.EtatChauffeur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChauffeurDto {
    private Long id;
    private String prenom;
    private String nom;
    private String telephone;
    private EtatChauffeur statut;
    private PermisDto permis;
}
