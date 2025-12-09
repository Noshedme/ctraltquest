package com.ctrlaltquest.controller;

import com.ctrlaltquest.entity.Mission;
import com.ctrlaltquest.service.MissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/missions")
public class MissionController {
    @Autowired
    private MissionService missionService;

    @PostMapping
    public ResponseEntity<Mission> create(@RequestBody Mission mission) {
        return ResponseEntity.ok(missionService.createMission(mission));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Mission>> getActive(@PathVariable Long userId) {
        // Asumir user from security context
        return ResponseEntity.ok(missionService.getActiveMissions(null));  // Adjust
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Void> complete(@PathVariable Long id) {
        missionService.completeMission(id);
        return ResponseEntity.ok().build();
    }
}