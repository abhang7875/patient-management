package com.pm.patientservice.mapper;

import com.pm.patientservice.model.Patient;
import com.pm.patientservice.request.dto.PatientRequestDTO;
import com.pm.patientservice.response.dto.PatientResponseDTO;

import java.time.LocalDate;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient) {
        PatientResponseDTO response = new PatientResponseDTO();
        response.setId(patient.getId().toString());
        response.setName(patient.getName());
        response.setEmail(patient.getEmail());
        response.setAddress(patient.getAddress());
        response.setDateOfBirth(patient.getDateOfBirth().toString());
        return response;
    }

    public static Patient toModel(PatientRequestDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());
        patient.setDateOfBirth(LocalDate.parse(dto.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(dto.getRegisterDate()));
        patient.setAddress(dto.getAddress());
        return patient;
    }
}
