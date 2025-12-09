package com.ctrlaltquest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ctrlaltquest.entity.UserBossEncounter;
import com.ctrlaltquest.service.BossService;

@RestController
@RequestMapping("/api/bosses")
public class BossController {
    @Autowired
    private BossService bossService;

    @PostMapping("/spawn/{userId}/{bossId}")
    public ResponseEntity<UserBossEncounter> spawn(@PathVariable Long userId, @PathVariable Long bossId) {
        return ResponseEntity.ok(bossService.spawnBoss(userId, bossId));
    }

    @PostMapping("/defeat/{encounterId}")
    public ResponseEntity<Void> defeat(@PathVariable Long encounterId) {
        bossService.defeatBoss(encounterId);
        return ResponseEntity.ok().build();
    }
}