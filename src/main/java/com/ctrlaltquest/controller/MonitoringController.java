package com.ctrlaltquest.controller;

import com.ctrlaltquest.service.MonitoringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/monitoring")
public class MonitoringController {
    @Autowired
    private MonitoringService monitoringService;

    @GetMapping("/active-app")
    public ResponseEntity<String> getActiveApp() {
        return ResponseEntity.ok(monitoringService.getActiveApp());
    }
}