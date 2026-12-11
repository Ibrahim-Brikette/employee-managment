package com.myFullstackIbrahim.employee_managment.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.*;
import java.util.function.Function;

//
//🔑 Claim vs Payload (simple answer)
//
//👉 Payload = the whole data inside the token
//👉 Claims = the individual pieces of data inside the payload
//
//📦 Structure of a JWT
//
//A JWT looks like this:
//Header.Payload.Signature
//Header.Payload.Signature
//
//
//        | Concept        | Meaning                          |
//        | -------------- | -------------------------------- |
//        | Payload        | All data inside token            |
//        | Claim          | One field inside payload         |
//        | Claims (class) | Java object representing payload |
//🔥 Summary
//
//✔ Payload = whole JSON data
//✔ Claims = individual key-value pairs
//✔ Claims (Java class) = representation of payload
//✔ You extract claims using functions like Claims::getSubject
@Component
public class JwtHelper {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    @Value("${jwt.secret}")
    private String JWT_SECRET;

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(JWT_SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Claims extractAllClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public String extractRole(String token) {
        return extractClaim(token, claims -> claims.get("role", String.class));
    }


    //    short answer: ❌ not ideal — it’s incomplete and potentially unsafe
//
//    You’re missing the most important part of JWT validation: signature verification 🔥
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        final Date tokenExpirationDate = extractClaim(token, Claims::getExpiration);
        boolean usernameMatch = Objects.equals(username, userDetails.getUsername());
        boolean tokenIsExpired = tokenExpirationDate.before(new Date(System.currentTimeMillis()));

        return usernameMatch && !tokenIsExpired;
    }


    public String generateToken(UserDetails userDetails) {
        //empty map
        return this.generateToken(new HashMap<>(), userDetails);
    }

    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts
//                In newer JJWT versions, it's better to use:
//                .addClaims(extraClaims)
                .builder()
                .claims(extraClaims)
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
//                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 6))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 15))
                .signWith(getSignInKey())
                .compact();
    }

    public String refreshToeknGenerator() {
        byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);

    }

    public String hashRefreshToken(String token) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        return HexFormat.of().formatHex(
                digest.digest(token.getBytes(java.nio.charset.StandardCharsets.UTF_8))
        );
    }

//    //    ✅ 2. Get a CUSTOM claim (like role)

    /// /
    /// /    Since role is not a built-in method, you use:
    /// /    String role = extractClaim(token, claims -> claims.get("role", String.class));
    /// 👉 Means:
    /// Get the value of role from the token, and convert/cast it to a String”
    /// “Get role and convert it to String type”
    ///
    /// ⚠️ Why not just write "String" ?
    ///
    /// Because:
    ///
    /// "String" is just text ❌
    /// String.class is a real type reference ✅
    /// /
//    ^^

    //    🔑 Key idea: Function<Claims, T>
//
//    This is a function you pass as parameter
//
//👉 It means:
//
//    Input: Claims
//    Output: T (anything: String, Date, etc.)

}