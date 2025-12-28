package com.example.bookmydoctor.service;

import org.springframework.stereotype.Service;

import com.example.bookmydoctor.model.Patient;
import com.example.bookmydoctor.repository.PatientRepository;
import com.example.bookmydoctor.repository.UserRepository;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    public PatientService(PatientRepository patientRepository,
                          UserRepository userRepository) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
    }

    public Patient savePatient(Patient patient) {

        // ✅ Duplicate email validation
        if (userRepository.findByEmail(patient.getUser().getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
}
