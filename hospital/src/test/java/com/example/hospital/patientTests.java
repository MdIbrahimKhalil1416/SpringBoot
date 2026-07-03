package com.example.hospital;

import com.example.hospital.entity.patient;
import com.example.hospital.repository.patientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class patientTests {

    @Autowired
    private patientRepository patientRepository;

    @Test
    public void testPatientRepository(){
        List<patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

}
