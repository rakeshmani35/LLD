package com.example.cab_booking.controller;

//@RestController
//@RequestMapping("/api/auth")
//@RequiredArgsConstructor
//@Tag(name = "Authentication", description = "Endpoints for login and JWT token generation")
public class AuthController {
//
//    private final UserRepository userRepository;
//    private final JwtUtil jwtUtil;
//
//
//    @Operation(summary = "Login", description = "Authenticates user and returns JWT token.")
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestParam String email, @RequestParam String password) {
//        Optional<User> userOpt = userRepository.findByEmail(email);
//        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
//            User user = userOpt.get();
//            String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
//            return ResponseEntity.ok("Bearer " + token);
//        }
//        return ResponseEntity.status(401).body("Invalid credentials");
//    }
}