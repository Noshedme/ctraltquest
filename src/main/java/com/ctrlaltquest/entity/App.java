package com.ctrlaltquest.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "apps")
@Data
public class App {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category;

    private String executablePath;

    private Boolean isProductive = true;
}