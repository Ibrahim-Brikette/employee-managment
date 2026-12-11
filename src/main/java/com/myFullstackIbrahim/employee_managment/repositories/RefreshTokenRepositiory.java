package com.myFullstackIbrahim.employee_managment.repositories;

import com.myFullstackIbrahim.employee_managment.entities.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepositiory extends JpaRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByToken(String token);

    // Option A — delete a single token by its hashed value
    @Transactional
    void deleteByToken(String token);

    // Option B — bulk delete all revoked or expired tokens (used by the scheduled cleaner)
    @Transactional
    void deleteByRevokedTrueOrExpiryAtBefore(LocalDateTime dateTime);
}
