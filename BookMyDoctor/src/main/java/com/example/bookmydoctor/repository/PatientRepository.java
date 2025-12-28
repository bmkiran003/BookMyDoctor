package com.example.bookmydoctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookmydoctor.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
