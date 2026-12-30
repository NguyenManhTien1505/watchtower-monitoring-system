
package com.watchtower.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/monitoring")
public class MonitoringController {

    @GetMapping("/info")
    public Map<String, Object> getMonitoringInfo() {

        return Map.of(
            "application", "WatchTower",
            "status", "RUNNING",
            "version", "1.0.0",
            "timestamp", Instant.now().toString()
        );
    }
}