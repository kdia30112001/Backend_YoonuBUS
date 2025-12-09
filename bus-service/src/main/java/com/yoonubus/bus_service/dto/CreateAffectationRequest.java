package com.yoonubus.bus_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAffectationRequest {

    @NotNull
    private Long busId;

    @NotNull
    private Long chauffeurId;

    @NotBlank
    private String receveurNom;

    @NotBlank
    private String ligne;
}
