package com.RegistroEstudiantes.MitoCodeSoniaCondori.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Debe de ingresar los nombres.")
    private String nombres;

    @NotBlank(message = "Debe de ingresar los apellidos.")
    private String apellidos;

    @NotBlank(message = "Debe de ingresar un dni válido")
    private String dni;

    @NotNull(message = "Debe de ingresar la edad del estudiante")
    @Min(value = 1, message = "La edad debe de ser mayor a  0")
    private Integer edad;
}
