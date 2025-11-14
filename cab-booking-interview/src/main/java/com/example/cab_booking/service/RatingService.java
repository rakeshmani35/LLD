package com.example.cab_booking.service;

import com.example.cab_booking.entity.Rating;
import com.example.cab_booking.entity.Ride;
import com.example.cab_booking.entity.User;
import com.example.cab_booking.repository.RatingRepository;
import com.example.cab_booking.repository.RideRepository;
import com.example.cab_booking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepo;
    private final RideRepository rideRepo;
    private final UserRepository userRepo;

    public Rating rateRide(Long rideId, Long passengerId, int score, String comment) {
        Ride ride = rideRepo.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));
        User passenger = userRepo.findById(passengerId)
                .orElseThrow(() -> new IllegalArgumentException("Passenger not found"));

        Rating rating = new Rating();
        rating.setRide(ride);
        rating.setPassenger(passenger);
        rating.setDriver(ride.getDriver());
        rating.setScore(score);
        rating.setComment(comment);
        return ratingRepo.save(rating);
    }
}

