package com.pm.patientservice.service;

import com.pm.patientservice.exception.EmailAlreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import com.pm.patientservice.request.dto.PatientRequestDTO;
import com.pm.patientservice.response.dto.PatientResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    @Autowired
    PatientRepository repository;

    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = repository.findAll();
        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    public PatientResponseDTO admitPatient(PatientRequestDTO dto) {
        if(repository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistsException("Patient with email id already exists: " + dto.getEmail());
        }
        Patient patient = repository.save(PatientMapper.toModel(dto));
        return PatientMapper.toDTO(patient);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO dto) {
        Patient patient = repository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: "+ id));
        if(repository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new EmailAlreadyExistsException("Patient with email id already exists: " + dto.getEmail());
        }
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());
        patient.setAddress(dto.getAddress());
        patient.setDateOfBirth(LocalDate.parse(dto.getDateOfBirth()));

        Patient updatedPatient = repository.save(patient);
        return PatientMapper.toDTO(updatedPatient);
    }

    public void deletePatient(UUID id) {
        repository.deleteById(id);
    }

}
