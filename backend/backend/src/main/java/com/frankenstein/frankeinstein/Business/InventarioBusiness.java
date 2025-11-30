package com.frankenstein.frankeinstein.Business;

import com.frankenstein.frankeinstein.Dto.InventarioDto;
import com.frankenstein.frankeinstein.Repository.InventarioRepository;
import com.frankenstein.frankeinstein.Service.InventarioService;
import com.frankenstein.frankeinstein.Service.RestauranteService;
import com.frankenstein.frankeinstein.entity.Inventario;
import com.frankenstein.frankeinstein.entity.Restaurante;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class InventarioBusiness {

    private final InventarioRepository inventarioRepository;
    private final InventarioService inventarioService;
    private final RestauranteService restauranteService;

    public InventarioBusiness(InventarioRepository inventarioRepository,
                              InventarioService inventarioService,
                              RestauranteService restauranteService) {
        this.inventarioRepository = inventarioRepository;
        this.inventarioService = inventarioService;
        this.restauranteService = restauranteService;
    }

    public Page<Inventario> findAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return inventarioRepository.findAll(pageRequest);
    }

    public Inventario getById(Long id) {
        Inventario inventario = inventarioService.getById(id);
        if (inventario == null) {
            throw new RuntimeException("Inventario not found");
        }
        return inventario;
    }

    public InventarioDto create(Long restauranteId) {
        try {
            Restaurante restaurante = restauranteService.getById(restauranteId);
            if (restaurante == null) {
                throw new RuntimeException("Restaurante not found");
            }

            Inventario inventario = new Inventario();
            inventario.setFechaActualizacion(new Date());
            inventario.setRestaurante(restaurante);

            Inventario saved = inventarioRepository.save(inventario);

            return new InventarioDto(saved.getId(), saved.getFechaActualizacion());
        } catch (Exception e) {
            throw new RuntimeException("Error creating inventario", e);
        }
    }

    public InventarioDto update(Long id) {
        Inventario inventario = inventarioService.getById(id);
        if (inventario == null) {
            throw new RuntimeException("Inventario not found");
        }

        inventario.setFechaActualizacion(new Date());
        Inventario updated = inventarioRepository.save(inventario);

        return new InventarioDto(updated.getId(), updated.getFechaActualizacion());
    }

    public void delete(Long id) {
        Inventario inventario = inventarioService.getById(id);
        if (inventario == null) {
            throw new RuntimeException("Inventario not found");
        }
        inventarioRepository.delete(inventario);
    }

}