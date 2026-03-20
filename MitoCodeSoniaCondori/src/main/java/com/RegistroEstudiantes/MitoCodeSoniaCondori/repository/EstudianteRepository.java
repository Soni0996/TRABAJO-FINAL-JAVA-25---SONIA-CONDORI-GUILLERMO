package com.RegistroEstudiantes.MitoCodeSoniaCondori.repository;

import com.RegistroEstudiantes.MitoCodeSoniaCondori.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
}
