package com.example.demo.service;

import com.example.demo.model.Tecnico;
import com.example.demo.repository.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TecnicoService {
    private final TecnicoRepository tecnicoRepository;

    public TecnicoService(TecnicoRepository tecnicoRepository) {
        this.tecnicoRepository = tecnicoRepository;
    }

    public List<Tecnico> getAllTecnicos() {
        return tecnicoRepository.findAll();
    }

    public Tecnico getTecnicoById(Integer id) {
        return tecnicoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado"));
    }

    public Tecnico insertTecnico(Tecnico tecnico) {
        return tecnicoRepository.save(tecnico);
    }

    public void deleteTecnicoById(Integer id) {
        boolean exists = tecnicoRepository.existsById(id);
        if (!exists) {
            throw new IllegalStateException(id + " Não encontrado");
        }
        tecnicoRepository.deleteById(id);
    }

    public Tecnico updateTecnico(Integer id, Tecnico update) {
        Tecnico tecnico = tecnicoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado!"));
        tecnico.setNome(update.getNome());
        tecnico.setNacionalidade(update.getNacionalidade());
        tecnico.setIdade(update.getIdade());
        return tecnicoRepository.save(tecnico);
    }
}
