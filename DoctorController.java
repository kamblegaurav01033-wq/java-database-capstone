package com.project.back_end.controllers;

import com.project.back_end.services.DoctorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping("/availability/{user}/{doctorId}/{date}/{token}")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(
            @PathVariable String user,
            @PathVariable Long doctorId,
            @PathVariable String date,
            @PathVariable String token) {

        Map<String, Object> response = new HashMap<>();

        boolean isValid = service.validateToken(token, user);
        if (!isValid) {
            response.put("message", "Invalid token");
            return ResponseEntity.status(401).body(response);
        }

        Object availability = service.getDoctorAvailability(doctorId, date);
        response.put("doctorId", doctorId);
        response.put("date", date);
        response.put("availability", availability);
        return ResponseEntity.ok(response);
    }
}
