package com.pm.patientservice.services;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.entities.Patient;
import com.pm.patientservice.exceptions.PatientAlreadyExists;
import com.pm.patientservice.exceptions.PatientNotFoundException;
import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientServices {

    private PatientRepository patientRepository;
    private BillingServiceGrpcClient billingServiceGrpcClient;

    public PatientServices(PatientRepository patientRepository, BillingServiceGrpcClient billingServiceGrpcClient){
        this.patientRepository = patientRepository;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
    }

    public List<PatientResponseDTO> getAllPatients(){
        List<Patient> patients = patientRepository.findAll();
        List<PatientResponseDTO> response = patients.stream().map(patient -> PatientMapper.patientToDTO(patient)).toList();
        return response;
    }

    public PatientResponseDTO createPatient(Patient patient){
        if(patientRepository.existsPatientByEmail(patient.getEmail())){
            throw new PatientAlreadyExists(patient.getEmail());
        }
        Patient response = patientRepository.save(patient);
        PatientResponseDTO responseDTO = PatientMapper.patientToDTO(patient);

        billingServiceGrpcClient.createBillingAccount(responseDTO.getId(), responseDTO.getName(), responseDTO.getEmail());
        return responseDTO;
    }

    public void deletePatient(UUID id){
        patientRepository.deleteById(id);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patient){

        Patient patientFromDB = patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("No Patient Found for ID - " + id));

        if(patientRepository.existsPatientByEmailAndIdNot(patient.getEmail(), id)){
            throw new PatientAlreadyExists(patient.getEmail());
        }

        patientFromDB.setName(patient.getName());
        patientFromDB.setEmail(patient.getEmail());
        patientFromDB.setAddress(patient.getAddress());
        patientFromDB.setDateOfBirth(LocalDate.parse(patient.getDateOfBirth()));
        PatientResponseDTO response = PatientMapper.patientToDTO(patientRepository.save(patientFromDB));
        return response;
    }

}
