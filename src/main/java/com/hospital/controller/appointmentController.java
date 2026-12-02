package com.hospital.controller;

import org.springframework.web.bind.annotation.*;

public class appointmentController {
    package com.hospital.controller;

import com.hospital.entity.Appointment;
import com.hospital.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/appointments")
    public class AppointmentController {

        private final AppointmentService.AppointmentService appointmentService;

        public AppointmentController(AppointmentService.AppointmentService appointmentService) {
            this.appointmentService = appointmentService;
        }

        @GetMapping
        public List<Appointment> getAllAppointments() {
            return appointmentService.getAllAppointments();
        }

        @GetMapping("/{id}")
        public Appointment getAppointmentById(@PathVariable Long id) {
            return appointmentService.getAppointmentById(id);
        }

        @PostMapping
        public Appointment createAppointment(@RequestBody Appointment appointment) {
            return appointmentService.saveAppointment(appointment);
        }

        @DeleteMapping("/{id}")
        public void deleteAppointment(@PathVariable Long id) {
            appointmentService.deleteAppointment(id);
        }
    }
}
