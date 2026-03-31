package com.clinica.doctor.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinica.doctor.service.DoctorService;

@RestController
@RequestMapping("/Doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    
}
