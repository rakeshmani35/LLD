package com.example.cab_booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class RideRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "passenger_id")
    private User passenger;

    private double pickupLat;
    private double pickupLong;
    private double dropLat;
    private double dropLong;

    @Enumerated(EnumType.STRING)
    private VehicleType preferredType;

    @Enumerated(EnumType.STRING)
    private RideRequestStatus status; // PENDING, MATCHED, CANCELLED
}
