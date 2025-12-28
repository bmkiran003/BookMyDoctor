package com.example.bookmydoctor.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.bookmydoctor.model.AppointmentSlot;
import com.example.bookmydoctor.service.AppointmentSlotService;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/slots")
public class AppointmentSlotController {

    private final AppointmentSlotService slotService;

    public AppointmentSlotController(AppointmentSlotService slotService) {
        this.slotService = slotService;
    }

    // Doctor creates a slot
    @PreAuthorize("hasRole('DOCTOR')")
    @PostMapping("/create")
    public AppointmentSlot createSlot(@RequestBody AppointmentSlot slot) {
        return slotService.createSlot(slot);
    }

    // GET available slots by doctor
    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentSlot> getAvailableSlots(@PathVariable Long doctorId) {
        return slotService.getAvailableSlotsByDoctor(doctorId);
    }
}
