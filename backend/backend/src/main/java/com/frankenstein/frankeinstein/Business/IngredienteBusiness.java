package com.frankenstein.frankeinstein.Business;

import com.frankenstein.frankeinstein.Dto.IngredienteDto;
import com.frankenstein.frankeinstein.Repository.IngredienteRepository;
import com.frankenstein.frankeinstein.Service.IngredienteService;
import com.frankenstein.frankeinstein.Service.InventarioService;
import com.frankenstein.frankeinstein.entity.EstadoStock;
import com.frankenstein.frankeinstein.entity.Ingrediente;
import com.frankenstein.frankeinstein.entity.Inventario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class IngredienteBusiness {

    private final IngredienteRepository ingredienteRepository;
    private final IngredienteService ingredienteService;
    private final InventarioService inventarioService;

    public IngredienteBusiness(IngredienteRepository ingredienteRepository,
                               IngredienteService ingredienteService,
                               InventarioService inventarioService) {
        this.ingredienteRepository = ingredienteRepository;
        this.ingredienteService = ingredienteService;
        this.inventarioService = inventarioService;
    }

    public Page<Ingrediente> findAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        return ingredienteRepository.findAll(pageRequest);
    }

    public Ingrediente getById(Long id) {
        Ingrediente ingrediente = ingredienteService.getById(id);
        if (ingrediente == null) {
            throw new RuntimeException("Ingrediente not found");
        }
        return ingrediente;
    }

    public IngredienteDto create(Long inventarioId, IngredienteDto dto) {
        try {
            Inventario inventario = inventarioService.getById(inventarioId);
            if (inventario == null) {
                throw new RuntimeException("Inventario not found");
            }

            Ingrediente ingrediente = new Ingrediente();
            ingrediente.setNombre(dto.getNombre());
            ingrediente.setCantidadDisponible(dto.getCantidadDisponible());
            ingrediente.setUnidadmedida(dto.getUnidadmedida());
            ingrediente.setStock(dto.getStock());
            ingrediente.setEstado(dto.getEstado() != null ? dto.getEstado() : EstadoStock.DISPONIBLE);
            ingrediente.setInventario(inventario);

            Ingrediente saved = ingredienteRepository.save(ingrediente);

            // Actualizar fecha del inventario
            inventario.setFechaActualizacion(new Date());
            inventarioService.update(inventario);

            return mapToDto(saved);
        } catch (Exception e) {
            throw new RuntimeException("Error creating ingrediente", e);
        }
    }

    public IngredienteDto update(Long id, IngredienteDto dto) {
        Ingrediente ingrediente = ingredienteService.getById(id);
        if (ingrediente == null) {
            throw new RuntimeException("Ingrediente not found");
        }

        ingrediente.setNombre(dto.getNombre());
        ingrediente.setCantidadDisponible(dto.getCantidadDisponible());
        ingrediente.setUnidadmedida(dto.getUnidadmedida());
        ingrediente.setStock(dto.getStock());
        if (dto.getEstado() != null) {
            ingrediente.setEstado(dto.getEstado());
        }

        Ingrediente updated = ingredienteRepository.save(ingrediente);

        // Actualizar fecha del inventario
        actualizarFechaInventario(ingrediente.getInventario());

        return mapToDto(updated);
    }

    public void delete(Long id) {
        Ingrediente ingrediente = ingredienteService.getById(id);
        if (ingrediente == null) {
            throw new RuntimeException("Ingrediente not found");
        }
        Inventario inventario = ingrediente.getInventario();
        ingredienteRepository.delete(ingrediente);
        actualizarFechaInventario(inventario);
    }

    public List<Ingrediente> getByInventarioId(Long inventarioId) {
        return ingredienteRepository.findByInventarioId(inventarioId);
    }

    public IngredienteDto actualizarCantidad(Long id, String cantidad) {
        Ingrediente ingrediente = ingredienteService.getById(id);
        if (ingrediente == null) {
            throw new RuntimeException("Ingrediente not found");
        }

        ingrediente.setCantidadDisponible(cantidad);
        Ingrediente updated = ingredienteRepository.save(ingrediente);
        actualizarFechaInventario(ingrediente.getInventario());

        return mapToDto(updated);
    }

    public IngredienteDto actualizarEstado(Long id, EstadoStock estado) {
        Ingrediente ingrediente = ingredienteService.getById(id);
        if (ingrediente == null) {
            throw new RuntimeException("Ingrediente not found");
        }

        ingrediente.setEstado(estado);
        Ingrediente updated = ingredienteRepository.save(ingrediente);

        return mapToDto(updated);
    }

    public List<Ingrediente> getIngredientesPorEstado(EstadoStock estado) {
        return ingredienteRepository.findByEstado(estado);
    }

    private void actualizarFechaInventario(Inventario inventario) {
        if (inventario != null) {
            inventario.setFechaActualizacion(new Date());
            inventarioService.update(inventario);
        }
    }

    private IngredienteDto mapToDto(Ingrediente ingrediente) {
        return new IngredienteDto(
                ingrediente.getId(),
                ingrediente.getNombre(),
                ingrediente.getCantidadDisponible(),
                ingrediente.getUnidadmedida(),
                ingrediente.getStock(),
                ingrediente.getEstado()
        );
    }
}