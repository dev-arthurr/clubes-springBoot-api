package com.example.demo.controller;

import com.example.demo.model.Liga;
import com.example.demo.service.LigaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/ligas")
public class LigaController {
    private final LigaService ligaService;

    public LigaController(LigaService ligaService) {
        this.ligaService = ligaService;
    }

    @GetMapping
    public List<Liga> getLigas() {
        return ligaService.getAllLigas();
    }

    @GetMapping("{id}")
    public Liga getLigaById(@PathVariable Integer id) {
        return ligaService.getLigaById(id);
    }

    @PostMapping
    public Liga addNewLiga(@RequestBody Liga liga) {
        return ligaService.insertLiga(liga);
    }

    @PutMapping("{id}")
    public Liga updateLiga(@PathVariable Integer id, @RequestBody Liga liga) {
        return ligaService.updateLiga(id, liga);
    }

    @DeleteMapping("{id}")
    public void deleteLiga(@PathVariable Integer id) {
        ligaService.deleteLigaById(id);
    }
}
