package com.example.bookmydoctor.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.bookmydoctor.model.Appointment;
import com.example.bookmydoctor.model.Patient;
import com.example.bookmydoctor.service.AppointmentService;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Book appointment using slot (already working)
    @PreAuthorize("hasRole('PATIENT')")
    @PostMapping("/book/slot/{slotId}")
    public Appointment bookUsingSlot(@PathVariable Long slotId,
                                     @RequestBody Patient patient) {
        return appointmentService.bookAppointment(slotId, patient);
    }

    // GET appointments by patient
    @GetMapping("/patient/{patientId}")
    public List<Appointment> getByPatient(@PathVariable Long patientId) {
        return appointmentService.getAppointmentsByPatient(patientId);
    }

    // GET appointments by doctor
    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> getByDoctor(@PathVariable Long doctorId) {
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }
}
