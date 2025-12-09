package com.yoonubus.bus_service.repositories;

import com.yoonubus.bus_service.entities.Chauffeur;
import com.yoonubus.bus_service.enums.EtatChauffeur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChauffeurRepository extends JpaRepository<Chauffeur, Long> {
    List<Chauffeur> findByStatut(EtatChauffeur statut);
}
