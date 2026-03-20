package com.RegistroEstudiantes.MitoCodeSoniaCondori.controller;

import com.RegistroEstudiantes.MitoCodeSoniaCondori.model.Estudiante;
import com.RegistroEstudiantes.MitoCodeSoniaCondori.repository.EstudianteRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteRepository repo;

    //Lista estudiantes
    @GetMapping
    public List<Estudiante> listar(){
        return repo.findAll()
                .stream()
                .sorted((a, b) -> b.getEdad() - a.getEdad())
                .toList();
    }

    //Guarda estudiantes
    @PostMapping
    public Estudiante guardar(@Valid @RequestBody Estudiante e){
        return repo.save(e);
    }

    //Actualiza estudiantes
    @PutMapping
    public Estudiante actualizar(@PathVariable Integer id,@Valid @RequestBody Estudiante e){
        e.setId(id);
        return repo.save(e);
    }

    //elimina estudiantes
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){
        repo.deleteById(id);
    }

}
