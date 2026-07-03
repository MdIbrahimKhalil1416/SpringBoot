package com.seu.edu.Hospital.management.system.service;


import com.seu.edu.Hospital.management.system.entity.Patient;
import com.seu.edu.Hospital.management.system.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id){
        Patient p1=patientRepository.findById(id).orElseThrow();
        Patient p2=patientRepository.findById(id).orElseThrow();

        p1.setName("yoyo");
        return p1;
    }
}
