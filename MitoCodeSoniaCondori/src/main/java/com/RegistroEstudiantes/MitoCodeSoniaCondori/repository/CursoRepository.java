package com.RegistroEstudiantes.MitoCodeSoniaCondori.repository;

import com.RegistroEstudiantes.MitoCodeSoniaCondori.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository  extends JpaRepository<Curso, Integer> {
}
