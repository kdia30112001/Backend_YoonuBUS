package com.yoonubus.tracking_service.repository;

import com.yoonubus.tracking_service.entity.BusPosition;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface BusPositionRepository extends MongoRepository<BusPosition, String> {

    // Dernières 10 positions d’un bus
    List<BusPosition> findTop10ByBusIdOrderByTimestampDesc(Long busId);
}
