package com.example.cab_booking.dto;

import lombok.Data;

@Data
public class RatingDTO {
    private Long rideId;
    private Long passengerId;
    private int score;
    private String comment;
}
