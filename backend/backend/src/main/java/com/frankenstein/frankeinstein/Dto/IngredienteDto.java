package com.frankenstein.frankeinstein.Dto;


import com.frankenstein.frankeinstein.entity.EstadoStock;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IngredienteDto {
    private Long id;
    private String nombre;
    private String cantidadDisponible;
    private String unidadmedida;
    private String stock;
    private EstadoStock estado;
}
