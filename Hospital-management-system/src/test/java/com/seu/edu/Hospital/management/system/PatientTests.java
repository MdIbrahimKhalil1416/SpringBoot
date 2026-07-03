package com.seu.edu.Hospital.management.system;


import com.seu.edu.Hospital.management.system.HospitalManagementSystemApplication;
import com.seu.edu.Hospital.management.system.dto.BloodGroupCountResponseEntity;
import com.seu.edu.Hospital.management.system.entity.Patient;
import com.seu.edu.Hospital.management.system.repository.PatientRepository;
import com.seu.edu.Hospital.management.system.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethod() {
//      Patient patient = patientService.getPatientById(1L);
//      System.out.println(patient);

//      Patient patient = patientRepository.findByName("Diya Patel");
//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1998,3,15), "diya.patel@example.com");

//        List<Patient> patientList = patientRepository.findByNameContaining("Di");

//        List<Patient> patientList = patientRepository.findByNameContainingOrderByIdDesc("Di");

//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);

      //  List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1988, 3, 14));

        Page<Patient> patientList = patientRepository.findAllPatient(PageRequest.of(0, 2, Sort.by("name")));

        int rowsUpdated = patientRepository.updatesNameWithId("Arav sharma",1l);
        System.out.println(rowsUpdated);


//       for(Patient patient : patientList){
//           System.out.println(patientList);
//       }

        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
        for(BloodGroupCountResponseEntity bloodGroupCountResponse: bloodGroupList) {
            System.out.println(bloodGroupCountResponse);
        }
    }
}












