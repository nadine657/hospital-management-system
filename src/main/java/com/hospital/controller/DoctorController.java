package com.hospital.controller;

import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class DoctorController {
    package com.hospital.controller;

import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/doctors")
    public class DoctorController {

        private final DoctorService doctorService;

        public DoctorController(DoctorService doctorService) {
            this.doctorService = doctorService;
        }

        @GetMapping
        public List<Doctor> getAllDoctors() {
            return doctorService.getAllDoctors();
        }

        @GetMapping("/{id}")
        public Doctor getDoctorById(@PathVariable Long id) {
            return doctorService.getDoctorById(id);
        }

        @PostMapping
        public Doctor createDoctor(@RequestBody Doctor doctor) {
            return doctorService.saveDoctor(doctor);
        }

        @DeleteMapping("/{id}")
        public void deleteDoctor(@PathVariable Long id) {
            doctorService.deleteDoctor(id);
        }
    }
}
