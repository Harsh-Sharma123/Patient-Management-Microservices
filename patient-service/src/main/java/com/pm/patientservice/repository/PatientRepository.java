package com.pm.patientservice.repository;

import com.pm.patientservice.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {

    public boolean existsPatientByEmail(String email);

    public boolean existsPatientByEmailAndIdNot(String email, UUID id);
}
