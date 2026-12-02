package com.hospital.controller;

import com.hospital.entity.Patient;
import org.springframework.web.bind.annotation.*;

public class PatientController {
    package com.hospital.controller;

import com.hospital.entity.Patient;
import com.hospital.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/patients")
    public class PatientController {

        private final PatientService patientService;

        public PatientController(PatientService patientService) {
            this.patientService = patientService;
        }

        @GetMapping
        public List<Patient> getAllPatients() {
            return patientService.getAllPatients();
        }

        @GetMapping("/{id}")
        public Patient getPatientById(@PathVariable Long id) {
            return patientService.getPatientById(id);
        }

        @PostMapping
        public Patient createPatient(@RequestBody Patient patient) {
            return patientService.savePatient(patient);
        }

        @DeleteMapping("/{id}")
        public void deletePatient(@PathVariable Long id) {
            patientService.deletePatient(id);
        }
    }
}
