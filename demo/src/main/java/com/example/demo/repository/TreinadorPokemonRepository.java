package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.model.TreinadorPokemon;
import com.example.demo.model.Pokemon;
import java.util.List;
import java.util.Optional;

public interface TreinadorPokemonRepository extends JpaRepository<TreinadorPokemon, Integer> {
    
    // Buscar todas as capturas de um treinador
    @Query("SELECT tp FROM TreinadorPokemon tp WHERE tp.treinador.id = :treinadorId")
    List<TreinadorPokemon> findByTreinadorId(@Param("treinadorId") Integer treinadorId);
    
    // Verificar se um Pokémon já foi capturado por QUALQUER treinador
    @Query("SELECT COUNT(tp) > 0 FROM TreinadorPokemon tp WHERE tp.pokemon.id = :pokemonId")
    boolean existsByPokemonId(@Param("pokemonId") Integer pokemonId);
    
    // Verificar se um treinador já capturou um Pokémon específico
    @Query("SELECT COUNT(tp) > 0 FROM TreinadorPokemon tp WHERE tp.treinador.id = :treinadorId AND tp.pokemon.id = :pokemonId")
    boolean existsByTreinadorIdAndPokemonId(@Param("treinadorId") Integer treinadorId, @Param("pokemonId") Integer pokemonId);
    
    // Buscar Pokémon capturados por um treinador (apenas os Pokémon)
    @Query("SELECT tp.pokemon FROM TreinadorPokemon tp WHERE tp.treinador.id = :treinadorId")
    List<Pokemon> findPokemonsByTreinadorId(@Param("treinadorId") Integer treinadorId);
    
    // Buscar relação específica
    @Query("SELECT tp FROM TreinadorPokemon tp WHERE tp.treinador.id = :treinadorId AND tp.pokemon.id = :pokemonId")
    Optional<TreinadorPokemon> findByTreinadorIdAndPokemonId(@Param("treinadorId") Integer treinadorId, @Param("pokemonId") Integer pokemonId);
}