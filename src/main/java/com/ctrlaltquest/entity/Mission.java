package com.ctrlaltquest.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.LocalDateTime;

@Entity
@Table(name = "missions")
@Data
public class Mission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String title;

    private String category;

    private String difficulty;

    private Integer xpReward;

    private Integer coinReward;

    private String triggerType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb", nullable = false)
    private String conditions;  // JSON como String, parsea con ObjectMapper

    private Boolean isManual = false;

    private Boolean isDaily = false;

    private Boolean isWeekly = false;

    private Integer progress = 0;

    private Boolean completed = false;

    private LocalDateTime completedAt;

    private LocalDateTime createdAt = LocalDateTime.now();
}