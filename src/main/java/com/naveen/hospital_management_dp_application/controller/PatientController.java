package com.naveen.hospital_management_dp_application.controller;


import com.naveen.hospital_management_dp_application.model.Patient;
import com.naveen.hospital_management_dp_application.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
    final private PatientService patientService;

    PatientController(PatientService patientService){
        this.patientService=patientService;
    }

    @GetMapping("/all")
    private List<Patient> getAllPatient(){
        return patientService.getAllPatient();
    }

    @PostMapping("/save")
    private String addAllPatient(@RequestBody Patient patient){
        return patientService.addAllPatient(patient);
    }
}
