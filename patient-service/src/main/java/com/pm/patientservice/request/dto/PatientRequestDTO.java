package com.pm.patientservice.request.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PatientRequestDTO {

    @NotBlank(message = "Name cannot be blank.")
    @Size(max=100, message="Name cannot exceed 100 characters.")
    private String name;

    @NotBlank(message="Email is required.")
    @Email(message="Email should be valid.")
    private String email;

    @NotBlank(message = "Address cannot be blank.")
    private String address;

    @NotBlank(message="Date of Birth is required.")
    private String dateOfBirth;

    @NotBlank(groups = CreatePatientValidator.class, message = "Date of registration is required.")
    private String registerDate;
}
