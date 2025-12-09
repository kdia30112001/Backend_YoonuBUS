package com.yoonubus.bus_service.mapper;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.PermisDto;
import com.yoonubus.bus_service.entities.Affectation;
import com.yoonubus.bus_service.entities.Permis;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermisMapper {
    PermisDto toResponseDto(Permis permis);
    Permis toAffectation(PermisDto permisDto);
}
