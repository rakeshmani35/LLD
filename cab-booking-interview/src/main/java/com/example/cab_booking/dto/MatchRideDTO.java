package com.example.cab_booking.dto;

import lombok.Data;

@Data
public class MatchRideDTO {
    private Long requestId;
    private Long driverId;
    private Long vehicleId;
}