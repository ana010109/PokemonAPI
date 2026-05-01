package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "treinador_pokemon")
public class TreinadorPokemon {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "treinador_id")
    private Treinador treinador;
    
    @ManyToOne
    @JoinColumn(name = "pokemon_id")
    private Pokemon pokemon;
    
    @Column(name = "data_captura")
    private LocalDateTime dataCaptura;

    // Construtores
    public TreinadorPokemon() {
        this.dataCaptura = LocalDateTime.now();
    }
    
    public TreinadorPokemon(Treinador treinador, Pokemon pokemon) {
        this.treinador = treinador;
        this.pokemon = pokemon;
        this.dataCaptura = LocalDateTime.now();
    }
    
    // Getters e Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Treinador getTreinador() { return treinador; }
    public void setTreinador(Treinador treinador) { this.treinador = treinador; }
    
    public Pokemon getPokemon() { return pokemon; }
    public void setPokemon(Pokemon pokemon) { this.pokemon = pokemon; }
    
    public LocalDateTime getDataCaptura() { return dataCaptura; }
    public void setDataCaptura(LocalDateTime dataCaptura) { this.dataCaptura = dataCaptura; }
}