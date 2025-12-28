package com.example.bookmydoctor.controller;

import org.springframework.web.bind.annotation.*;
import com.example.bookmydoctor.model.Patient;
import com.example.bookmydoctor.service.PatientService;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping("/register")
    public Patient registerPatient(@RequestBody Patient patient) {
        return patientService.savePatient(patient);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

}
