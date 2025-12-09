package com.yoonubus.tracking_service.service.impl;

import com.yoonubus.tracking_service.dto.PositionCreateRequest;
import com.yoonubus.tracking_service.entity.BusPosition;
import com.yoonubus.tracking_service.repository.BusPositionRepository;
import com.yoonubus.tracking_service.service.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackingServiceImpl implements TrackingService {

    private final BusPositionRepository repository;

    @Override
    public BusPosition savePosition(PositionCreateRequest request) {
        BusPosition pos = new BusPosition();
        pos.setBusId(request.getBusId());
        pos.setLatitude(request.getLatitude());
        pos.setLongitude(request.getLongitude());
        // timestamp est mis par défaut dans l'entité
        return repository.save(pos);
    }

    @Override
    public List<BusPosition> getRecentPositions(Long busId) {
        return repository.findTop10ByBusIdOrderByTimestampDesc(busId);
    }
}
