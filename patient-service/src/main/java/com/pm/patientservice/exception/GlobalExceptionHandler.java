package com.pm.patientservice.exception;

import com.pm.patientservice.response.dto.ErrorDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleEmailAlreadyExistsEception(EmailAlreadyExistsException e) {
        log.warn("Email address already exists: {}", e.getMessage());
        ErrorDTO dto = new ErrorDTO(e.getMessage());
        return ResponseEntity.badRequest().body(dto);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<ErrorDTO> handlePatientNotFoundException(PatientNotFoundException e) {
        log.warn("Patient not found : {}", e.getMessage());
        ErrorDTO dto = new ErrorDTO(e.getMessage());
        return ResponseEntity.badRequest().body(dto);
    }
}
