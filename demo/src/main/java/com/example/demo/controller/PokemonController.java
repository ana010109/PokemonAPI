package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Pokemon;
import com.example.demo.model.DeleteResponse;
import com.example.demo.repository.PokemonRepository;
import com.example.demo.services.PokemonService;

@RestController
@RequestMapping("/api/pokemons")
public class PokemonController {

    private final PokemonRepository repository;

    @Autowired
    private PokemonService pokemonService;

    public PokemonController(PokemonRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Pokemon> createPokemon(@RequestBody Pokemon pokemon) {
        Pokemon savedPokemon = pokemonService.save(pokemon);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPokemon);
    }

    @GetMapping
    public List<Pokemon> getAllPokemons() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Pokemon getPokemon(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Pokemon updatePokemon(@PathVariable Integer id, @RequestBody Pokemon dados) {
        Optional<Pokemon> pokemonOpt = repository.findById(id);
        if (pokemonOpt.isPresent()) {
            Pokemon pokemon = pokemonOpt.get();
            pokemon.setNome(dados.getNome());
            pokemon.setTipo(dados.getTipo());
            pokemon.setCp(dados.getCp());
            return repository.save(pokemon);
        } else {
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public DeleteResponse deletePokemon(@PathVariable Integer id) {
        try {
            if (!repository.existsById(id)) {
                return new DeleteResponse("ERRO", "Pokémon não encontrado de ID: " + id);
            }
            
            repository.deleteById(id);
            return new DeleteResponse("OK", "Pokémon deletado com sucesso");
            
        } catch (Exception e) {
            return new DeleteResponse("ERRO", "Erro ao deletar Pokémon: " + e.getMessage());
        }
    }
}