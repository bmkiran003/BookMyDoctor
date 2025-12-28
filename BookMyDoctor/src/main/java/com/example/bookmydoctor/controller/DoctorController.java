package com.example.bookmydoctor.controller;

import org.springframework.web.bind.annotation.*;
import com.example.bookmydoctor.model.Doctor;
import com.example.bookmydoctor.service.DoctorService;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Doctor registration
    @PostMapping("/register")
    public Doctor registerDoctor(@RequestBody Doctor doctor) {
        return doctorService.registerDoctor(doctor);
    }

    // Admin approves doctor
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/approve/{id}")
    public Doctor approveDoctor(@PathVariable Long id) {
        return doctorService.approveDoctor(id);
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
     return doctorService.getAllDoctors();
    }   

}
