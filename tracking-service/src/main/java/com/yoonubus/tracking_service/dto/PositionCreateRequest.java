package com.yoonubus.tracking_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PositionCreateRequest {

    @NotNull(message = "L'id du bus est obligatoire")
    private Long busId;

    @NotNull(message = "La latitude est obligatoire")
    private Double latitude;

    @NotNull(message = "La longitude est obligatoire")
    private Double longitude;
}
