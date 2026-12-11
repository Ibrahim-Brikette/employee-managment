package com.myFullstackIbrahim.employee_managment.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RefreshToken {


    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    private UUID id;
    @Column(name = "token", unique = true, nullable = false, length = 512)
    private String token;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;
    @Column(nullable = false)
    private LocalDateTime expiryAt;
    @Column(name = "revoked", columnDefinition = "BOOLEAN DEFAULT FALSE", nullable = false)
    private boolean revoked;

}
