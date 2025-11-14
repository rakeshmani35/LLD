package com.example.cab_booking.controller;

import com.example.cab_booking.dto.*;
import com.example.cab_booking.entity.Payment;
import com.example.cab_booking.entity.Rating;
import com.example.cab_booking.entity.Ride;
import com.example.cab_booking.entity.RideRequest;
import com.example.cab_booking.service.BookingService;
import com.example.cab_booking.service.PaymentService;
import com.example.cab_booking.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final BookingService bookingService;
    private final PaymentService paymentService;
    private final RatingService ratingService;

    // 1️⃣ Passenger creates ride request
    @PostMapping("/request")
    public ResponseEntity<RideRequest> createRideRequest(@RequestBody RideRequestDTO dto) {
        RideRequest request = bookingService.createRideRequest(
                dto.getPassengerId(),
                dto.getPickupLat(),
                dto.getPickupLong(),
                dto.getDropLat(),
                dto.getDropLong(),
                dto.getPreferredType()
        );
        return ResponseEntity.ok(request);
    }

    // 2️⃣ Driver accepts/matches ride
    @PostMapping("/match")
    public ResponseEntity<Ride> matchRide(@RequestBody MatchRideDTO dto) {
        Ride ride = bookingService.matchAndStartRide(
                dto.getRequestId(), dto.getDriverId(), dto.getVehicleId()
        );
        return ResponseEntity.ok(ride);
    }

    // 3️⃣ Complete ride
    @PutMapping("/complete/{rideId}")
    public ResponseEntity<Ride> completeRide(
            @PathVariable Long rideId,
            @RequestBody CompleteRideDTO dto
    ) {
        Ride ride = bookingService.completeRide(rideId, dto.getDistanceKm(), dto.getFare());
        return ResponseEntity.ok(ride);
    }

    // 4️⃣ Make payment
    @PostMapping("/payment")
    public ResponseEntity<Payment> makePayment(@RequestBody PaymentDTO dto) {
        Payment payment = paymentService.processPayment(
                dto.getRideId(), dto.getAmount(), dto.getMethod()
        );
        return ResponseEntity.ok(payment);
    }

    // 5️⃣ Add rating
    @PostMapping("/rating")
    public ResponseEntity<Rating> rateRide(@RequestBody RatingDTO dto) {
        Rating rating = ratingService.rateRide(
                dto.getRideId(), dto.getPassengerId(), dto.getScore(), dto.getComment()
        );
        return ResponseEntity.ok(rating);
    }

    // 6️⃣ Get passenger ride history
    @GetMapping("/passenger/{passengerId}")
    public ResponseEntity<List<Ride>> getRidesByPassenger(@PathVariable Long passengerId) {
        return ResponseEntity.ok(bookingService.getRidesByPassenger(passengerId));
    }

    // 7️⃣ Get driver ride history
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<Ride>> getRidesByDriver(@PathVariable Long driverId) {
        return ResponseEntity.ok(bookingService.getRidesByDriver(driverId));
    }
}