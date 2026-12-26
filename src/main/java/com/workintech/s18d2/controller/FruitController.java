package com.workintech.s18d2.controller;

import com.workintech.s18d2.entity.Fruit;
import com.workintech.s18d2.services.FruitService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/fruit", "/workintech/fruits"})
public class FruitController {

    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @GetMapping
    public ResponseEntity<List<Fruit>> getAllFruits() {
        return ResponseEntity.ok(fruitService.getByPriceAsc());
    }

    @GetMapping("/desc")
    public ResponseEntity<List<Fruit>> getAllFruitsDesc() {
        return ResponseEntity.ok(fruitService.getByPriceDesc());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Fruit>> getFruitsByName(@PathVariable("name") String name) {
        return ResponseEntity.ok(fruitService.searchByName(name));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fruit> getFruitById(@PathVariable Long id) {
        return ResponseEntity.ok(fruitService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Fruit> saveFruit(@Valid @RequestBody Fruit fruit) {
        return ResponseEntity.ok(fruitService.save(fruit));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Fruit> deleteFruit(@PathVariable Long id) {
        return ResponseEntity.ok(fruitService.delete(id));
    }
}