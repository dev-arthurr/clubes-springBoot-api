package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "times")
public class Time {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String cidade;
    private Integer anoFundacao;
    private String estadio;

    @ManyToOne
    @JoinColumn(name = "liga_id")
    private Liga liga;

    @OneToOne
    @JoinColumn(name = "tecnico_id", unique = true)
    private Tecnico tecnico;

    @OneToMany(mappedBy = "time")
    @JsonIgnore
    private List<Jogador> jogadores = new ArrayList<>();

    public Time() {
    }

    public Time(Integer id, String nome, String cidade, Integer anoFundacao, String estadio, Liga liga, Tecnico tecnico) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.anoFundacao = anoFundacao;
        this.estadio = estadio;
        this.liga = liga;
        this.tecnico = tecnico;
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

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public Integer getAnoFundacao() {
        return anoFundacao;
    }

    public void setAnoFundacao(Integer anoFundacao) {
        this.anoFundacao = anoFundacao;
    }

    public String getEstadio() {
        return estadio;
    }

    public void setEstadio(String estadio) {
        this.estadio = estadio;
    }

    public Liga getLiga() {
        return liga;
    }

    public void setLiga(Liga liga) {
        this.liga = liga;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public void setJogadores(List<Jogador> jogadores) {
        this.jogadores = jogadores;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Time time = (Time) o;
        return Objects.equals(id, time.id) && Objects.equals(nome, time.nome) && Objects.equals(cidade, time.cidade) && Objects.equals(anoFundacao, time.anoFundacao) && Objects.equals(estadio, time.estadio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, cidade, anoFundacao, estadio);
    }
}
