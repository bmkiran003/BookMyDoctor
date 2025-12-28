package com.example.bookmydoctor.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.example.bookmydoctor.model.AppointmentSlot;
import com.example.bookmydoctor.repository.AppointmentSlotRepository;

@Service
public class AppointmentSlotService {

    private final AppointmentSlotRepository slotRepository;

    public AppointmentSlotService(AppointmentSlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    // Doctor creates a slot
    public AppointmentSlot createSlot(AppointmentSlot slot) {

        boolean slotExists =
                slotRepository.existsByDoctorIdAndSlotTime(
                        slot.getDoctor().getId(),
                        slot.getSlotTime()
                );

        if (slotExists) {
            throw new RuntimeException("Slot already exists for this doctor at this time");
        }

        slot.setStatus("AVAILABLE");
        return slotRepository.save(slot);
    }

    // GET available slots by doctor
    public List<AppointmentSlot> getAvailableSlotsByDoctor(Long doctorId) {
        return slotRepository.findByDoctorIdAndStatus(doctorId, "AVAILABLE");
    }
}
