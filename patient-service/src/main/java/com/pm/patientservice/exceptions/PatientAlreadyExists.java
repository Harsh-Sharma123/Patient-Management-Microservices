package com.pm.patientservice.exceptions;

public class PatientAlreadyExists extends RuntimeException{

    public PatientAlreadyExists(String email){
        super(email);
    }
}
