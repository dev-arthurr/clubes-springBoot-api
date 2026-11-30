package com.example.demo.controller;

import com.example.demo.model.Jogador;
import com.example.demo.service.JogadorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/jogadores")
public class JogadorController {
    private final JogadorService jogadorService;

    public JogadorController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @GetMapping
    public List<Jogador> getJogadores() {
        return jogadorService.getAllJogadores();
    }

    @GetMapping("{id}")
    public Jogador getJogadorById(@PathVariable Integer id) {
        return jogadorService.getJogadorById(id);
    }

    @GetMapping("time/{timeId}")
    public List<Jogador> getJogadoresByTime(@PathVariable Integer timeId) {
        return jogadorService.getJogadoresByTimeId(timeId);
    }

    @PostMapping
    public Jogador addNewJogador(@RequestBody Jogador jogador) {
        return jogadorService.insertJogador(jogador);
    }

    @PutMapping("{id}")
    public Jogador updateJogador(@PathVariable Integer id, @RequestBody Jogador jogador) {
        return jogadorService.updateJogador(id, jogador);
    }

    @DeleteMapping("{id}")
    public void deleteJogador(@PathVariable Integer id) {
        jogadorService.deleteJogadorById(id);
    }
}
