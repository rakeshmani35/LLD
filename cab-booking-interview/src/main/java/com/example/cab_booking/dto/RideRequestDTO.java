package com.example.cab_booking.dto;

import com.example.cab_booking.entity.VehicleType;
import lombok.Data;

@Data
public class RideRequestDTO {
    private Long passengerId;
    private double pickupLat;
    private double pickupLong;
    private double dropLat;
    private double dropLong;
    private VehicleType preferredType;
}
