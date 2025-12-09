package com.yoonubus.tracking_service.service;

import com.yoonubus.tracking_service.dto.PositionCreateRequest;
import com.yoonubus.tracking_service.entity.BusPosition;

import java.util.List;

public interface TrackingService {

    BusPosition savePosition(PositionCreateRequest request);

    List<BusPosition> getRecentPositions(Long busId);
}
