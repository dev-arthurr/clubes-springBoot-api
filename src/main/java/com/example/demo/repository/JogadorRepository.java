package com.example.demo.repository;

import com.example.demo.model.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JogadorRepository extends JpaRepository<Jogador, Integer> {
    List<Jogador> findByTimeId(Integer timeId);
}
