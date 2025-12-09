package com.yoonubus.bus_service.dto;

import com.yoonubus.bus_service.enums.EtatBus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BusDto {
    private Long id;
    private String immatriculation;
    private String numeroBus;
    private EtatBus etat;
    private String positionGps;
}
