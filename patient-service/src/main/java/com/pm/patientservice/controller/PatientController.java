package com.pm.patientservice.controller;

import com.pm.patientservice.request.dto.PatientRequestDTO;
import com.pm.patientservice.response.dto.PatientResponseDTO;
import com.pm.patientservice.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {
    @Autowired
    PatientService service;

    @GetMapping("/view")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        return ResponseEntity.ok(service.getPatients());
    }

    @PostMapping("/add")
    public ResponseEntity<PatientResponseDTO> addPatient(@Valid @RequestBody PatientRequestDTO dto) {
        return ResponseEntity.ok().body(service.admitPatient(dto));
    }
}
