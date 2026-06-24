package com.abc.demo.DoctorApp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.DoctorApp.entity.DoctorEntity;
import com.abc.demo.DoctorApp.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    DoctorService doctorService;

    @PostMapping("/create")
    public String recieveData(@RequestBody DoctorEntity doctor) {
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/readAll")
    public List<DoctorEntity> readDetails() {
        return doctorService.readAllDoctors();
    }

    @GetMapping("/read/{doctorId}")
    public ArrayList<Object> getDoctor(@PathVariable int doctorId) {
        return doctorService.readParticularDoctor(doctorId);
    }

    @DeleteMapping("/delete/{doctorId}")
    public String deleteDoctor(@PathVariable int doctorId) {
        return doctorService.deleteParticularDoctor(doctorId);
    }
}