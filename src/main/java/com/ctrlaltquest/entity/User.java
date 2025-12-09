package com.ctrlaltquest.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.Duration;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String avatar;

    @ManyToOne
    @JoinColumn(name = "selected_class_id")
    private Class selectedClass;

    private Integer level = 1;

    private Integer currentXp = 0;

    private Integer totalXp = 0;

    private Integer coins = 0;

    private Integer healthStreak = 0;

    private Duration totalPlayTime = Duration.ZERO;

    private LocalDateTime lastSync = LocalDateTime.now();

    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();
}