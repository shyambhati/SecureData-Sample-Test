package com.example.sample.controller;

import com.example.sample.model.PatientRecord;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/healthcare")
public class HealthcareController {

    @GetMapping("/patient")
    public PatientRecord getPatientRecord() {
        return new PatientRecord(
                "Rohan Mehta",
                "Routine Checkup",
                "1234-5678-9012",
                "POL987654321",
                "9988776655",
                "rohan.mehta@care.org"
        );
    }
}
