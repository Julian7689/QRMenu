package com.frankenstein.frankeinstein.Controller;


import com.frankenstein.frankeinstein.Business.RestauranteBusinnes;
import com.frankenstein.frankeinstein.Dto.RestauranteDto;
import com.frankenstein.frankeinstein.entity.Restaurante;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/restaurante")
public class RestauranteController {

    private final RestauranteBusinnes restauranteBusinnes;


    @GetMapping
    public ResponseEntity<List<Restaurante>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<Restaurante> restaurantePage = restauranteBusinnes.findAll(page, size);
        return ResponseEntity.ok(restaurantePage.getContent());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestauranteDto> getById(@PathVariable Long id) {
        RestauranteDto restauranteDto = (RestauranteDto) restauranteBusinnes.getById(id);
        return ResponseEntity.ok(restauranteDto);
    }

    @PostMapping
    public ResponseEntity<RestauranteDto> create(@RequestBody RestauranteDto restauranteDto)
    {
        RestauranteDto created = restauranteBusinnes.create(restauranteDto);
        return ResponseEntity.ok(created);
    }
    @PutMapping
    public ResponseEntity<RestauranteDto> update(@RequestBody RestauranteDto restauranteDto)
    {
        RestauranteDto updated = restauranteBusinnes.update(restauranteDto);
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        restauranteBusinnes.delete(id);
        return ResponseEntity.noContent().build();
    }
}
