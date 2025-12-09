package com.yoonubus.bus_service.repositories;

import com.yoonubus.bus_service.entities.Affectation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AffectationRepository extends JpaRepository<Affectation, Long> {
    List<Affectation> findByActiveTrue();
}
