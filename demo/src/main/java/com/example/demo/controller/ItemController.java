package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Item;
import com.example.demo.model.DeleteResponse;
import com.example.demo.repository.ItemRepository;
import com.example.demo.services.ItemService;

@RestController
@RequestMapping("/api/itens")
public class ItemController {

    private final ItemRepository repository;

    @Autowired
    private ItemService itemService;

    public ItemController(ItemRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        Item savedItem = itemService.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    @GetMapping
    public List<Item> getAllItens() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Item getItem(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Item updateItem(@PathVariable Integer id, @RequestBody Item dados) {
        Optional<Item> itemOpt = repository.findById(id);
        if (itemOpt.isPresent()) {
            Item item = itemOpt.get();
            item.setNome(dados.getNome());
            item.setTipo(dados.getTipo());
            return repository.save(item);
        } else {
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public DeleteResponse deleteItem(@PathVariable Integer id) {
        try {
            if (!repository.existsById(id)) {
                return new DeleteResponse("ERRO", "Item não encontrado de ID: " + id);
            }
            
            repository.deleteById(id);
            return new DeleteResponse("OK", "Item deletado com sucesso");
            
        } catch (Exception e) {
            return new DeleteResponse("ERRO", "Erro ao deletar Item: " + e.getMessage());
        }
    }
}