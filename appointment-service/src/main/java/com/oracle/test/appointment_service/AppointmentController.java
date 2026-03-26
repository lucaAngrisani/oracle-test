package com.oracle.test.appointment_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<Appointment> getAppointmentsByUser(@PathVariable Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        if(appointment.getAppointmentTime() == null) {
            appointment.setAppointmentTime(LocalDateTime.now().plusDays(1));
        }
        return appointmentRepository.save(appointment);
    }
}
