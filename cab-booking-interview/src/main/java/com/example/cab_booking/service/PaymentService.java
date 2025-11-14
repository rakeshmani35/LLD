package com.example.cab_booking.service;

import com.example.cab_booking.entity.Payment;
import com.example.cab_booking.entity.PaymentMethod;
import com.example.cab_booking.entity.PaymentStatus;
import com.example.cab_booking.entity.Ride;
import com.example.cab_booking.repository.PaymentRepository;
import com.example.cab_booking.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final RideRepository rideRepo;

    public Payment processPayment(Long rideId, double amount, PaymentMethod method) {
        Ride ride = rideRepo.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        Payment payment = new Payment();
        payment.setRide(ride);
        payment.setAmount(amount);
        payment.setMethod(method);
        payment.setStatus(PaymentStatus.SUCCESS);
        return paymentRepo.save(payment);
    }
}
