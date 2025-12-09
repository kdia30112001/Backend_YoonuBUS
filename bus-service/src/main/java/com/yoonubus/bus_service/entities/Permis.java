package com.yoonubus.bus_service.entities;

import com.yoonubus.bus_service.enums.CategoriePermis;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "permis")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Permis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CategoriePermis categorie;

    private LocalDate dateDelivrance;

    private LocalDate dateExpiration;
}
