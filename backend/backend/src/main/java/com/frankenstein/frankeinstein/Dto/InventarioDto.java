package com.frankenstein.frankeinstein.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventarioDto {
    private Long id;
    private Date fechaActualizacion;

}
