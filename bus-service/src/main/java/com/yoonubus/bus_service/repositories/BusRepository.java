package com.yoonubus.bus_service.repositories;

import com.yoonubus.bus_service.entities.Bus;
import com.yoonubus.bus_service.enums.EtatBus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
    Optional<Bus> findByImmatriculation(String immatriculation);
    List<Bus> findByEtat(EtatBus etat);
}
