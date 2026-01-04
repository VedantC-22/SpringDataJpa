package com.hms.HMS;


import com.hms.HMS.dto.BloodGroupCount;
import com.hms.HMS.model.Patient;
import com.hms.HMS.repository.PatientRepo;
import com.hms.HMS.service.PatientService;
import com.hms.HMS.type.BloodGroupType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@SpringBootTest
public class PatientTest {

    @Autowired
    PatientRepo patientRepo;

    @Autowired
    PatientService patientService;


    @Test
    public void testPatientRepo(){

            //Saving patient
          /*  Patient p = new Patient("Dhiraj",
                    LocalDate.of(2001, 10, 8),
                    "dhiraj@gmail.com",
                    "male",
                    "1234567890");

            patientRepo.save(p);*/

            //fetching patient records
    //        List<Patient> patients = patientRepo.findAll();
    //        System.out.println(patients);


            //fetching patient by Name
    //        Patient p = patientRepo.findByName("Aarav Sharma");
    //        System.out.println(p);
    //
    //        List<Patient> patients = patientRepo.findByNameContaining("Sa");
    //        System.out.println(patients);

            List<Patient> latestPatients = patientRepo.findByBloodGroup(BloodGroupType.O_POSITIVE);
            for(Patient p : latestPatients){
                System.out.println(p);
            }

    //        List<Object[]> bloodGroupCount = patientRepo.groupByBloodGroup();
    //        for(Object[] o: bloodGroupCount){
    //            System.out.println(Arrays.toString(o));
    //        }


            // Retrieving blood group and count using DTO object
    //        System.out.println("Blood group count");
    //        List<BloodGroupCount> bloodGroupCounts = patientRepo.groupByBloodGroup();
    //        for(BloodGroupCount bgc: bloodGroupCounts){
    //            System.out.println(bgc.getBloodGroupType() + " : " + bgc.getCount());
    //        }


            // Pagination
            Page<Patient> patientPage = patientRepo.findAllPatients(PageRequest.of(1, 3));
            for(Patient p : patientPage){
                System.out.println(p);
            }
    }

    @Test
    public void testTransaction(){
        Patient p = patientService.getPatientById(2L);

        System.out.println(p);
    }

}
