package com.yoonubus.bus_service.mapper;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.ChauffeurDto;
import com.yoonubus.bus_service.entities.Affectation;
import com.yoonubus.bus_service.entities.Chauffeur;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = { PermisMapper.class })
public interface ChauffeurMapper {

    Chauffeur toChauffeur(ChauffeurDto chauffeurDto);
//
//    @Mapping(target = "affectations", source = "affectations")
//    @Mapping(target = "incidents", source = "incidents")
    ChauffeurDto toResponseDto(Chauffeur chauffeur);

}
