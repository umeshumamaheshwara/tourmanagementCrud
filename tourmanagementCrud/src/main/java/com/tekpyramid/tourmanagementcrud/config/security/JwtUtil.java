package com.tekpyramid.tourmanagementcrud.config.security;

import com.tekpyramid.tourmanagementcrud.user.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

//helper class

public final class JwtUtil {

    private static final String SECRET = "THIS_IS_A_256_BIT_SECRET_KEY_FOR_TOURCRUD_PROJECT";

    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8)); //



    private JwtUtil() {

    }

    public static String generateToken(User user) {

        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", user.getRole().name())
                .claim("type", "USER")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 24 hours
                .signWith(KEY)
                .compact();
    }

    // Validate Token (used in filter)
    public static Claims validateAndGetClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}