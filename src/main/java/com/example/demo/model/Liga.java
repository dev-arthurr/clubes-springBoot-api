package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "ligas")
public class Liga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String pais;
    private Integer temporada;

    @OneToMany(mappedBy = "liga")
    @JsonIgnore
    private List<Time> times = new ArrayList<>();

    public Liga() {
    }

    public Liga(Integer id, String nome, String pais, Integer temporada) {
        this.id = id;
        this.nome = nome;
        this.pais = pais;
        this.temporada = temporada;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Integer getTemporada() {
        return temporada;
    }

    public void setTemporada(Integer temporada) {
        this.temporada = temporada;
    }

    public List<Time> getTimes() {
        return times;
    }

    public void setTimes(List<Time> times) {
        this.times = times;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Liga liga = (Liga) o;
        return Objects.equals(id, liga.id) && Objects.equals(nome, liga.nome) && Objects.equals(pais, liga.pais) && Objects.equals(temporada, liga.temporada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, pais, temporada);
    }
}
