package com.yoonubus.bus_service.entities;

import com.yoonubus.bus_service.enums.EtatChauffeur;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "chauffeur")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Chauffeur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String prenom;

    @Column(nullable = false, length = 60)
    private String nom;

    @Column(length = 20)
    private String telephone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EtatChauffeur statut;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "permis_id")
    private Permis permis;

    @OneToMany(mappedBy = "chauffeur")
    private List<Affectation> affectations;

    @OneToMany(mappedBy = "chauffeur")
    private List<Incident> incidents;
}
