package com.example.demo.service;

import com.example.demo.model.Jogador;
import com.example.demo.model.Time;
import com.example.demo.repository.JogadorRepository;
import com.example.demo.repository.TimeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogadorService {
    private final JogadorRepository jogadorRepository;
    private final TimeRepository timeRepository;

    public JogadorService(JogadorRepository jogadorRepository, TimeRepository timeRepository) {
        this.jogadorRepository = jogadorRepository;
        this.timeRepository = timeRepository;
    }

    public List<Jogador> getAllJogadores() {
        return jogadorRepository.findAll();
    }

    public Jogador getJogadorById(Integer id) {
        return jogadorRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado"));
    }

    public List<Jogador> getJogadoresByTimeId(Integer timeId) {
        return jogadorRepository.findByTimeId(timeId);
    }

    public Jogador insertJogador(Jogador jogador) {
        associarTime(jogador, jogador);
        return jogadorRepository.save(jogador);
    }

    public void deleteJogadorById(Integer id) {
        boolean exists = jogadorRepository.existsById(id);
        if (!exists) {
            throw new IllegalStateException(id + " Não encontrado");
        }
        jogadorRepository.deleteById(id);
    }

    public Jogador updateJogador(Integer id, Jogador update) {
        Jogador jogador = jogadorRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado!"));
        jogador.setNome(update.getNome());
        jogador.setPosicao(update.getPosicao());
        jogador.setNumeroCamisa(update.getNumeroCamisa());
        jogador.setIdade(update.getIdade());
        associarTime(jogador, update);
        return jogadorRepository.save(jogador);
    }

    private void associarTime(Jogador destino, Jogador origem) {
        if (origem.getTime() != null && origem.getTime().getId() != null) {
            Time time = timeRepository.findById(origem.getTime().getId())
                    .orElseThrow(() -> new IllegalStateException("Time " + origem.getTime().getId() + " Não encontrado"));
            destino.setTime(time);
        }
    }
}
