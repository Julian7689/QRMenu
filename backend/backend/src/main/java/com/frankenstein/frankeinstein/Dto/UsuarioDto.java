package com.frankenstein.frankeinstein.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDto {
    private Long id;
    private String nombre;
    private String email;
    private String password;
    private Date fechaCreacion;
    private Boolean estado;
    private String rol;


    private Long restauranteId;
}