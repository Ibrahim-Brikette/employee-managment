package com.myFullstackIbrahim.employee_managment.services;

import com.myFullstackIbrahim.employee_managment.config.JwtHelper;
import com.myFullstackIbrahim.employee_managment.entities.RefreshToken;
import com.myFullstackIbrahim.employee_managment.entities.UserAccount;
import com.myFullstackIbrahim.employee_managment.repositories.RefreshTokenRepositiory;
import com.myFullstackIbrahim.employee_managment.shared.CustomResponseException;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepositiory refreshToeknRepository;
    private final JwtHelper jwtHelper;

    public String generateRefreshToken(UserAccount user) throws NoSuchAlgorithmException {
        String rawToken = jwtHelper.refreshToeknGenerator();
        String hashedToken = jwtHelper.hashRefreshToken(rawToken);
        refreshToeknRepository.save(RefreshToken.builder()
                .token(hashedToken)
                .user(user)
                .expiryAt(LocalDateTime.now().plusDays(7))
                .revoked(false)
                .build());
        return rawToken;
    }

    public boolean isValidRefreshToken(String rawToken) throws NoSuchAlgorithmException {
        RefreshToken refreshToken = refreshToeknRepository.findByToken(jwtHelper.hashRefreshToken(rawToken))
                .orElseThrow(() -> CustomResponseException.Forbidden("Refresh token not found"));
        boolean isExpired = refreshToken.getExpiryAt().isBefore(LocalDateTime.now());
        boolean isRevoked = refreshToken.isRevoked();
        return !isExpired && !isRevoked;
    }

    public UserAccount getUserByRawToken(String rawToken) throws NoSuchAlgorithmException {
        return refreshToeknRepository.findByToken(jwtHelper.hashRefreshToken(rawToken))
                .orElseThrow(() -> CustomResponseException.Forbidden("Refresh token not found"))
                .getUser();
    }

    public void revokeRefreshToken(String rawToken) throws NoSuchAlgorithmException {
        RefreshToken refreshToken = refreshToeknRepository.findByToken(jwtHelper.hashRefreshToken(rawToken))
                .orElseThrow(() -> CustomResponseException.Forbidden("Refresh token not found"));
        refreshToken.setRevoked(true);
        refreshToeknRepository.save(refreshToken);
    }

    // Option A — delete immediately, no audit trail, DB always has one row per user
    public void deleteRefreshToken(String rawToken) throws NoSuchAlgorithmException {
        refreshToeknRepository.deleteByToken(jwtHelper.hashRefreshToken(rawToken));
    }

    // Option B — runs every day at 2 AM, deletes all revoked or expired tokens
    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void cleanupExpiredTokens() {
        refreshToeknRepository.deleteByRevokedTrueOrExpiryAtBefore(LocalDateTime.now());
    }
}
