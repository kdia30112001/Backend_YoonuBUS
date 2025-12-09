package com.yoonubus.bus_service.services;

import com.yoonubus.bus_service.dto.BusDto;

import java.util.List;

public interface BusService {
    BusDto create(BusDto dto);
    BusDto update(Long id, BusDto dto);
    BusDto get(Long id);
    List<BusDto> getAll();
    void delete(Long id);
}
