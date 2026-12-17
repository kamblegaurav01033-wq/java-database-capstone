package com.project.back_end.controllers;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @PostMapping
    public Map<String, String> create(@RequestBody Map<String, String> body) {
        return Map.of("message", "Prescription created for appointment " + body.get("appointmentId"));
    }

    @GetMapping("/patient/{patientId}")
    public List<Map<String, String>> getByPatient(@PathVariable Long patientId) {
        return List.of(
            Map.of("patientId", patientId.toString(), "medicine", "Paracetamol", "dosage", "1-0-1")
        );
    }
}
