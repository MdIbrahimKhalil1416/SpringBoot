package com.seu.edu.Hospital.management.system.repository;


import com.seu.edu.Hospital.management.system.dto.BloodGroupCountResponseEntity;
import com.seu.edu.Hospital.management.system.entity.Patient;
import com.seu.edu.Hospital.management.system.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByName(String name);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);
    List<Patient> findByNameContaining(String name);
    List<Patient> findByNameContainingOrderByIdDesc(String name);

    //jpql
    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = :bloodGroup")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate")  LocalDate birthDate);

    @Transactional // shb query cholle commit nahole rollback
    @Modifying // update korar jnno
    @Query("UPDATE Patient p set p.name = :name where p.id= :id")
    int updatesNameWithId(@Param("name") String name, @Param("id") Long id);

    //Native query -> ashol query
    @Query(value = "SELECT * FROM patient" , nativeQuery = true)//Hibernate k bole at ashol query convert korar drkr nai
    Page<Patient> findAllPatient(Pageable pageable);

    //projection
    @Query("select new com.seu.edu.Hospital.management.system.dto.BloodGroupCountResponseEntity(p.bloodGroup," +
            " Count(p)) from Patient p group by p.bloodGroup")
//    List<Object[]> countEachBloodGroupType();
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();


}















