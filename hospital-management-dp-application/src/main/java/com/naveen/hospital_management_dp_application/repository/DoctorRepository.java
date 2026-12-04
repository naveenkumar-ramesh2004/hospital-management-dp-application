package com.naveen.hospital_management_dp_application.repository;

import com.naveen.hospital_management_dp_application.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface DoctorRepository extends JpaRepository<Doctor,Integer> {
}
