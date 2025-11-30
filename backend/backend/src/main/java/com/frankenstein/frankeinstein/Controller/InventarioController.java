package com.frankenstein.frankeinstein.Controller;

import com.frankenstein.frankeinstein.Business.InventarioBusiness;
import com.frankenstein.frankeinstein.Dto.InventarioDto;
import com.frankenstein.frankeinstein.entity.Inventario;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioBusiness inventarioBusiness;

    // Listar con paginación
    @GetMapping
    public ResponseEntity<Page<Inventario>> listarTodos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Inventario> inventarios = inventarioBusiness.findAll(page, size);
        return ResponseEntity.ok(inventarios);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Inventario> obtenerPorId(@PathVariable Long id) {
        try {
            Inventario inventario = inventarioBusiness.getById(id);
            return ResponseEntity.ok(inventario);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // Crear inventario para un restaurante
    @PostMapping("/restaurante/{restauranteId}")
    public ResponseEntity<InventarioDto> crear(@PathVariable Long restauranteId) {
        try {
            InventarioDto created = inventarioBusiness.create(restauranteId);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventarioDto> actualizar(@PathVariable Long id) {
        try {
            InventarioDto updated = inventarioBusiness.update(id);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            inventarioBusiness.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}