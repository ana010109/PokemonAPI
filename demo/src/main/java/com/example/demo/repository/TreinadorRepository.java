package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Treinador;

public interface TreinadorRepository extends JpaRepository<Treinador, Integer> {
  
}