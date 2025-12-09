package com.yoonubus.bus_service.services.impl;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.CreateAffectationRequest;
import com.yoonubus.bus_service.entities.Affectation;
import com.yoonubus.bus_service.entities.Bus;
import com.yoonubus.bus_service.entities.Chauffeur;
import com.yoonubus.bus_service.exceptions.ResourceNotFoundException;
import com.yoonubus.bus_service.mapper.AffectationMapper;
import com.yoonubus.bus_service.repositories.AffectationRepository;
import com.yoonubus.bus_service.repositories.BusRepository;
import com.yoonubus.bus_service.repositories.ChauffeurRepository;
import com.yoonubus.bus_service.services.AffectationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AffectationServiceImpl implements AffectationService {

    private final AffectationRepository affectationRepository;
    private final BusRepository busRepository;
    private final ChauffeurRepository chauffeurRepository;
    private final AffectationMapper affectationMapper;

    @Override
    public AffectationDto create(CreateAffectationRequest request) {
        Bus bus = busRepository.findById(request.getBusId())
                .orElseThrow(() -> new ResourceNotFoundException("Bus introuvable"));

        Chauffeur chauffeur = chauffeurRepository.findById(request.getChauffeurId())
                .orElseThrow(() -> new ResourceNotFoundException("Chauffeur introuvable"));

        Affectation affectation = Affectation.builder()
                .bus(bus)
                .chauffeur(chauffeur)
                .receveurNom(request.getReceveurNom())
                .ligne(request.getLigne())
                .dateDebut(LocalDateTime.now())
                .active(true)
                .build();

        Affectation saved = affectationRepository.save(affectation);
        return affectationMapper.toResponseDto(saved);
    }

    @Override
    public List<AffectationDto> getActives() {
        return affectationRepository.findByActiveTrue()
                .stream()
                .map(affectationMapper::toResponseDto)
                .toList();
    }
}
