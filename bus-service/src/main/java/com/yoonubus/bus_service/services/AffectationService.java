package com.yoonubus.bus_service.services;

import com.yoonubus.bus_service.dto.AffectationDto;
import com.yoonubus.bus_service.dto.CreateAffectationRequest;

import java.util.List;

public interface AffectationService {
    AffectationDto create(CreateAffectationRequest request);
    List<AffectationDto> getActives();
}
