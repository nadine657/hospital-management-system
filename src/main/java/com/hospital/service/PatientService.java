package com.hospital.service;

import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import org.hibernate.mapping.List;
import org.springframework.stereotype.Service;

public class PatientService {
    package com.hospital.service;

import com.hospital.entity.Patient;
import com.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class PatientService {

        private final PatientRepository patientRepository;

        public PatientService(PatientRepository patientRepository) {
            this.patientRepository = patientRepository;
        }

        public List<Patient> getAllPatients() {
            return patientRepository.findAll();
        }

        public Patient getPatientById(Long id) {
            return patientRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Patient not found"));
        }

        public Patient savePatient(Patient patient) {
            return patientRepository.save(patient);
        }

        public void deletePatient(Long id) {
            patientRepository.deleteById(id);
        }
    }
}
