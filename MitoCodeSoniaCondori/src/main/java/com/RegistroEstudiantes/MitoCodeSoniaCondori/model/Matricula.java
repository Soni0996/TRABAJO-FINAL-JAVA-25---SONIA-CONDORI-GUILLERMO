package com.RegistroEstudiantes.MitoCodeSoniaCondori.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDateTime fechaMatricula;

    @ManyToOne
    private Estudiante estudiante;

    @OneToMany(cascade = CascadeType.ALL)
    private List<DetalleMatricula> detalleMatricula;

    private boolean estado;

}
