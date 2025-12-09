package com.yoonubus.bus_service.mapper;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.IncidentDto;
import com.yoonubus.bus_service.entities.Affectation;
import com.yoonubus.bus_service.entities.Incident;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AffectationMapper {
    AffectationDto toResponseDto(Affectation affectation);
//    @Mapping(target = "busId", source = "busId")
//    @Mapping(target = "busImmatriculation", source = "busImmatriculation")
//    @Mapping(target = "chauffeurId", source = "chauffeurId")
//    @Mapping(target = "chauffeurNomComplet",
//            expression = "java(affectation.getChauffeur().getPrenom() + \" \" + affectation.getChauffeur().getNom())")
    Affectation toAffectation(AffectationDto affectationDto);

}
