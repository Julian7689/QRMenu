package com.frankenstein.frankeinstein.Service;


import com.frankenstein.frankeinstein.Repository.InventarioRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.Inventario;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventarioService implements Metodos_globales<Inventario, Long> {

    private final InventarioRepository inventarioRepository;
    public InventarioService(InventarioRepository inventarioRepository) {
        this.inventarioRepository = inventarioRepository;
    }


    @Override
    public Page<Inventario> findAll(PageRequest pageable) {
        return inventarioRepository.findAll(pageable);
    }

    @Override
    public List<Inventario> getAll() {
        return inventarioRepository.findAll();
    }

    @Override
    public Inventario getById(Long id) {
        Optional<Inventario> inventario = inventarioRepository.findById(id);
        return inventario.orElse(null);
    }

    @Transactional
    @Override
    public Inventario create(Inventario entity) {
        try{
            return inventarioRepository.save(entity);
        } catch (org.springframework.dao.DataIntegrityViolationException  e) {
            throw new IllegalArgumentException("El inventario viola una restriccion: "
                    + e.getMostSpecificCause().getMessage(), e);
        }
    }

    @Transactional
    @Override
    public Inventario update(Inventario entity) {
        try{
            return inventarioRepository.save(entity);
        } catch (org.springframework.dao.DataIntegrityViolationException  e) {
            throw new IllegalArgumentException("El inventario viola una restriccion: "
                    + e.getMostSpecificCause().getMessage(), e);
        }
    }
    @Transactional
    @Override
    public void delete(Long id) {
        inventarioRepository.deleteById(id);

    }
}
