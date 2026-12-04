package com.naveen.hospital_management_dp_application.service;


import com.naveen.hospital_management_dp_application.model.Patient;
import com.naveen.hospital_management_dp_application.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    final private PatientRepository patientRepository;

    PatientService(PatientRepository patientRepository){
        this.patientRepository=patientRepository;
    }

    public List<Patient> getAllPatient(){
        return patientRepository.findAll();
    }

    public String addAllPatient(Patient patient){
        patientRepository.save(patient);
        return "Patient successfully added. ";
    }
}
