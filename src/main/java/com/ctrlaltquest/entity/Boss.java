package com.ctrlaltquest.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bosses")
@Data
public class Boss {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private String mechanic;

    @Column(nullable = false)
    private Integer hp;

    private String spawnReason;

    private Integer xpReward;

    private Integer coinReward;
}