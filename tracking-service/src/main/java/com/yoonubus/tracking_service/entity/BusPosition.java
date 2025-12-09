package com.yoonubus.tracking_service.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "bus_positions")
@CompoundIndexes({
        @CompoundIndex(name = "bus_time_idx", def = "{'busId': 1, 'timestamp': -1}")
})
public class BusPosition {

    @Id
    private String id;

    private Long busId;

    private Double latitude;

    private Double longitude;

    private LocalDateTime timestamp = LocalDateTime.now();
}
