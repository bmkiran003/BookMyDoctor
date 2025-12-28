package com.example.bookmydoctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookmydoctor.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
