package com.RegistroEstudiantes.MitoCodeSoniaCondori.controller;

import com.RegistroEstudiantes.MitoCodeSoniaCondori.model.Curso;
import com.RegistroEstudiantes.MitoCodeSoniaCondori.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoRepository repo;

    //Lista Curso
    @GetMapping
    public List<Curso> listar(){
        return repo.findAll();
    }

    //Guarda curso
    @PostMapping
    public Curso guardar(@RequestBody Curso e){
        return repo.save(e);
    }

    //Actualiza curso
    @PutMapping
    public Curso actualizar(@PathVariable Integer id, @RequestBody Curso e){
        e.setId(id);
        return repo.save(e);
    }

    //elimina estudiantes
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){
        repo.deleteById(id);
    }
}
