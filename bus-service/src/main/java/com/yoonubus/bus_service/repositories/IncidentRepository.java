package com.yoonubus.bus_service.repositories;

import com.yoonubus.bus_service.entities.Incident;
import com.yoonubus.bus_service.enums.IncidentStatut;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findByStatut(IncidentStatut statut);
}
