
package com.etned.modules.patient.controller;

import com.etned.modules.patient.dto.CreatePatientRequest;
import com.etned.modules.patient.dto.PatientResponse;
import com.etned.modules.patient.entity.Patient;
import com.etned.modules.patient.service.PatientService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<PatientResponse> createPatient(
            @Valid @RequestBody CreatePatientRequest request) {

        Patient patient = patientService.createPatient(request);

        PatientResponse response = new PatientResponse(
                patient.getId(),
                patient.getCpf(),
                patient.getFullName(),
                patient.getBirthDate(),
                patient.getSex(),
                patient.getPhone(),
                patient.getEmail(),
                patient.getAddress(),
                patient.isActive(),
                patient.getCreatedAt()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
