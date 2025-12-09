package com.yoonubus.bus_service.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "affectation")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Affectation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "bus_id")
    private Bus bus;

    @ManyToOne(optional = false)
    @JoinColumn(name = "chauffeur_id")
    private Chauffeur chauffeur;

    @Column(nullable = false, length = 120)
    private String receveurNom;        // simplifié pour ce microservice

    @Column(nullable = false, length = 50)
    private String ligne;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    @Column(nullable = false)
    private boolean active;
}
