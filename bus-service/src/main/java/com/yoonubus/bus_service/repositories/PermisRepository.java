package com.yoonubus.bus_service.repositories;

import com.yoonubus.bus_service.entities.Permis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermisRepository extends JpaRepository<Permis, Long> {
    Optional<Permis> findByNumero(String numero);
}
