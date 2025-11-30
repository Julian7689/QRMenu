package com.frankenstein.frankeinstein.Service;


import com.frankenstein.frankeinstein.Repository.DetallePedidoRepository;
import com.frankenstein.frankeinstein.Repository.IngredienteRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.DetallePedido;
import com.frankenstein.frankeinstein.entity.Ingrediente;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredienteService implements Metodos_globales <Ingrediente, Long> {

    //Constructor vacio
    private final IngredienteRepository ingredienteRepository;
    public IngredienteService(IngredienteRepository ingredienteRepository) {
        this.ingredienteRepository = ingredienteRepository;
    }

    @Override
    public Page<Ingrediente> findAll(PageRequest pageable) {
        return ingredienteRepository.findAll(pageable) ;
    }

    @Override
    public List<Ingrediente> getAll() {
        return ingredienteRepository.findAll();
    }

    @Override
    public Ingrediente getById(Long id) {
        return ingredienteRepository.findById(id).get();
    }

    @Transactional
    @Override
    public Ingrediente create(Ingrediente entity) {
        try {
            return ingredienteRepository.save(entity);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            throw new IllegalArgumentException("El ingrediente ya existe o viola una restricción: "
                    + e.getMostSpecificCause().getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo registrar el ingrediente: " + e.getMessage(), e);
        }
    }

    @Override
    public Ingrediente update(Ingrediente entity) {
        try{
            return ingredienteRepository.save(entity);
        } catch (org.springframework.dao.DataIntegrityViolationException  e) {
            throw new IllegalArgumentException("El ingrediente viola una restriccion: "
                    + e.getMostSpecificCause().getMessage(), e);
        }catch (Exception e) {
            throw new RuntimeException("No se pudo actualizar el ingrediente: " + e.getMessage(), e);
        }
    }

    @Override
    public void delete(Long id) {
        ingredienteRepository.deleteById(id);
    }
}
