package com.example.cab_booking.jwt;

//@Component
public class JwtUtil {

//    private final Key secretKey = Keys.hmacShaKeyFor("SuperSecretKeyForCabBookingAppJwt1234567890".getBytes());
//    private final long jwtExpirationMs = 86400000; // 1 day
//
//    public String generateToken(String username, String role) {
//        return Jwts.builder()
//                .setSubject(username)
//                .claim("role", role)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
//                .signWith(secretKey, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
//            return true;
//        } catch (JwtException e) {
//            return false;
//        }
//    }
//
//    public String extractUsername(String token) {
//        return Jwts.parserBuilder().setSigningKey(secretKey).build()
//                .parseClaimsJws(token).getBody().getSubject();
//    }
}