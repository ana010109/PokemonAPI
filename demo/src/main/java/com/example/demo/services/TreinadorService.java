package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Treinador;
import com.example.demo.model.Pokemon;
import com.example.demo.model.Item;
import com.example.demo.model.TreinadorPokemon;
import com.example.demo.model.TreinadorItem;
import com.example.demo.model.CustomResponse;
import com.example.demo.repository.TreinadorRepository;
import com.example.demo.repository.PokemonRepository;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.TreinadorPokemonRepository;
import com.example.demo.repository.TreinadorItemRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TreinadorService {

    @Autowired
    private TreinadorRepository treinadorRepository;

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private TreinadorPokemonRepository treinadorPokemonRepository;

    @Autowired
    private TreinadorItemRepository treinadorItemRepository;

    public Treinador salvarTreinador(Treinador treinador) {
        return treinadorRepository.save(treinador);
    }

   @Transactional
    public CustomResponse capturarPokemon(Integer treinadorId, Integer pokemonId) {
        try {
            if (!treinadorRepository.existsById(treinadorId)) {
                return new CustomResponse(false, "Treinador não encontrado com ID: " + treinadorId);
            }
            
            if (!pokemonRepository.existsById(pokemonId)) {
                return new CustomResponse(false, "Pokémon não encontrado com ID: " + pokemonId);
            }
            
            if (treinadorPokemonRepository.existsByPokemonId(pokemonId)) {
                Pokemon pokemon = pokemonRepository.findById(pokemonId).get();
                return new CustomResponse(false, "Pokémon " + pokemon.getNome() + " já foi capturado por outro treinador");
            }
            
            if (treinadorPokemonRepository.existsByTreinadorIdAndPokemonId(treinadorId, pokemonId)) {
                Pokemon pokemon = pokemonRepository.findById(pokemonId).get();
                return new CustomResponse(false, "Treinador já capturou o Pokémon " + pokemon.getNome());
            }
            
            Treinador treinador = treinadorRepository.findById(treinadorId).get();
            Pokemon pokemon = pokemonRepository.findById(pokemonId).get();
            
            TreinadorPokemon captura = new TreinadorPokemon(treinador, pokemon);
            treinadorPokemonRepository.save(captura);
            
            pokemon.setTreinador(treinador);
            pokemonRepository.save(pokemon);

            return new CustomResponse(true, "Pokémon " + pokemon.getNome() + " capturado pelo treinador " + treinador.getNome());
            
        } catch (Exception e) {
            return new CustomResponse(false, "Erro ao capturar Pokémon: " + e.getMessage());
        }
    }

    public CustomResponse liberarPokemon(Integer treinadorId, Integer pokemonId) {
        try {
            Optional<TreinadorPokemon> capturaOpt = 
                treinadorPokemonRepository.findByTreinadorIdAndPokemonId(treinadorId, pokemonId);
            
            if (capturaOpt.isEmpty()) {
                return new CustomResponse(false, "Relação de captura não encontrada");
            }
            
            TreinadorPokemon captura = capturaOpt.get();
            Treinador treinador = captura.getTreinador();
            Pokemon pokemon = captura.getPokemon();
            
            treinadorPokemonRepository.delete(captura);
            
            return new CustomResponse(true, "Pokémon " + pokemon.getNome() + " liberado pelo treinador " + treinador.getNome());
            
        } catch (Exception e) {
            return new CustomResponse(false, "Erro ao liberar Pokémon: " + e.getMessage());
        }
    }

    // MÉTODO: Listar Pokémon capturados
    public List<Pokemon> getPokemonsCapturados(Integer treinadorId) {
        try {
            if (!treinadorRepository.existsById(treinadorId)) {
                return List.of();
            }
            return treinadorPokemonRepository.findPokemonsByTreinadorId(treinadorId);
        } catch (Exception e) {
            return List.of();
        }
    }

    public CustomResponse adicionarItem(Integer treinadorId, Integer itemId, Integer quantidade) {
    try {
        // Verifica se treinador e item existem
        if (!treinadorRepository.existsById(treinadorId)) {
            return new CustomResponse(false, "Treinador não encontrado com ID: " + treinadorId);
        }
        
        if (!itemRepository.existsById(itemId)) {
            return new CustomResponse(false, "Item não encontrado com ID: " + itemId);
        }
        
        // Busca as entidades COMPLETAS (não apenas verifica existência)
        Optional<Treinador> treinadorOpt = treinadorRepository.findById(treinadorId);
        Optional<Item> itemOpt = itemRepository.findById(itemId);
        
        if (treinadorOpt.isEmpty() || itemOpt.isEmpty()) {
            return new CustomResponse(false, "Treinador ou Item não encontrado");
        }
        
        Treinador treinador = treinadorOpt.get();
        Item item = itemOpt.get();
        
        // Verifica se o treinador já tem este item
        Optional<TreinadorItem> treinadorItemOpt = 
            treinadorItemRepository.findByTreinadorIdAndItemId(treinadorId, itemId);
        
        if (treinadorItemOpt.isPresent()) {
            // Se já tem, atualiza a quantidade
            TreinadorItem treinadorItem = treinadorItemOpt.get();
            treinadorItem.setQuantidade(treinadorItem.getQuantidade() + quantidade);
            treinadorItemRepository.save(treinadorItem);
            
            return new CustomResponse(true, 
                "Quantidade do item " + item.getNome() + " atualizada para " + 
                treinadorItem.getQuantidade() + " no inventário de " + treinador.getNome());
        } else {
            // Se não tem, cria nova relação
            TreinadorItem treinadorItem = new TreinadorItem();
            treinadorItem.setTreinador(treinador);
            treinadorItem.setItem(item);
            treinadorItem.setQuantidade(quantidade);
            treinadorItemRepository.save(treinadorItem);
            
            return new CustomResponse(true, 
                "Item " + item.getNome() + " adicionado ao inventário de " + treinador.getNome() + 
                " (quantidade: " + quantidade + ")");
        }
        
    } catch (Exception e) {
        return new CustomResponse(false, "Erro ao adicionar item: " + e.getMessage());
    }
}

    // MÉTODO: Remover item do treinador
    public CustomResponse removerItem(Integer treinadorId, Integer itemId, Integer quantidade) {
        try {
            Optional<TreinadorItem> treinadorItemOpt = 
                treinadorItemRepository.findByTreinadorIdAndItemId(treinadorId, itemId);
            
            if (treinadorItemOpt.isEmpty()) {
                return new CustomResponse(false, "Item não encontrado no inventário do treinador");
            }
            
            TreinadorItem treinadorItem = treinadorItemOpt.get();
            Treinador treinador = treinadorItem.getTreinador();
            Item item = treinadorItem.getItem();
            
            if (quantidade >= treinadorItem.getQuantidade()) {
                treinadorItemRepository.delete(treinadorItem);
                return new CustomResponse(true, 
                    "Item " + item.getNome() + " removido completamente do inventário de " + treinador.getNome());
            } else {
                treinadorItem.setQuantidade(treinadorItem.getQuantidade() - quantidade);
                treinadorItemRepository.save(treinadorItem);
                
                return new CustomResponse(true, 
                    "Quantidade do item " + item.getNome() + " reduzida para " + 
                    treinadorItem.getQuantidade() + " no inventário de " + treinador.getNome());
            }
            
        } catch (Exception e) {
            return new CustomResponse(false, "Erro ao remover item: " + e.getMessage());
        }
    }

    // MÉTODO: Listar itens do treinador
    public List<Item> getItensDoTreinador(Integer treinadorId) {
        try {
            if (!treinadorRepository.existsById(treinadorId)) {
                return List.of();
            }
            return treinadorItemRepository.findItensByTreinadorId(treinadorId);
        } catch (Exception e) {
            return List.of();
        }
    }

    // MÉTODO: Ver inventário completo com quantidades
    public List<TreinadorItem> getInventarioCompleto(Integer treinadorId) {
        try {
            if (!treinadorRepository.existsById(treinadorId)) {
                return List.of();
            }
            return treinadorItemRepository.findByTreinadorId(treinadorId);
        } catch (Exception e) {
            return List.of();
        }
    }
}