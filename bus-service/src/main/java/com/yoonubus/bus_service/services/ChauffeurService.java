package com.yoonubus.bus_service.services;

import com.yoonubus.bus_service.dto.ChauffeurDto;

import java.util.List;

public interface ChauffeurService {
    ChauffeurDto create(ChauffeurDto dto);
    ChauffeurDto update(Long id, ChauffeurDto dto);
    ChauffeurDto get(Long id);
    List<ChauffeurDto> getAll();
    List<ChauffeurDto> getAvailable();
    void delete(Long id);
}
