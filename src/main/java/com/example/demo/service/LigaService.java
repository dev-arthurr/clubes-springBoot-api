package com.example.demo.service;

import com.example.demo.model.Liga;
import com.example.demo.repository.LigaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LigaService {
    private final LigaRepository ligaRepository;

    public LigaService(LigaRepository ligaRepository) {
        this.ligaRepository = ligaRepository;
    }

    public List<Liga> getAllLigas() {
        return ligaRepository.findAll();
    }

    public Liga getLigaById(Integer id) {
        return ligaRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado"));
    }

    public Liga insertLiga(Liga liga) {
        return ligaRepository.save(liga);
    }

    public void deleteLigaById(Integer id) {
        boolean exists = ligaRepository.existsById(id);
        if (!exists) {
            throw new IllegalStateException(id + " Não encontrado");
        }
        ligaRepository.deleteById(id);
    }

    public Liga updateLiga(Integer id, Liga update) {
        Liga liga = ligaRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado!"));
        liga.setNome(update.getNome());
        liga.setPais(update.getPais());
        liga.setTemporada(update.getTemporada());
        return ligaRepository.save(liga);
    }
}
