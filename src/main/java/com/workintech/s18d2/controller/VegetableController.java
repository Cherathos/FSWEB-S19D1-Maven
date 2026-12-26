
package com.workintech.s18d2.controller;

import com.workintech.s18d2.exceptions.PlantException;

import com.workintech.s18d2.dto.ApiResponse;
import com.workintech.s18d2.entity.Vegetable;
import com.workintech.s18d2.services.VegetableService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workintech/vegetables")
public class VegetableController {

    private final VegetableService vegetableService;

    public VegetableController(VegetableService vegetableService) {
        this.vegetableService = vegetableService;
    }

    // GET: Tüm sebzeler - artan fiyat sırası
    @GetMapping
    public ResponseEntity<ApiResponse<List<Vegetable>>> findAll() {
        List<Vegetable> vegetables =
                vegetableService.findAllByOrderByPriceAsc();

        return ResponseEntity.ok(
                new ApiResponse<>("Vegetables listed successfully", vegetables)
        );
    }

    // GET: ID ile sebze bulma
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vegetable>> findById(
            @PathVariable Long id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than zero");
        }

        Vegetable vegetable = vegetableService.findById(id)
                .orElseThrow(() ->
                        new PlantException("Vegetable not found with id: " + id));

        return ResponseEntity.ok(
                new ApiResponse<>("Vegetable found successfully", vegetable)
        );
    }

    // GET: Azalan fiyat sırası
    @GetMapping("/desc")
    public ResponseEntity<ApiResponse<List<Vegetable>>> findAllDesc() {
        List<Vegetable> vegetables =
                vegetableService.findAllByOrderByPriceDesc();

        return ResponseEntity.ok(
                new ApiResponse<>("Vegetables listed by descending price", vegetables)
        );
    }

    // POST: Sebze oluşturma veya güncelleme
    @PostMapping
    public ResponseEntity<ApiResponse<Vegetable>> save(
            @Valid @RequestBody Vegetable vegetable) {

        boolean exists = vegetable.getId() != null
                && vegetableService.findById(vegetable.getId()).isPresent();

        Vegetable savedVegetable = vegetableService.save(vegetable);

        String message = exists
                ? "Vegetable updated successfully"
                : "Vegetable created successfully";

        return ResponseEntity
                .status(exists ? HttpStatus.OK : HttpStatus.CREATED)
                .body(new ApiResponse<>(message, savedVegetable));
    }

    // POST: İsme göre arama
    @PostMapping("/{name}")
    public ResponseEntity<ApiResponse<List<Vegetable>>> findByName(
            @PathVariable String name) {

        List<Vegetable> vegetables =
                vegetableService.findByNameContaining(name);

        return ResponseEntity.ok(
                new ApiResponse<>("Vegetables searched successfully", vegetables)
        );
    }

    // DELETE: ID ile silme
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Vegetable>> deleteById(
            @PathVariable Long id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than zero");
        }

        Vegetable vegetable = vegetableService.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Vegetable not found with id: " + id));

        vegetableService.deleteById(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Vegetable deleted successfully", vegetable)
        );
    }

    private void validateVegetable(Vegetable vegetable) {
        if (vegetable == null
                || vegetable.getName() == null
                || vegetable.getName().isBlank()
                || vegetable.getPrice() == null
                || vegetable.getPrice() <= 0
                || vegetable.getIsGrownOnTree() == null) {

            throw new IllegalArgumentException("Invalid vegetable data");
        }
    }
}
