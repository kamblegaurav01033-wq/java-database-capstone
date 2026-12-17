package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import com.project.back_end.repo.AppointmentRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepo repo;

    public AppointmentService(AppointmentRepo repo) {
        this.repo = repo;
    }

    public Appointment book(Appointment a) {
        a.setStatus("SCHEDULED");
        return repo.save(a);
    }

    public List<Appointment> getByDoctor(Long doctorId) {
        return repo.findByDoctorId(doctorId);
    }

    public List<Appointment> getByPatient(Long patientId) {
        return repo.findByPatientId(patientId);
    }

    public Appointment updateStatus(Long id, String status) {
        Appointment a = repo.findById(id).orElseThrow();
        a.setStatus(status);
        return repo.save(a);
    }
}
