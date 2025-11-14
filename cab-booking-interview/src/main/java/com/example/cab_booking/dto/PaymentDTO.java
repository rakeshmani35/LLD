package com.example.cab_booking.dto;

import com.example.cab_booking.entity.PaymentMethod;
import lombok.Data;

@Data
public class PaymentDTO {
    private Long rideId;
    private double amount;
    private PaymentMethod method;
}
