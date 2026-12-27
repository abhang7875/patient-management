package com.pm.patientservice.controller;

import com.pm.patientservice.request.dto.CreatePatientValidator;
import com.pm.patientservice.request.dto.PatientRequestDTO;
import com.pm.patientservice.response.dto.PatientResponseDTO;
import com.pm.patientservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@Tag(name="Patient Management", description = "API to manage patients.")
public class PatientController {
    @Autowired
    PatientService service;

    @GetMapping("/view")
    @Operation(summary = "Get all patients info")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        return ResponseEntity.ok(service.getPatients());
    }

    @PostMapping("/add")
    @Operation(summary = "Add new patient")
    public ResponseEntity<PatientResponseDTO> addPatient(@Validated({Default.class, CreatePatientValidator.class}) @RequestBody PatientRequestDTO dto) {
        return ResponseEntity.ok().body(service.admitPatient(dto));
    }

    @PutMapping("/update/{id}")
    @Operation(summary = "Update patient by ID.")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id, @Valid @RequestBody PatientRequestDTO patient) {
        return ResponseEntity.ok().body(service.updatePatient(id, patient));
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Delete patient by ID.")
    public ResponseEntity<String> deletePatient(@PathVariable UUID id) {
        service.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
