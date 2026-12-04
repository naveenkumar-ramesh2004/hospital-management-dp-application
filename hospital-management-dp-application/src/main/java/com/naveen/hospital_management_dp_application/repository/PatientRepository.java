package com.naveen.hospital_management_dp_application.repository;

import com.naveen.hospital_management_dp_application.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Integer> {
}
