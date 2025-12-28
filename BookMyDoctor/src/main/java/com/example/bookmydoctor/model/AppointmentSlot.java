package com.example.bookmydoctor.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class AppointmentSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime slotTime;

    private String status; // AVAILABLE, BOOKED

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
}
