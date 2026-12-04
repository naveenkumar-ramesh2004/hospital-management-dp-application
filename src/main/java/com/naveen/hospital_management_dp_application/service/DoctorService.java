package com.naveen.hospital_management_dp_application.service;

import com.naveen.hospital_management_dp_application.model.Doctor;
import com.naveen.hospital_management_dp_application.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DoctorService {

    final private DoctorRepository doctorRepository;

    private DoctorService(DoctorRepository doctorRepository){
        this.doctorRepository=doctorRepository;
    }

    public String addDoctor(Doctor doctor){
        doctorRepository.save(doctor);
        return "Doctor successfully added!!!!";

    }

    public List<Doctor> getAllDoctor(){
        return doctorRepository.findAll();
    }

    public String deleteDoctorById(int id){
        doctorRepository.deleteById(id);
        return "Successfully deleted doctor by ID. ";
    }

    public Doctor getDoctorById(Integer id){
        return doctorRepository.findById(id).orElse(null);
    }

    public String updateSpecificDoctorField(Integer id,Doctor updateDoctor){
        Doctor extisDoctor =getDoctorById(id);
        if(extisDoctor!=null){
            if(updateDoctor.getName()!=null) extisDoctor.setName(updateDoctor.getName());
            if(updateDoctor.getSpecialization()!=null) extisDoctor.setSpecialization(updateDoctor.getSpecialization());
            if(updateDoctor.getPhoneNo()!=null) extisDoctor.setPhoneNo(updateDoctor.getPhoneNo());
            doctorRepository.save(extisDoctor);
            return "Successfully updated the doctor-specific field.";
        }
        return id+"ID not found.";
    }

    public String updateDoctorField(Integer id,Doctor updatedoctor){
        Doctor extisDoctor =getDoctorById(id);
        if(extisDoctor!=null){
//            extisDoctor.setName(updatedoctor.getName());
//            extisDoctor.setSpecialization(updatedoctor.getSpecialization());
//            extisDoctor.setPhoneNo(updatedoctor.getPhoneNo());
              updatedoctor.setId(id);
            doctorRepository.save(updatedoctor);
            return "Updated all doctors Field successfully.";
        }
        return id+"ID not found. ";

    }

}
