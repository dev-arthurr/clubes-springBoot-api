package com.example.demo.controller;

import com.example.demo.model.Tecnico;
import com.example.demo.service.TecnicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/tecnicos")
public class TecnicoController {
    private final TecnicoService tecnicoService;

    public TecnicoController(TecnicoService tecnicoService) {
        this.tecnicoService = tecnicoService;
    }

    @GetMapping
    public List<Tecnico> getTecnicos() {
        return tecnicoService.getAllTecnicos();
    }

    @GetMapping("{id}")
    public Tecnico getTecnicoById(@PathVariable Integer id) {
        return tecnicoService.getTecnicoById(id);
    }

    @PostMapping
    public Tecnico addNewTecnico(@RequestBody Tecnico tecnico) {
        return tecnicoService.insertTecnico(tecnico);
    }

    @PutMapping("{id}")
    public Tecnico updateTecnico(@PathVariable Integer id, @RequestBody Tecnico tecnico) {
        return tecnicoService.updateTecnico(id, tecnico);
    }

    @DeleteMapping("{id}")
    public void deleteTecnico(@PathVariable Integer id) {
        tecnicoService.deleteTecnicoById(id);
    }
}
