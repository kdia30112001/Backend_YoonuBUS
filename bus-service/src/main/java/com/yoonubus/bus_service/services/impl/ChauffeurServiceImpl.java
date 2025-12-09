package com.yoonubus.bus_service.services.impl;

import com.yoonubus.bus_service.dto.ChauffeurDto;
import com.yoonubus.bus_service.entities.Chauffeur;
import com.yoonubus.bus_service.enums.EtatChauffeur;
import com.yoonubus.bus_service.exceptions.ResourceNotFoundException;
import com.yoonubus.bus_service.mapper.ChauffeurMapper;
import com.yoonubus.bus_service.repositories.ChauffeurRepository;
import com.yoonubus.bus_service.services.ChauffeurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChauffeurServiceImpl implements ChauffeurService {

    private final ChauffeurRepository chauffeurRepository;
    private final ChauffeurMapper chauffeurMapper;

    @Override
    public ChauffeurDto create(ChauffeurDto dto) {
        Chauffeur chauffeur = chauffeurMapper.toChauffeur(dto);
        return chauffeurMapper.toResponseDto(chauffeurRepository.save(chauffeur));
    }

    @Override
    public ChauffeurDto update(Long id, ChauffeurDto dto) {
        Chauffeur chauffeur = chauffeurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chauffeur introuvable"));

        chauffeur.setPrenom(dto.getPrenom());
        chauffeur.setNom(dto.getNom());
        chauffeur.setTelephone(dto.getTelephone());
        chauffeur.setStatut(dto.getStatut());

        return chauffeurMapper.toResponseDto(chauffeurRepository.save(chauffeur));
    }

    @Override
    public ChauffeurDto get(Long id) {
        return chauffeurRepository.findById(id)
                .map(chauffeurMapper::toResponseDto)
                .orElseThrow(() -> new ResourceNotFoundException("Chauffeur introuvable"));
    }

    @Override
    public List<ChauffeurDto> getAll() {
        return chauffeurRepository.findAll()
                .stream()
                .map(chauffeurMapper::toResponseDto)
                .toList();
    }

    @Override
    public List<ChauffeurDto> getAvailable() {
        return chauffeurRepository.findByStatut(EtatChauffeur.EN_LIGNE)
                .stream()
                .map(chauffeurMapper::toResponseDto)
                .toList();
    }

    @Override
    public void delete(Long id) {
        chauffeurRepository.deleteById(id);
    }
}
