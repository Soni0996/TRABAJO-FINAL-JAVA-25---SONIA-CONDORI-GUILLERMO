package com.RegistroEstudiantes.MitoCodeSoniaCondori.model;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Data
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String siglas;
    private boolean estado;

}
