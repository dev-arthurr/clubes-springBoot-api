package com.example.demo.service;

import com.example.demo.model.Liga;
import com.example.demo.model.Tecnico;
import com.example.demo.model.Time;
import com.example.demo.repository.LigaRepository;
import com.example.demo.repository.TecnicoRepository;
import com.example.demo.repository.TimeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimeService {
    private final TimeRepository timeRepository;
    private final LigaRepository ligaRepository;
    private final TecnicoRepository tecnicoRepository;

    public TimeService(TimeRepository timeRepository,
                       LigaRepository ligaRepository,
                       TecnicoRepository tecnicoRepository) {
        this.timeRepository = timeRepository;
        this.ligaRepository = ligaRepository;
        this.tecnicoRepository = tecnicoRepository;
    }

    public List<Time> getAllTimes() {
        return timeRepository.findAll();
    }

    public Time getTimeById(Integer id) {
        return timeRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado"));
    }

    public Time insertTime(Time time) {
        associarRelacionamentos(time, time);
        return timeRepository.save(time);
    }

    public void deleteTimeById(Integer id) {
        boolean exists = timeRepository.existsById(id);
        if (!exists) {
            throw new IllegalStateException(id + " Não encontrado");
        }
        timeRepository.deleteById(id);
    }

    public Time updateTime(Integer id, Time update) {
        Time time = timeRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(id + " Não encontrado!"));
        time.setNome(update.getNome());
        time.setCidade(update.getCidade());
        time.setAnoFundacao(update.getAnoFundacao());
        time.setEstadio(update.getEstadio());
        associarRelacionamentos(time, update);
        return timeRepository.save(time);
    }

    private void associarRelacionamentos(Time destino, Time origem) {
        if (origem.getLiga() != null && origem.getLiga().getId() != null) {
            Liga liga = ligaRepository.findById(origem.getLiga().getId())
                    .orElseThrow(() -> new IllegalStateException("Liga " + origem.getLiga().getId() + " Não encontrada"));
            destino.setLiga(liga);
        }
        if (origem.getTecnico() != null && origem.getTecnico().getId() != null) {
            Tecnico tecnico = tecnicoRepository.findById(origem.getTecnico().getId())
                    .orElseThrow(() -> new IllegalStateException("Tecnico " + origem.getTecnico().getId() + " Não encontrado"));
            destino.setTecnico(tecnico);
        }
    }
}
