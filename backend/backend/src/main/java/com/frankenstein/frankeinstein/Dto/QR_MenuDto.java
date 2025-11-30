package com.frankenstein.frankeinstein.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QR_MenuDto {
    private Long id;
    private String codigoQR;
    private String mesaNumero;
    private Boolean activo;
}
