package com.yoonubus.bus_service.entities;

import com.yoonubus.bus_service.enums.EtatBus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "bus")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String immatriculation;

    @Column(length = 10)
    private String numeroBus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EtatBus etat;

    @Column(length = 100)
    private String positionGps;

    @OneToMany(mappedBy = "bus")
    private List<Affectation> affectations;

    @OneToMany(mappedBy = "bus")
    private List<Incident> incidents;
}
