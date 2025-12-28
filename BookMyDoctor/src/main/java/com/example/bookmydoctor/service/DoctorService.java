package com.example.bookmydoctor.service;

import org.springframework.stereotype.Service;

import com.example.bookmydoctor.model.Doctor;
import com.example.bookmydoctor.repository.DoctorRepository;
import com.example.bookmydoctor.repository.UserRepository;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public DoctorService(DoctorRepository doctorRepository,
                         UserRepository userRepository) {
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    public Doctor registerDoctor(Doctor doctor) {

        // ✅ Duplicate email validation
        if (userRepository.findByEmail(doctor.getUser().getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        doctor.setApproved(false); // admin approval required
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor approveDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        doctor.setApproved(true);
        return doctorRepository.save(doctor);
    }
}
