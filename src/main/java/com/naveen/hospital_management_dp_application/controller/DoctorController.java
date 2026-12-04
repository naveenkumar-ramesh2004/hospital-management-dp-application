package com.naveen.hospital_management_dp_application.controller;

import com.naveen.hospital_management_dp_application.model.Doctor;
import com.naveen.hospital_management_dp_application.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    final private DoctorService doctorService;

    DoctorController(DoctorService doctorService){
        this.doctorService=doctorService;
    }
    @PostMapping("/save")
    private String addDoctor(@RequestBody Doctor doctor){
        return doctorService.addDoctor(doctor);

    }

    @GetMapping("/all")
    private List<Doctor> getAllDoctor(){
         return doctorService.getAllDoctor();


    }

    @GetMapping("/getById/{id}")
    private Doctor getDoctorById(@PathVariable Integer id){
        return doctorService.getDoctorById(id);
    }
    @DeleteMapping("/delete/{id}")
    private String deleteDoctorById(@PathVariable int id){
        return doctorService.deleteDoctorById(id);

    }
    @PatchMapping("/update/specific/{id}")
    private String updateSpecificDoctorField(@PathVariable int id, @RequestBody Doctor updateddoctor){
        return doctorService.updateSpecificDoctorField(id,updateddoctor);
    }

    @PutMapping("/update/{id}")
    private String updateDoctorField(@PathVariable int id,@RequestBody Doctor updatedDoctor){
        return doctorService.updateDoctorField(id,updatedDoctor);
    }


}
