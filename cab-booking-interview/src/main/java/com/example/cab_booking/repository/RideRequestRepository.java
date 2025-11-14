package com.example.cab_booking.repository;

import com.example.cab_booking.entity.RideRequest;
import com.example.cab_booking.entity.RideRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRequestRepository extends JpaRepository<RideRequest, Long> {
    List<RideRequest> findByStatus(RideRequestStatus status);
}

