package com.pm.patientservice.service;

import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import com.pm.patientservice.request.dto.PatientRequestDTO;
import com.pm.patientservice.response.dto.PatientResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    PatientRepository repository;

    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = repository.findAll();
        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    public PatientResponseDTO admitPatient(PatientRequestDTO dto) {
        Patient patient = repository.save(PatientMapper.toModel(dto));
        return PatientMapper.toDTO(patient);
    }
}
