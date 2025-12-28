package com.example.bookmydoctor.service;

import org.springframework.stereotype.Service;
import com.example.bookmydoctor.model.*;
import com.example.bookmydoctor.repository.*;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentSlotRepository slotRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              AppointmentSlotRepository slotRepository) {
        this.appointmentRepository = appointmentRepository;
        this.slotRepository = slotRepository;
    }

    // Book appointment using slot
    public Appointment bookAppointment(Long slotId, Patient patient) {

        AppointmentSlot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (!"AVAILABLE".equals(slot.getStatus())) {
            throw new RuntimeException("Slot already booked");
        }

        Appointment appointment = new Appointment();
        appointment.setAppointmentTime(slot.getSlotTime());
        appointment.setDoctor(slot.getDoctor());
        appointment.setPatient(patient);
        appointment.setStatus("BOOKED");

        slot.setStatus("BOOKED");
        slotRepository.save(slot);

        return appointmentRepository.save(appointment);
    }

    
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

}
