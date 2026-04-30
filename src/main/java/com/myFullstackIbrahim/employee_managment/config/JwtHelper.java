//package com.myFullstackIbrahim.employee_managment.config;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Objects;
//import java.util.function.Function;
//
/// /
/// /🔑 Claim vs Payload (simple answer)
/// /
/// /👉 Payload = the whole data inside the token
/// /👉 Claims = the individual pieces of data inside the payload
/// /
/// /📦 Structure of a JWT
/// /
/// /A JWT looks like this:
/// /Header.Payload.Signature
/// /Header.Payload.Signature
/// /
/// /
/// /        | Concept        | Meaning                          |
/// /        | -------------- | -------------------------------- |
/// /        | Payload        | All data inside token            |
/// /        | Claim          | One field inside payload         |
/// /        | Claims (class) | Java object representing payload |
/// /🔥 Summary
/// /
/// /✔ Payload = whole JSON data
/// /✔ Claims = individual key-value pairs
/// /✔ Claims (Java class) = representation of payload
/// /✔ You extract claims using functions like Claims::getSubject
//@Component
//public class JwtHelper {
//    @Value("${jwt.secret}")
//    private String JWT_SECRET;
//
//
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject);
//    }
//
//    //    short answer: ❌ not ideal — it’s incomplete and potentially unsafe
////
////    You’re missing the most important part of JWT validation: signature verification 🔥
//    public boolean isTokenValid(String token, UserDetails userDetails) {
//        final String username = extractUsername(token);
//        final Date tokenExpirationDate = extractClaim(token, Claims::getExpiration);
//        boolean usernameMatch = Objects.equals(username, userDetails.getUsername());
//        boolean tokenIsExpired = tokenExpirationDate.before(new Date(System.currentTimeMillis()));
//
//        return usernameMatch && !tokenIsExpired;
//    }
//
//
//    public String generateToken(UserDetails userDetails) {
//        //empty map
//        return this.generateToken(new HashMap<>(), userDetails);
//    }
//
//    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
//        return Jwts
////                In newer JJWT versions, it's better to use:
////                .addClaims(extraClaims)
//                .builder()
//                .claims(extraClaims)
//                .subject(userDetails.getUsername())
//                .issuedAt(new Date(System.currentTimeMillis()))
//                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24 * 14))
//                .signWith(getSignInKey())
//                .compact();
//    }
//
////    //    ✅ 2. Get a CUSTOM claim (like role)
//
//    /// /
//    /// /    Since role is not a built-in method, you use:
//    /// /    String role = extractClaim(token, claims -> claims.get("role", String.class));
//    /// 👉 Means:
//    /// Get the value of role from the token, and convert/cast it to a String”
//    /// “Get role and convert it to String type”
//    ///
//    /// ⚠️ Why not just write "String" ?
//    ///
//    /// Because:
//    ///
//    /// "String" is just text ❌
//    /// String.class is a real type reference ✅
//    /// /
////    ^^
//
//    //    🔑 Key idea: Function<Claims, T>
////
////    This is a function you pass as parameter
////
////👉 It means:
////
////    Input: Claims
////    Output: T (anything: String, Date, etc.)
//    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//
//    private Claims extractAllClaims(String token) {
//        return Jwts
//                .parser()
//                .verifyWith(getSignInKey())
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    private SecretKey getSignInKey() {
//        byte[] keyBytes = Decoders.BASE64.decode(JWT_SECRET);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//}