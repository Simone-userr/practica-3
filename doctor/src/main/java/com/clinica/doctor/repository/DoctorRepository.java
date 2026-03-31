package com.clinica.doctor.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.clinica.doctor.model.Doctor;

@Repository
public class DoctorRepository {
    private List<Doctor> listaDoctors = new ArrayList<>();

    private integer contadorId =1;

    public DoctorRepository(){
        listaDocotr.add(new Doctor(contadorId++,"juan","Garcia",150000.0))
    }

}
