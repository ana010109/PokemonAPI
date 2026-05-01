package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Treinador;
import com.example.demo.model.TreinadorItem;
import com.example.demo.model.Pokemon;
import com.example.demo.model.DeleteResponse;
import com.example.demo.model.Item;
import com.example.demo.model.CustomResponse;
import com.example.demo.repository.TreinadorRepository;
import com.example.demo.services.TreinadorService;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/treinadores")
public class TreinadorController {

    private final TreinadorRepository repository;

    @Autowired
    private TreinadorService treinadorService;

    public TreinadorController(TreinadorRepository repository) {
        this.repository = repository;
    }

    // === CRUD BÁSICO ===
     @PostMapping
    public ResponseEntity<Treinador> createTreinador(@RequestBody Treinador treinador) {
        Treinador savedTreinador = treinadorService.salvarTreinador(treinador);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTreinador);
    }

    @GetMapping
    public List<Treinador> getAllTreinadores() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Treinador getTreinador(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Treinador updateTreinador(@PathVariable Integer id, @RequestBody Treinador dados) {
        Optional<Treinador> treinadorOpt = repository.findById(id);
        if (treinadorOpt.isPresent()) {
            Treinador treinador = treinadorOpt.get();
            treinador.setNome(dados.getNome());
            treinador.setXp(dados.getXp());
            return repository.save(treinador);
        } else {
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public DeleteResponse deleteTreinador(@PathVariable Integer id) {
        try {
            if (!repository.existsById(id)) {
                return new DeleteResponse("ERRO", "Treinador não encontrado de ID: " + id);
            }
            
            repository.deleteById(id);
            return new DeleteResponse("OK", "Treinador deletado com sucesso");
            
        } catch (Exception e) {
            return new DeleteResponse("ERRO", "Erro ao deletar treinador: " + e.getMessage());
        }
    }

    @PostMapping("/{treinadorId}/capturar/{pokemonId}")
    public CustomResponse capturarPokemon(@PathVariable Integer treinadorId, @PathVariable Integer pokemonId) {
        return treinadorService.capturarPokemon(treinadorId, pokemonId);
    }

    @PostMapping("/{treinadorId}/liberar/{pokemonId}")
    public CustomResponse liberarPokemon(@PathVariable Integer treinadorId, @PathVariable Integer pokemonId) {
        return treinadorService.liberarPokemon(treinadorId, pokemonId);
    }

    @GetMapping("/{treinadorId}/pokemons")
    public List<Pokemon> getPokemonsCapturados(@PathVariable Integer treinadorId) {
        return treinadorService.getPokemonsCapturados(treinadorId);
    }

     @PostMapping("/{treinadorId}/adicionar-item/{itemId}")
    public CustomResponse adicionarItem(
            @PathVariable Integer treinadorId, 
            @PathVariable Integer itemId,
            @RequestParam(defaultValue = "1") Integer quantidade) {
        return treinadorService.adicionarItem(treinadorId, itemId, quantidade);
    }

    @PostMapping("/{treinadorId}/remover-item/{itemId}")
    public CustomResponse removerItem(
            @PathVariable Integer treinadorId, 
            @PathVariable Integer itemId,
            @RequestParam(defaultValue = "1") Integer quantidade) {
        return treinadorService.removerItem(treinadorId, itemId, quantidade);
    }

    @GetMapping("/{treinadorId}/itens")
    public List<Item> getItensDoTreinador(@PathVariable Integer treinadorId) {
        return treinadorService.getItensDoTreinador(treinadorId);
    }

    @GetMapping("/{treinadorId}/inventario")
    public List<TreinadorItem> getInventarioCompleto(@PathVariable Integer treinadorId) {
        return treinadorService.getInventarioCompleto(treinadorId);
    }
}