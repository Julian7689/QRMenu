package com.frankenstein.frankeinstein.Dto;


import com.frankenstein.frankeinstein.entity.EstadoPedido;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDto {
    private Long id;
    private Date fecha;
    private EstadoPedido estado;
    private Double total;
}
