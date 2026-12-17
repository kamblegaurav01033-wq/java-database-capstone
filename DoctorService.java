package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.models.Login;
import com.project.back_end.repositories.DoctorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DoctorService {

    private final DoctorRepository repository;
    private final TokenService tokenService;

    public DoctorService(DoctorRepository repository, TokenService tokenService) {
        this.repository = repository;
        this.tokenService = tokenService;
    }

    public List<String> getDoctorAvailability(Long doctorId, LocalDate date) {
        Doctor doctor = repository.findById(doctorId).orElseThrow();
        return doctor.getAvailableTimes();
    }

    // Q5 sathi pan lagel
    public List<String> getDoctorAvailability(Long doctorId, String date) {
        return getDoctorAvailability(doctorId, LocalDate.parse(date));
    }

    public boolean validateToken(String token, String user) {
        return tokenService.validateToken(token, user);
    }

    public ResponseEntity<Map<String, String>> validateDoctorLogin(Login login) {
        Map<String, String> response = new HashMap<>();
        Doctor doctor = repository.findByEmail(login.getEmail()).orElse(null);

        if (doctor == null || !doctor.getPhone().equals(login.getPassword())) {
            response.put("message", "Invalid email or password");
            return ResponseEntity.status(401).body(response);
        }

        String token = tokenService.generateToken(doctor.getEmail());
        response.put("message", "Login successful");
        response.put("token", token);
        return ResponseEntity.ok(response);
    }

    public List<Doctor> getAllDoctors() {
        return repository.findAll();
    }
}
