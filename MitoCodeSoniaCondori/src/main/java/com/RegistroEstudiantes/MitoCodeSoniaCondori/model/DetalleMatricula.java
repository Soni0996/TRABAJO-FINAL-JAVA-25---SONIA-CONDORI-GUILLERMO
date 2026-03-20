package com.RegistroEstudiantes.MitoCodeSoniaCondori.model;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Data
public class DetalleMatricula
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    private Curso curso;

    private String aula;
}
