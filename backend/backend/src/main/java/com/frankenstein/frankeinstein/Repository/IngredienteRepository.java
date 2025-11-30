package com.frankenstein.frankeinstein.Repository;

import com.frankenstein.frankeinstein.entity.EstadoStock;
import com.frankenstein.frankeinstein.entity.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {


    List<Ingrediente> findByInventarioId(Long inventarioId);


    List<Ingrediente> findByEstado(EstadoStock estado);

}