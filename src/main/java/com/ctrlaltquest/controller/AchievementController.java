package com.ctrlaltquest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ctrlaltquest.service.AchievementService;

@RestController
@RequestMapping("/api/achievements")
public class AchievementController {
    @Autowired
    private AchievementService achievementService;

    @PostMapping("/unlock/{userId}/{achievementId}")
    public ResponseEntity<Void> unlock(@PathVariable Long userId, @PathVariable Long achievementId) {
        // Get user from context
        achievementService.unlockAchievement(null, achievementId);
        return ResponseEntity.ok().build();
    }
}