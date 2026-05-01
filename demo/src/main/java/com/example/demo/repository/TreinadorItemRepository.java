package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.model.TreinadorItem;
import com.example.demo.model.Item;
import java.util.List;
import java.util.Optional;

public interface TreinadorItemRepository extends JpaRepository<TreinadorItem, Integer> {
    
    // Buscar todos os itens de um treinador
    @Query("SELECT ti FROM TreinadorItem ti WHERE ti.treinador.id = :treinadorId")
    List<TreinadorItem> findByTreinadorId(@Param("treinadorId") Integer treinadorId);
    
    // Buscar itens de um treinador (apenas os itens)
    @Query("SELECT ti.item FROM TreinadorItem ti WHERE ti.treinador.id = :treinadorId")
    List<Item> findItensByTreinadorId(@Param("treinadorId") Integer treinadorId);
    
    // Buscar relação específica
    @Query("SELECT ti FROM TreinadorItem ti WHERE ti.treinador.id = :treinadorId AND ti.item.id = :itemId")
    Optional<TreinadorItem> findByTreinadorIdAndItemId(@Param("treinadorId") Integer treinadorId, @Param("itemId") Integer itemId);
    
    // Verificar se treinador já tem o item
    @Query("SELECT COUNT(ti) > 0 FROM TreinadorItem ti WHERE ti.treinador.id = :treinadorId AND ti.item.id = :itemId")
    boolean existsByTreinadorIdAndItemId(@Param("treinadorId") Integer treinadorId, @Param("itemId") Integer itemId);
}