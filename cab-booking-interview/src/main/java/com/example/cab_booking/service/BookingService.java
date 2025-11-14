package com.example.cab_booking.service;

import com.example.cab_booking.entity.*;
import com.example.cab_booking.repository.RideRepository;
import com.example.cab_booking.repository.RideRequestRepository;
import com.example.cab_booking.repository.UserRepository;
import com.example.cab_booking.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private static final Logger logger = LoggerFactory.getLogger(BookingService.class);

    private final RideRequestRepository rideRequestRepo;
    private final RideRepository rideRepo;
    private final UserRepository userRepo;
    private final VehicleRepository vehicleRepo;

    public RideRequest createRideRequest(Long passengerId, double pickupLat, double pickupLong,
                                         double dropLat, double dropLong, VehicleType type) {
        User passenger = userRepo.findById(passengerId)
                .orElseThrow(() -> new IllegalArgumentException("Passenger not found"));

        RideRequest req = new RideRequest();
        req.setPassenger(passenger);
        req.setPickupLat(pickupLat);
        req.setPickupLong(pickupLong);
        req.setDropLat(dropLat);
        req.setDropLong(dropLong);
        req.setPreferredType(type);
        req.setStatus(RideRequestStatus.PENDING);

        RideRequest save = rideRequestRepo.save(req);
        logger.info("Created RideRequest for passengerId {}: {}", passengerId, req);
        return save;
    }

    public Ride matchAndStartRide(Long requestId, Long driverId, Long vehicleId) {
        RideRequest req = rideRequestRepo.findById(requestId)
                .orElseThrow(() -> new IllegalArgumentException("RideRequest not found"));
        User driver = userRepo.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        Vehicle vehicle = vehicleRepo.findById(vehicleId)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        req.setStatus(RideRequestStatus.MATCHED);
        rideRequestRepo.save(req);

        Ride ride = new Ride();
        ride.setPassenger(req.getPassenger());
        ride.setDriver(driver);
        ride.setVehicle(vehicle);
        ride.setStatus(RideStatus.STARTED);
        ride.setStartTime(Instant.now());

        Ride save = rideRepo.save(ride);
        logger.info("Matched RideRequest {} with driverId {} and vehicleId {}", requestId, driverId, vehicleId);
        return save;
    }

    public Ride completeRide(Long rideId, double distanceKm, double fare) {
        Ride ride = rideRepo.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        ride.setStatus(RideStatus.COMPLETED);
        ride.setDistanceKm(distanceKm);
        ride.setFare(fare);
        ride.setEndTime(Instant.now());

        Ride save = rideRepo.save(ride);
        logger.info("Completed Ride {}: distanceKm={}, fare={}", rideId, distanceKm, fare);
        return save;
    }

    public List<Ride> getRidesByPassenger(Long passengerId) {
        return rideRepo.findByPassengerId(passengerId);
    }

    public List<Ride> getRidesByDriver(Long driverId) {
        return rideRepo.findByDriverId(driverId);
    }

}
