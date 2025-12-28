package com.example.bookmydoctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookmydoctor.model.AppointmentSlot;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentSlotRepository
        extends JpaRepository<AppointmentSlot, Long> {

    // Check if a slot already exists for doctor at this time
    boolean existsByDoctorIdAndSlotTime(Long doctorId, LocalDateTime slotTime);

    // Get all available slots for a doctor
    List<AppointmentSlot> findByDoctorIdAndStatus(Long doctorId, String status);
}
