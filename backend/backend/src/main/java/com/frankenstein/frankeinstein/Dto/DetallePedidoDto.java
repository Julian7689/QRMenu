package com.frankenstein.frankeinstein.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoDto {
    private Long id;
    private Integer cantidad;
    private Double precioUnitario;
    private Double subtotal;
}
