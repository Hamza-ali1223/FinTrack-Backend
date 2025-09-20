package dev.fintrack_Backend.controllers;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.lang.management.RuntimeMXBean;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HeathController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> getHealth() {
        Map<String, Object> healthInfo = new HashMap<>();

        // Application Status
        healthInfo.put("status", "UP");
        healthInfo.put("message", "Application is running smoothly.");

        // Runtime Information
        RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
        healthInfo.put("jvmStartTime", runtimeMXBean.getStartTime());
        healthInfo.put("jvmUptime", runtimeMXBean.getUptime());
        healthInfo.put("jvmVersion", System.getProperty("java.version"));

        // Operating System Information
        OperatingSystemMXBean osMXBean = ManagementFactory.getOperatingSystemMXBean();
        healthInfo.put("osName", osMXBean.getName());
        healthInfo.put("osVersion", osMXBean.getVersion());
        healthInfo.put("osArch", osMXBean.getArch());
        healthInfo.put("availableProcessors", osMXBean.getAvailableProcessors());

        // Memory Information
        Runtime runtime = Runtime.getRuntime();
        healthInfo.put("totalMemory", runtime.totalMemory());
        healthInfo.put("freeMemory", runtime.freeMemory());
        healthInfo.put("maxMemory", runtime.maxMemory());

        return new ResponseEntity<>(healthInfo, HttpStatus.OK);
    }
}