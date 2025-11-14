package com.example.cab_booking;

import com.example.cab_booking.entity.User;
import com.example.cab_booking.entity.UserRole;
import com.example.cab_booking.jwt.JwtUtil;
import com.example.cab_booking.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class CabBookingApplication {

    private final UserRepository userRepository;

    public CabBookingApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @PostConstruct
    public void postConstruct() {

        User u1 = User.builder().name("Rohit Sharma").email("rohit@example.com").password("pass123")
                .phone("9991112223").role(UserRole.PASSENGER).build();
        User u2 = User.builder().name("Amit Verma").email("amit@example.com").password("pass123")
                .phone("9992223334").role(UserRole.DRIVER).build();

        userRepository.saveAll(List.of(u1, u2));
    }

    public static void main(String[] args) {
        SpringApplication.run(CabBookingApplication.class, args);
    }

}
