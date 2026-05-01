package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "treinador_item")
public class TreinadorItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne
    @JoinColumn(name = "treinador_id")
    private Treinador treinador;
    
    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;
    
    @Column(nullable = false)
    private Integer quantidade = 1;

    // Construtores
    public TreinadorItem() {}
    
    public TreinadorItem(Treinador treinador, Item item, Integer quantidade) {
        this.treinador = treinador;
        this.item = item;
        this.quantidade = quantidade;
    }
    
    // Getters e Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Treinador getTreinador() { return treinador; }
    public void setTreinador(Treinador treinador) { this.treinador = treinador; }
    
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
    
    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
}