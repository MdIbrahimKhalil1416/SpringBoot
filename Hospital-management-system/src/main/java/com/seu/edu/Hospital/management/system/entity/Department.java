package com.seu.edu.Hospital.management.system.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100,unique = true)
    private  String name;

    @OneToOne
    private Doctor headDoctor;

    @ManyToMany // ata hole new ekta table create hbe
    private Set<Doctor> doctors = new HashSet<>();
}

















