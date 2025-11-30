package com.frankenstein.frankeinstein.Controller;

import com.frankenstein.frankeinstein.Business.IngredienteBusiness;
import com.frankenstein.frankeinstein.Dto.IngredienteDto;
import com.frankenstein.frankeinstein.entity.Ingrediente;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ingrediente")
public class IngredienteController {

    private final IngredienteBusiness ingredienteBusiness;

    // Listar todos con paginación
    @GetMapping
    public ResponseEntity<Page<Ingrediente>> listarTodos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Ingrediente> ingredientes = ingredienteBusiness.findAll(page, size);
        return ResponseEntity.ok(ingredientes);
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Ingrediente> obtenerPorId(@PathVariable Long id) {
        try {
            Ingrediente ingrediente = ingredienteBusiness.getById(id);
            return ResponseEntity.ok(ingrediente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Crear ingrediente para un inventario
    @PostMapping("/inventario/{inventarioId}")
    public ResponseEntity<IngredienteDto> crear(
            @PathVariable Long inventarioId,
            @RequestBody IngredienteDto ingredienteDto) {
        try {
            IngredienteDto created = ingredienteBusiness.create(inventarioId, ingredienteDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    // ✅ Actualizar ingrediente
    @PutMapping("/{id}")
    public ResponseEntity<IngredienteDto> actualizar(
            @PathVariable Long id,
            @RequestBody IngredienteDto ingredienteDto) {
        try {
            IngredienteDto updated = ingredienteBusiness.update(id, ingredienteDto);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            ingredienteBusiness.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Listar ingredientes por inventario
    @GetMapping("/inventario/{inventarioId}")
    public ResponseEntity<List<Ingrediente>> listarPorInventario(@PathVariable Long inventarioId) {
        try {
            List<Ingrediente> ingredientes = ingredienteBusiness.getByInventarioId(inventarioId);
            return ResponseEntity.ok(ingredientes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Actualizar cantidad (para stock)
    @PatchMapping("/{id}/cantidad")
    public ResponseEntity<IngredienteDto> actualizarCantidad(
            @PathVariable Long id,
            @RequestParam Double cantidad) {
        try {
            IngredienteDto updated = ingredienteBusiness.actualizarCantidad(id, String.valueOf(cantidad));
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}