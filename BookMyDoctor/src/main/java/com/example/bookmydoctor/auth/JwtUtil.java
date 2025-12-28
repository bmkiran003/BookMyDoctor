package com.example.bookmydoctor.auth;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.security.Key;

public class JwtUtil {

    private static final Key key =
        Keys.hmacShaKeyFor("bookmydoctorsecretkeybookmydoctorsecretkey".getBytes());

    public static Claims validateToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
