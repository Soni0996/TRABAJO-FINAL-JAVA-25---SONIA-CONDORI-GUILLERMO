package com.RegistroEstudiantes.MitoCodeSoniaCondori.controller;

import com.RegistroEstudiantes.MitoCodeSoniaCondori.model.Matricula;
import com.RegistroEstudiantes.MitoCodeSoniaCondori.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaRepository repo;

    //Lista matricula
    @GetMapping
    public List<Matricula> listar(){
        return repo.findAll();
    }

    //Guarda matricula
    @PostMapping
    public Matricula guardar(@RequestBody Matricula e){
        return repo.save(e);
    }

    //elimina matricula
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){
        repo.deleteById(id);
    }

    @GetMapping("/relacionCurso")
    public Map<String, List<String>> relacion(){
        return repo.findAll()
                .stream()
                .flatMap(m->m.getDetalleMatricula().stream()
                        .map(d-> Map.entry(
                                d.getCurso().getNombre(),
                                m.getEstudiante().getNombres()
                        )))
                .collect(java.util.stream.Collectors.groupingBy(
                        Map.Entry::getKey,
                        java.util.stream.Collectors.mapping(
                                Map.Entry::getValue,
                                java.util.stream.Collectors.toList()
                        )
                ));
    }
}

