package com.yoonubus.bus_service.entities;

import com.yoonubus.bus_service.enums.IncidentPriorite;
import com.yoonubus.bus_service.enums.IncidentStatut;
import com.yoonubus.bus_service.enums.TypeIncident;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "incident")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @ManyToOne
    @JoinColumn(name = "chauffeur_id")
    private Chauffeur chauffeur;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TypeIncident type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private IncidentPriorite priorite;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private IncidentStatut statut;

    @Column(nullable = false, length = 255)
    private String description;

    private LocalDateTime dateCreation;

    private LocalDateTime dateResolution;

    @Column(length = 500)
    private String reponseRegulateur;
}
