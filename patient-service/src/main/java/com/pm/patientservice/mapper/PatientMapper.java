package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.entities.Patient;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponseDTO patientToDTO(Patient patient){
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
        patientResponseDTO.setId(patient.getId().toString());
        patientResponseDTO.setName(patient.getName());
        patientResponseDTO.setEmail(patient.getEmail());
        patientResponseDTO.setAddress(patient.getAddress());
        patientResponseDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        patientResponseDTO.setRegisteredDate(patient.getRegisteredDate().toString());
        return patientResponseDTO;
    }

    public static Patient dtoToPatient(PatientRequestDTO patient){
        Patient response = new Patient();
        response.setName(patient.getName());
        response.setEmail(patient.getEmail());
        response.setAddress(patient.getAddress());
        response.setDateOfBirth(LocalDate.parse(patient.getDateOfBirth()));
        response.setRegisteredDate(LocalDate.parse(patient.getRegisteredDate()));
        return response;
    }
}
