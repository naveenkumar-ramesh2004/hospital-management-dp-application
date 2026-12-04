package com.naveen.hospital_management_dp_application.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Doctor {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String Specialization;

    @Column(nullable = false)
    private Long phoneNo;

    @Transient
    private String dummy;
}
