package com.ctrlaltquest.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String avatar;
    private Integer level;
    private Integer currentXp;
    private Integer coins;
    // Agrega más campos no sensibles
}