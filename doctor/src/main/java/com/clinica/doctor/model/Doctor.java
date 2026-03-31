package com.clinica.doctor.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {

    Private integer id;

    @NotBlank(message = "el nombre vacio no puede")
    private String nombre;

    @NotBlank(message = "el apellido no puede vacio")
    private string apellido;

    

}
