package com.example.demo.controller;

import com.example.demo.entity.Doctor;
import com.example.demo.entity.Patient;
import com.example.demo.entity.Appointment;
import com.example.demo.service.HospitalService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/api/hospital")
@CrossOrigin(origins = "http://localhost:3000")
public class HospitalController {

    @Autowired
    private HospitalService service;

    // ---------------- Doctor ----------------

    @PostMapping("/doctor")
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return service.saveDoctor(doctor);
    }

    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors() {
        return service.getAllDoctors();
    }

    @GetMapping("/doctor/{id}")
    public Doctor getDoctorById(@PathVariable int id) {
        return service.getDoctorById(id);
    }

    @DeleteMapping("/doctor/delete/{id}")
    public String deleteDoctor(@PathVariable int id) {
        service.deleteDoctor(id);
        return "Doctor deleted successfully";
    }

    // ---------------- Patient ----------------

    @PostMapping("/patient")
    public Patient addPatient(@RequestBody Patient patient) {
        return service.savePatient(patient);
    }

    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/patient/{id}")
    public Patient getPatientById(@PathVariable int id) {
        return service.getPatientById(id);
    }

    @DeleteMapping("/patient/delete/{id}")
    public String deletePatient(@PathVariable int id) {
        service.deletePatient(id);
        return "Patient deleted successfully";
    }

    // ---------------- Appointment ----------------

    @PostMapping("/appointment")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return service.saveAppointment(appointment);
    }

    @GetMapping("/appointments")
    public List<Appointment> getAllAppointments() {
        return service.getAllAppointments();
    }

    @GetMapping("/appointment/{id}")
    public Appointment getAppointmentById(@PathVariable int id) {
        return service.getAppointmentById(id);
    }

    @DeleteMapping("/appointment/delete/{id}")
    public String deleteAppointment(@PathVariable int id) {
        service.deleteAppointment(id);
        return "Appointment deleted successfully";
    }
}
