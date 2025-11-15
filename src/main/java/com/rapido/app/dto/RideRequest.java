package com.rapido.app.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RideRequest {
    @NotNull
    private Double pickupLat;
    @NotNull
    private Double pickupLng;
    @NotNull
    private Double dropLat;
    @NotNull
    private Double dropLng;
}
