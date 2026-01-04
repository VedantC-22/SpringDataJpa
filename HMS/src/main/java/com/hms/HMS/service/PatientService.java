package com.hms.HMS.service;

import com.hms.HMS.model.Patient;
import com.hms.HMS.repository.PatientRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepo patientRepo;


    public PatientService(PatientRepo patientRepo) {
        this.patientRepo = patientRepo;
    }

    @Transactional
    public Patient getPatientById(Long id){
        Patient p1  = patientRepo.findById(id).orElseThrow();

        Patient p2  = patientRepo.findById(id).orElseThrow();

        return p1;
    }
}
