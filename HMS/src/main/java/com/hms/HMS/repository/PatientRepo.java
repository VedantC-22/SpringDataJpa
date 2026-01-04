package com.hms.HMS.repository;

import com.hms.HMS.dto.BloodGroupCount;
import com.hms.HMS.model.Patient;
import com.hms.HMS.type.BloodGroupType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Long> {
    Patient findByName(String name);

    Patient findByNameLike(String name);

    List<Patient> findByNameContaining(String sanya);

    @Query("SELECT p FROM Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(BloodGroupType bloodGroup);

//    @Query("Select p.bloodGroup, count(p) from Patient p Group by p.bloodGroup ")
//    List<Object[]> groupByBloodGroup();

    // Instead of using Object array above we can use dto to store the data

    @Query("select new com.hms.HMS.dto.BloodGroupCount(p.bloodGroup, count(p)) from Patient p Group by p.bloodGroup")
    List<BloodGroupCount> groupByBloodGroup();

    // Pagination
    @Query(value = "select * from patient" ,  nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);
}
